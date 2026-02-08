package rs.raf.mikroservisi_projekat_auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.raf.mikroservisi_projekat_auth.model.Uloga;

import java.util.Optional;

public interface UlogaRepository extends JpaRepository<Uloga, Long> {
    Optional<Uloga> findByName(String name);
}