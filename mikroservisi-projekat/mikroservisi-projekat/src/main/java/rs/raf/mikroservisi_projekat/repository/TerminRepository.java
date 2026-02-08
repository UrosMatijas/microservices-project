package rs.raf.mikroservisi_projekat.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import rs.raf.mikroservisi_projekat.model.Termin;

import java.time.LocalTime;
import java.util.List;

public interface TerminRepository extends JpaRepository<Termin, Long> {

    List<Termin> findByTeren_Oznaka(String oznaka);
    List<Termin> findByGrupa_Oznaka(String oznaka);
    List<Termin> findByTrener_Id(Long trenerId);
    List<Termin> findByDanUNedelji(String danUNedelji);
    List<Termin> findByTip(String tip);

    List<Termin> findByTeren_OznakaAndDanUNedelji(String oznaka, String danUNedelji);

    List<Termin> findByTeren_OznakaAndDanUNedeljiAndPocetak(String oznaka, String danUNedelji, LocalTime pocetak);
}
