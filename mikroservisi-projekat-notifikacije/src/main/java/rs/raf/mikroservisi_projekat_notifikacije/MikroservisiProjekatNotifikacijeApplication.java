package rs.raf.mikroservisi_projekat_notifikacije;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jms.annotation.EnableJms;

@SpringBootApplication
@EnableJms
public class MikroservisiProjekatNotifikacijeApplication {
    public static void main(String[] args) {
        SpringApplication.run(MikroservisiProjekatNotifikacijeApplication.class, args);
    }
}