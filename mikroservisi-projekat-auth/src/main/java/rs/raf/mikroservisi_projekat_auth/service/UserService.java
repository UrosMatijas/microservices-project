package rs.raf.mikroservisi_projekat_auth.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import rs.raf.mikroservisi_projekat_auth.jwt.JwtTokenProvider;
import rs.raf.mikroservisi_projekat_auth.model.Uloga;
import rs.raf.mikroservisi_projekat_auth.model.User;
import rs.raf.mikroservisi_projekat_auth.repository.UlogaRepository;
import rs.raf.mikroservisi_projekat_auth.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UlogaRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    private final RestTemplate restTemplate = new RestTemplate();

    @Transactional
    public User register(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new IllegalArgumentException("Username already in use");
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }

        if (user.getRoles() != null && user.getRoles().stream()
                .anyMatch(r -> r.getName() != null && "TRENER".equalsIgnoreCase(r.getName()))) {
            throw new IllegalArgumentException("Ulogu TRENER može dodeliti samo administrator.");
        }

        Set<Uloga> roles = user.getRoles();
        Set<Uloga> persistedRoles = new HashSet<>();

        if (roles == null || roles.isEmpty()) {
            Uloga klijent = roleRepository.findByName("KLIJENT")
                    .orElseThrow(() -> new IllegalStateException("Missing role KLIJENT in DB"));
            persistedRoles.add(klijent);
        } else {
            for (Uloga role : roles) {
                if (role.getId() != null) {
                    Uloga persisted = roleRepository.findById(role.getId())
                            .orElseThrow(() -> new IllegalArgumentException("Role not found"));
                    if (!"KLIJENT".equalsIgnoreCase(persisted.getName())) {
                        throw new IllegalArgumentException("Na registraciji je dozvoljena samo uloga KLIJENT.");
                    }
                    persistedRoles.add(persisted);
                } else if (role.getName() != null) {
                    Uloga persisted = roleRepository.findByName(role.getName())
                            .orElseThrow(() -> new IllegalArgumentException("Role not found: " + role.getName()));
                    if (!"KLIJENT".equalsIgnoreCase(persisted.getName())) {
                        throw new IllegalArgumentException("Na registraciji je dozvoljena samo uloga KLIJENT.");
                    }
                    persistedRoles.add(persisted);
                }
            }
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRegistrationDate(LocalDateTime.now());
        user.setRoles(persistedRoles);

        return userRepository.save(user);
    }

    public String authenticate(User credentials) {
        User user = userRepository.findByUsername(credentials.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("Invalid username or password"));

        if (!passwordEncoder.matches(credentials.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid username or password");
        }

        return jwtTokenProvider.createToken(user.getUsername(), user.getRoles());
    }

    @Transactional
    public void assignRole(Long userId, Long roleId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Uloga role = roleRepository.findById(roleId)
                .orElseThrow(() -> new IllegalArgumentException("Role not found"));

        boolean hadTrainer = user.getRoles().stream()
                .anyMatch(r -> "TRENER".equalsIgnoreCase(r.getName()));

        boolean addingTrainer = !hadTrainer && "TRENER".equalsIgnoreCase(role.getName());

        if (addingTrainer) {
            if (user.getFirstName() == null || user.getFirstName().isBlank()
                    || user.getLastName() == null || user.getLastName().isBlank()
                    || user.getSpecialty() == null || user.getSpecialty().isBlank()) {
                throw new IllegalArgumentException("Za ulogu TRENER korisnik mora imati firstName, lastName i specialty.");
            }

            Map<String, Object> payload = new HashMap<>();
            payload.put("ime", user.getFirstName());
            payload.put("prezime", user.getLastName());
            payload.put("specijalnost", user.getSpecialty());
            payload.put("email", user.getEmail());

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(payload, headers);
            System.out.println("ASSIGN ROLE HIT");
            restTemplate.postForEntity("http://localhost:8082/api/treneri", entity, Void.class);
        }

        user.getRoles().add(role);
        userRepository.save(user);
    }

    @Transactional
    public void removeRole(Long userId, Long roleId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.getRoles().removeIf(r -> r.getId().equals(roleId));
        userRepository.save(user);
    }

    @Transactional
    public Uloga createRole(Uloga role) {
        String name = role.getName();

        return roleRepository.findByName(name)
                .orElseGet(() -> roleRepository.save(
                        Uloga.builder()
                                .name(name)
                                .description(role.getDescription())
                                .build()
                ));
    }

    @Transactional
    public User updateUser(Long id, User updated) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (updated.getEmail() != null) user.setEmail(updated.getEmail());
        if (updated.getPassword() != null) user.setPassword(passwordEncoder.encode(updated.getPassword()));

        if (updated.getFirstName() != null) user.setFirstName(updated.getFirstName());
        if (updated.getLastName() != null) user.setLastName(updated.getLastName());
        if (updated.getSpecialty() != null) user.setSpecialty(updated.getSpecialty());

        return userRepository.save(user);
    }

    @Transactional
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
