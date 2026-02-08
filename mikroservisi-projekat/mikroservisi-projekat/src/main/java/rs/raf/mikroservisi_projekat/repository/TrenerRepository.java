package rs.raf.mikroservisi_projekat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.raf.mikroservisi_projekat.model.Trener;

import java.util.List;

public interface TrenerRepository extends JpaRepository<Trener, Long> {

    List<Trener> findByImeAndPrezime(String ime, String prezime);
}
