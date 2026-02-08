package rs.raf.mikroservisi_projekat.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Termin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Teren teren;

    @ManyToOne(optional = false)
    private Trener trener;

    @ManyToOne(optional = false)
    private SportskaGrupa grupa;

    private LocalTime pocetak;
    private LocalTime kraj;
    private String danUNedelji;

    // TRENING, TAKMICENJE, SLOBODNO
    private String tip;
}
