package rs.raf.mikroservisi_projekat.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rs.raf.mikroservisi_projekat.model.ReservationRecord;
import rs.raf.mikroservisi_projekat.service.RezervacijaService;

@RestController
@RequestMapping("/api/rezervacije")
@RequiredArgsConstructor
public class RezervacijaController {

    private final RezervacijaService rezervacijaService;

    @PostMapping
    public ResponseEntity<ReservationRecord> rezervisi(@RequestParam Long terminId,
                                                       @RequestParam Long korisnikId,
                                                       @RequestParam String email) throws Exception {
        return ResponseEntity.ok(rezervacijaService.rezervisi(terminId, korisnikId, email));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> otkazi(@PathVariable Long id) throws Exception {
        rezervacijaService.otkazi(id);
        return ResponseEntity.noContent().build();
    }
}
