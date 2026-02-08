package rs.raf.mikroservisi_projekat.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import rs.raf.mikroservisi_projekat.model.Teren;

public interface TerenRepository extends JpaRepository<Teren, String> {
}
