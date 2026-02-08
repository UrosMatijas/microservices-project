package rs.raf.mikroservisi_projekat_notifikacije.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.raf.mikroservisi_projekat_notifikacije.model.TipNotifikacije;

import java.util.Optional;

public interface TipNotifikacijeRepository extends JpaRepository<TipNotifikacije, Long> {
    Optional<TipNotifikacije> findByName(String name);
}
