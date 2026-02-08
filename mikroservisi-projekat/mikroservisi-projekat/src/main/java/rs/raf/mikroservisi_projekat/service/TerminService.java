package rs.raf.mikroservisi_projekat.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rs.raf.mikroservisi_projekat.model.*;
import rs.raf.mikroservisi_projekat.repository.SportskaGrupaRepository;
import rs.raf.mikroservisi_projekat.repository.TerenRepository;
import rs.raf.mikroservisi_projekat.repository.TerminRepository;
import rs.raf.mikroservisi_projekat.repository.TrenerRepository;

import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TerminService {

    private final TerminRepository terminRepository;
    private final TerenRepository terenRepository;
    private final TrenerRepository trenerRepository;
    private final SportskaGrupaRepository grupaRepository;

    @Transactional
    public Termin dodajTermin(Termin termin) {
        Teren teren = terenRepository.findById(termin.getTeren().getOznaka())
                .orElseThrow(() -> new IllegalArgumentException("Teren ne postoji"));

        Trener trener = trenerRepository.findById(termin.getTrener().getId())
                .orElseThrow(() -> new IllegalArgumentException("Trener ne postoji"));

        SportskaGrupa grupa = grupaRepository.findById(termin.getGrupa().getOznaka())
                .orElseThrow(() -> new IllegalArgumentException("Grupa ne postoji"));

        termin.setTeren(teren);
        termin.setTrener(trener);
        termin.setGrupa(grupa);

        List<Termin> istiDan = terminRepository.findByDanUNedelji(termin.getDanUNedelji());

        boolean kolizija = istiDan.stream().anyMatch(t -> {
            boolean vremeSePreklapa = !(termin.getKraj().isBefore(t.getPocetak())
                    || termin.getPocetak().isAfter(t.getKraj()));
            boolean istiTeren = t.getTeren().getOznaka().equals(teren.getOznaka());
            boolean istiTrener = t.getTrener().getId().equals(trener.getId());
            return vremeSePreklapa && (istiTeren || istiTrener);
        });

        if (kolizija) {
            throw new IllegalStateException("Teren ili trener su zauzeti u tom terminu.");
        }

        return terminRepository.save(termin);
    }

    public List<Termin> svi() {
        return terminRepository.findAll();
    }

    public void obrisiTermin(String oznakaTerena, String danUNedelji, LocalTime pocetak) {
        List<Termin> termini = terminRepository
                .findByTeren_OznakaAndDanUNedeljiAndPocetak(oznakaTerena, danUNedelji, pocetak);
        termini.forEach(t -> terminRepository.deleteById(t.getId()));
    }

    public List<Termin> sviSortirano(String kriterijum, String smer) {
        List<Termin> list = terminRepository.findAll();
        Comparator<Termin> cmp;

        switch (kriterijum) {
            case "teren" -> cmp = Comparator.comparing(t -> t.getTeren().getOznaka());
            case "danVreme" -> cmp = Comparator
                    .comparing(Termin::getDanUNedelji)
                    .thenComparing(Termin::getPocetak);
            case "tip" -> cmp = Comparator.comparing(Termin::getTip);
            default -> cmp = Comparator.comparing(Termin::getId);
        }

        list.sort(cmp);
        if ("desc".equalsIgnoreCase(smer)) {
            java.util.Collections.reverse(list);
        }
        return list;
    }

    public List<Termin> terminiZaDanITeren(String dan, String terenOznaka) {
        return terminRepository.findByTeren_OznakaAndDanUNedelji(terenOznaka, dan);
    }

    public List<Termin> terminiZaGrupu(String oznakaGrupe) {
        return terminRepository.findByGrupa_Oznaka(oznakaGrupe);
    }

    public List<Termin> terminiZaTrenera(Long trenerId) {
        return terminRepository.findByTrener_Id(trenerId);
    }

    public List<Termin> terminiZaTipGrupe(boolean takmicarska) {
        List<SportskaGrupa> grupe = grupaRepository.findByTakmicarska(takmicarska);
        Set<String> oznake = grupe.stream().map(SportskaGrupa::getOznaka).collect(Collectors.toSet());
        return terminRepository.findAll().stream()
                .filter(t -> oznake.contains(t.getGrupa().getOznaka()))
                .collect(Collectors.toList());
    }

    public List<Termin> terminiZaTipTermina(String tip) {
        return terminRepository.findByTip(tip);
    }

    public List<Termin> terminiZaTeren(String oznakaTerena) {
        return terminRepository.findByTeren_Oznaka(oznakaTerena);
    }
}