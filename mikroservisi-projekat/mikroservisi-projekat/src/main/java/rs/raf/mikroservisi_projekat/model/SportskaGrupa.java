package rs.raf.mikroservisi_projekat.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SportskaGrupa {

    @Id
    private String oznaka;
    private String tipSporta;
    private int maxClanova;
    private boolean takmicarska; // true = takmicarska, false = rekreativna
}
