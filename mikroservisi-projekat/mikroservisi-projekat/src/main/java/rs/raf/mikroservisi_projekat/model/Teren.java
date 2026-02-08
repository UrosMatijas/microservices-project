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
public class Teren {

    @Id
    private String oznaka;
    private String tip;
    private int kapacitet;
    private boolean unutrasnji;
}
