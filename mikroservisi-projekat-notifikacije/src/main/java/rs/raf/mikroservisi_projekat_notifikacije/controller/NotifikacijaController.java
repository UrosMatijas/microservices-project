package rs.raf.mikroservisi_projekat_notifikacije.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rs.raf.mikroservisi_projekat_notifikacije.model.Notifikacija;
import rs.raf.mikroservisi_projekat_notifikacije.model.TipNotifikacije;
import rs.raf.mikroservisi_projekat_notifikacije.service.NotifikacijaService;

import java.util.List;

@RestController
@RequestMapping("/api/notifikacije")
@RequiredArgsConstructor
public class NotifikacijaController {

    private final NotifikacijaService notifikacijaService;

    @PostMapping("/slanje")
    public ResponseEntity<Notifikacija> slanje(@RequestBody Notifikacija notifikacija) {
        return new ResponseEntity<>(notifikacijaService.posalji(notifikacija), HttpStatus.ACCEPTED);
    }

    @GetMapping("/{korisnikId}")
    public List<Notifikacija> zaKorisnika(@PathVariable Long korisnikId) {
        return notifikacijaService.zaKorisnika(korisnikId);
    }

    @PostMapping("/tipovi")
    public ResponseEntity<TipNotifikacije> kreirajTip(@RequestBody TipNotifikacije tip) {
        return new ResponseEntity<>(notifikacijaService.kreirajTip(tip), HttpStatus.CREATED);
    }

    @PutMapping("/tipovi/{id}")
    public TipNotifikacije izmeniTip(@PathVariable Long id, @RequestBody TipNotifikacije tip) {
        return notifikacijaService.izmeniTip(id, tip);
    }

    @DeleteMapping("/tipovi/{id}")
    public ResponseEntity<Void> obrisiTip(@PathVariable Long id) {
        notifikacijaService.obrisiTip(id);
        return ResponseEntity.noContent().build();
    }
}
