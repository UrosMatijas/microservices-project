package rs.raf.mikroservisi_projekat.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rs.raf.mikroservisi_projekat.model.Termin;
import rs.raf.mikroservisi_projekat.service.TerminService;

import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/termini")
@RequiredArgsConstructor
public class TerminController {

    private final TerminService terminService;

    @PostMapping
    public ResponseEntity<Termin> kreiraj(@RequestBody Termin termin) {
        Termin sacuvan = terminService.dodajTermin(termin);
        return ResponseEntity.ok(sacuvan);
    }

    @GetMapping
    public List<Termin> svi() {
        return terminService.svi();
    }

    @DeleteMapping
    public ResponseEntity<Void> obrisi(@RequestParam String teren,
                                       @RequestParam String dan,
                                       @RequestParam String pocetak) {
        terminService.obrisiTermin(teren, dan, LocalTime.parse(pocetak));
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/sortirano")
    public List<Termin> sviSortirano(@RequestParam String kriterijum,
                                     @RequestParam(defaultValue = "asc") String smer) {
        return terminService.sviSortirano(kriterijum, smer);
    }

    @GetMapping("/raspored")
    public List<Termin> terminiZaDanITeren(@RequestParam String dan,
                                           @RequestParam String teren) {
        return terminService.terminiZaDanITeren(dan, teren);
    }

    @GetMapping("/grupa/{oznakaGrupe}")
    public List<Termin> terminiZaGrupu(@PathVariable String oznakaGrupe) {
        return terminService.terminiZaGrupu(oznakaGrupe);
    }

    @GetMapping("/trener/{trenerId}")
    public List<Termin> terminiZaTrenera(@PathVariable Long trenerId) {
        return terminService.terminiZaTrenera(trenerId);
    }

    @GetMapping("/tip-grupe")
    public List<Termin> terminiZaTipGrupe(@RequestParam boolean takmicarska) {
        return terminService.terminiZaTipGrupe(takmicarska);
    }

    @GetMapping("/tip-termina/{tip}")
    public List<Termin> terminiZaTipTermina(@PathVariable String tip) {
        return terminService.terminiZaTipTermina(tip);
    }

    @GetMapping("/teren/{oznakaTerena}")
    public List<Termin> terminiZaTeren(@PathVariable String oznakaTerena) {
        return terminService.terminiZaTeren(oznakaTerena);
    }
}
