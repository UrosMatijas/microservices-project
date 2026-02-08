package rs.raf.mikroservisi_projekat.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import rs.raf.mikroservisi_projekat.model.Trener;
import rs.raf.mikroservisi_projekat.service.TrenerService;

import java.util.List;

@RestController
@RequestMapping("/api/treneri")
@RequiredArgsConstructor
public class TrenerController {

    private final TrenerService trenerService;

    @PostMapping
    public Trener kreiraj(@RequestBody Trener trener) {
        return trenerService.sacuvaj(trener);
    }

    @GetMapping
    public List<Trener> svi() {
        return trenerService.svi();
    }

    @GetMapping("/pretraga")
    public List<Trener> poImenuIPrezimenu(@RequestParam String ime,
                                          @RequestParam String prezime) {
        return trenerService.poImenuIPrezimenu(ime, prezime);
    }
}
