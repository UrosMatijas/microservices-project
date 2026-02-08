package rs.raf.mikroservisi_projekat.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rs.raf.mikroservisi_projekat.model.SportskaGrupa;
import rs.raf.mikroservisi_projekat.repository.SportskaGrupaRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SportskaGrupaService {

    private final SportskaGrupaRepository grupaRepository;

    public SportskaGrupa sacuvaj(SportskaGrupa grupa) {
        return grupaRepository.save(grupa);
    }

    public List<SportskaGrupa> sve() {
        return grupaRepository.findAll();
    }

    public List<SportskaGrupa> poTipuSporta(String tipSporta) {
        return grupaRepository.findByTipSporta(tipSporta);
    }

    public List<SportskaGrupa> poTipuGrupe(boolean takmicarska) {
        return grupaRepository.findByTakmicarska(takmicarska);
    }
}
