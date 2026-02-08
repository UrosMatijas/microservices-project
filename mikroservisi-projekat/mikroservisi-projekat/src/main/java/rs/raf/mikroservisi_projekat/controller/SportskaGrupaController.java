package rs.raf.mikroservisi_projekat.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import rs.raf.mikroservisi_projekat.model.SportskaGrupa;
import rs.raf.mikroservisi_projekat.service.SportskaGrupaService;

import java.util.List;

@RestController
@RequestMapping("/api/grupe")
@RequiredArgsConstructor
public class SportskaGrupaController {

    private final SportskaGrupaService grupaService;

    @PostMapping
    public SportskaGrupa kreiraj(@RequestBody SportskaGrupa grupa) {
        return grupaService.sacuvaj(grupa);
    }

    @GetMapping
    public List<SportskaGrupa> sve() {
        return grupaService.sve();
    }

    @GetMapping("/tip-sporta/{tipSporta}")
    public List<SportskaGrupa> poTipuSporta(@PathVariable String tipSporta) {
        return grupaService.poTipuSporta(tipSporta);
    }

    @GetMapping("/tip-grupe")
    public List<SportskaGrupa> poTipuGrupe(@RequestParam boolean takmicarska) {
        return grupaService.poTipuGrupe(takmicarska);
    }
}

