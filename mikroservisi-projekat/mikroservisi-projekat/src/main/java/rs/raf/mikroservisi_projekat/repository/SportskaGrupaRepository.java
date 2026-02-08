package rs.raf.mikroservisi_projekat.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import rs.raf.mikroservisi_projekat.model.SportskaGrupa;

import java.util.List;

public interface SportskaGrupaRepository extends JpaRepository<SportskaGrupa, String> {

    List<SportskaGrupa> findByTipSporta(String tipSporta);

    List<SportskaGrupa> findByTakmicarska(boolean takmicarska);
}
