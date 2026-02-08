package rs.raf.mikroservisi_projekat.model;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationRecord {
    private Long id;
    private Long terminId;
    private Long korisnikId;
    private String email;
    private LocalDateTime vreme;
}
