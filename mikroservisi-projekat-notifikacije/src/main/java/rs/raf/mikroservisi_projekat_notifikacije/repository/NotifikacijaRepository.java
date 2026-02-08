package rs.raf.mikroservisi_projekat_notifikacije.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.raf.mikroservisi_projekat_notifikacije.model.Notifikacija;

import java.util.List;

public interface NotifikacijaRepository extends JpaRepository<Notifikacija, Long> {
    List<Notifikacija> findByKorisnikId(Long korisnikId);
}
