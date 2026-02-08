package rs.raf.mikroservisi_projekat.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rs.raf.mikroservisi_projekat.model.Teren;
import rs.raf.mikroservisi_projekat.service.TerenService;

import java.util.List;

@RestController
@RequestMapping("/api/tereni")
@RequiredArgsConstructor
public class TerenController {

    private final TerenService terenService;

    @PostMapping
    public Teren kreiraj(@RequestBody Teren teren) {
        return terenService.sacuvaj(teren);
    }

    @GetMapping("/{oznaka}")
    public ResponseEntity<Teren> poOznaci(@PathVariable String oznaka) {
        return terenService.poOznaci(oznaka)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Teren> svi() {
        return terenService.svi();
    }
}

