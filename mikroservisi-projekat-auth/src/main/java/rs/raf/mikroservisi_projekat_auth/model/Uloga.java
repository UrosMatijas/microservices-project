package rs.raf.mikroservisi_projekat_auth.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "uloga")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Uloga {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column
    private String description;
}
