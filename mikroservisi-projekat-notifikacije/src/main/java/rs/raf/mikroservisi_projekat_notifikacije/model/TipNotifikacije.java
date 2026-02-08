package rs.raf.mikroservisi_projekat_notifikacije.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tip_notifikacije")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipNotifikacije {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true)
    private String name; // rezervacija/izmena/otkazivanje

    @Column
    private String textTemplate;
}
