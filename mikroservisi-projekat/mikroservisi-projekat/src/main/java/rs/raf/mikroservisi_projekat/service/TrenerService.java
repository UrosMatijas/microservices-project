package rs.raf.mikroservisi_projekat.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rs.raf.mikroservisi_projekat.model.Trener;
import rs.raf.mikroservisi_projekat.repository.TrenerRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrenerService {

    private final TrenerRepository trenerRepository;

    public Trener sacuvaj(Trener trener) {
        return trenerRepository.save(trener);
    }

    public List<Trener> svi() {
        return trenerRepository.findAll();
    }

    public List<Trener> poImenuIPrezimenu(String ime, String prezime) {
        return trenerRepository.findByImeAndPrezime(ime, prezime);
    }
}
