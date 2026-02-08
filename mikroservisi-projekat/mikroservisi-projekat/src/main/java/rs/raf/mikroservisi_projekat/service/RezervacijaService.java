package rs.raf.mikroservisi_projekat.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import rs.raf.mikroservisi_projekat.model.ReservationRecord;
import rs.raf.mikroservisi_projekat.model.Termin;
import rs.raf.mikroservisi_projekat.repository.TerminRepository;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
@RequiredArgsConstructor
public class RezervacijaService {

    private final TerminRepository terminRepository;
    private final JmsTemplate jmsTemplate;

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final RestTemplate restTemplate = new RestTemplate();

    private final AtomicLong seq = new AtomicLong(1);
    private final Map<Long, ReservationRecord> rezervacije = new ConcurrentHashMap<>();
    private final Map<Long, Set<Long>> korisniciPoTerminu = new ConcurrentHashMap<>(); // terminId -> set korisnikId

    private final String queueName = "notification.queue";

    public ReservationRecord rezervisi(Long terminId, Long korisnikId, String email) throws Exception {
        Termin termin = terminRepository.findById(terminId)
                .orElseThrow(() -> new IllegalArgumentException("Termin ne postoji"));

        int kapacitet = termin.getGrupa().getMaxClanova();

        korisniciPoTerminu.putIfAbsent(terminId, ConcurrentHashMap.newKeySet());
        Set<Long> set = korisniciPoTerminu.get(terminId);

        if (set.contains(korisnikId)) {
            throw new IllegalStateException("Vec imate rezervaciju za ovaj termin.");
        }
        if (set.size() >= kapacitet) {
            throw new IllegalStateException("Termin je popunjen.");
        }

        set.add(korisnikId);
        long rezId = seq.getAndIncrement();

        ReservationRecord record = ReservationRecord.builder()
                .id(rezId)
                .terminId(terminId)
                .korisnikId(korisnikId)
                .email(email)
                .vreme(LocalDateTime.now())
                .build();

        rezervacije.put(rezId, record);

        Map<String, Object> msg = new HashMap<>();
        msg.put("korisnikId", korisnikId);
        msg.put("email", email);
        msg.put("type", "rezervacija");
        msg.put("text", "Uspesno ste rezervisali termin ID=" + terminId);

        jmsTemplate.convertAndSend(queueName, objectMapper.writeValueAsString(msg));

        try {
            String authServiceUrl = "http://localhost:8080";
            String url = authServiceUrl + "/api/auth/rezervacije/evidencija?userId=" + korisnikId + "&terminId=" + terminId;
            restTemplate.postForEntity(url, null, Void.class);
        } catch (Exception e) {
            System.err.println("Auth evidencija nije uspela: " + e.getMessage());
        }

        return record;
    }

    public void otkazi(Long rezervacijaId) throws Exception {
        ReservationRecord record = rezervacije.remove(rezervacijaId);
        if (record == null) {
            throw new IllegalArgumentException("Rezervacija ne postoji.");
        }

        Set<Long> set = korisniciPoTerminu.get(record.getTerminId());
        if (set != null) set.remove(record.getKorisnikId());

        Map<String, Object> msg = new HashMap<>();
        msg.put("korisnikId", record.getKorisnikId());
        msg.put("email", record.getEmail());
        msg.put("type", "otkazivanje");
        msg.put("text", "Otkazali ste rezervaciju za termin ID=" + record.getTerminId());

        jmsTemplate.convertAndSend(queueName, objectMapper.writeValueAsString(msg));
    }
}
