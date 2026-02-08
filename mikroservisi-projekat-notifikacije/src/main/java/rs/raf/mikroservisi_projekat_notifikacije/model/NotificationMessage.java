package rs.raf.mikroservisi_projekat_notifikacije.model;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class NotificationMessage {
    private Long korisnikId;
    private String email;
    private String type;   // rezervacija/izmena/otkazivanje
    private String text;
}
