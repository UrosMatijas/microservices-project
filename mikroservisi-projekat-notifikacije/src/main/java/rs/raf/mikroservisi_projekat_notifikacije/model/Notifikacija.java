package rs.raf.mikroservisi_projekat_notifikacije.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifikacija")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notifikacija {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String text;

    private Long korisnikId;

    private String email;

    @ManyToOne(optional = false)
    private TipNotifikacije tip;

    private LocalDateTime vremeSlanja;
}
