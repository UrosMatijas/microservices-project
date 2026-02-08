package rs.raf.mikroservisi_projekat.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rs.raf.mikroservisi_projekat.model.Teren;
import rs.raf.mikroservisi_projekat.repository.TerenRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TerenService {

    private final TerenRepository terenRepository;

    public Teren sacuvaj(Teren teren) {
        return terenRepository.save(teren);
    }

    public List<Teren> svi() {
        return terenRepository.findAll();
    }

    public Optional<Teren> poOznaci(String oznaka) {
        return terenRepository.findById(oznaka);
    }
}
