package rs.raf.mikroservisi_projekat_notifikacije.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rs.raf.mikroservisi_projekat_notifikacije.model.*;

import rs.raf.mikroservisi_projekat_notifikacije.repository.NotifikacijaRepository;
import rs.raf.mikroservisi_projekat_notifikacije.repository.TipNotifikacijeRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotifikacijaService {

    private final NotifikacijaRepository notifikacijaRepository;
    private final TipNotifikacijeRepository tipRepository;
    private final JavaMailSender mailSender;
    private final ObjectMapper objectMapper;

    @JmsListener(destination = "notification.queue")
    public void onMessage(String json) throws Exception {
        NotificationMessage msg = objectMapper.readValue(json, NotificationMessage.class);

        TipNotifikacije tip = tipRepository.findByName(msg.getType())
                .orElseGet(() -> tipRepository.save(
                        TipNotifikacije.builder()
                                .name(msg.getType())
                                .textTemplate(msg.getType())
                                .build()
                ));

        Notifikacija n = Notifikacija.builder()
                .korisnikId(msg.getKorisnikId())
                .email(msg.getEmail())
                .text(msg.getText())
                .tip(tip)
                .vremeSlanja(LocalDateTime.now())
                .build();

        sendEmail(n.getEmail(), "Notifikacija - " + tip.getName(), n.getText());

        notifikacijaRepository.save(n);
    }

    @Transactional
    public Notifikacija posalji(Notifikacija input) {
        TipNotifikacije tip = tipRepository.findById(input.getTip().getId())
                .orElseThrow(() -> new IllegalArgumentException("Tip notifikacije ne postoji"));

        sendEmail(input.getEmail(), "Notifikacija - " + tip.getName(), input.getText());

        input.setVremeSlanja(LocalDateTime.now());
        input.setTip(tip);

        return notifikacijaRepository.save(input);
    }

    public List<Notifikacija> zaKorisnika(Long korisnikId) {
        return notifikacijaRepository.findByKorisnikId(korisnikId);
    }

    @Transactional
    public TipNotifikacije kreirajTip(TipNotifikacije tip) {
        return tipRepository.findByName(tip.getName())
                .orElseGet(() -> tipRepository.save(tip));
    }

    @Transactional
    public TipNotifikacije izmeniTip(Long id, TipNotifikacije updated) {
        TipNotifikacije tip = tipRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tip notifikacije ne postoji"));
        if (updated.getName() != null) tip.setName(updated.getName());
        if (updated.getTextTemplate() != null) tip.setTextTemplate(updated.getTextTemplate());
        return tipRepository.save(tip);
    }

    @Transactional
    public void obrisiTip(Long id) {
        tipRepository.deleteById(id);
    }

    private void sendEmail(String to, String subject, String body) {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setTo(to);
            msg.setSubject(subject);
            msg.setText(body);
            mailSender.send(msg);
        } catch (Exception e) {
            System.err.println("Email nije poslat: " + e.getMessage());
        }
    }
}
