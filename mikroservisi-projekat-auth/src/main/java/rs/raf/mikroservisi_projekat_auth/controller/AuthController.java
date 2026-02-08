package rs.raf.mikroservisi_projekat_auth.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import rs.raf.mikroservisi_projekat_auth.model.Uloga;
import rs.raf.mikroservisi_projekat_auth.model.User;
import rs.raf.mikroservisi_projekat_auth.service.UserService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        return new ResponseEntity<>(userService.register(user), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User credentials) {
        return ResponseEntity.ok(userService.authenticate(credentials));
    }

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PostMapping("/roles")
    public ResponseEntity<Uloga> createRole(@RequestBody Uloga role) {
        return new ResponseEntity<>(userService.createRole(role), HttpStatus.CREATED);
    }

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PostMapping("/assign-role")
    public ResponseEntity<Void> assignRole(@RequestParam Long userId, @RequestParam Long roleId) {
        userService.assignRole(userId, roleId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        return ResponseEntity.ok(userService.updateUser(id, user));
    }

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/rezervacije/evidencija")
    public ResponseEntity<Void> evidencija(@RequestParam Long userId, @RequestParam Long terminId) {
        return ResponseEntity.ok().build();
    }

}