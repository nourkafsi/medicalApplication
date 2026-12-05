package tn.tp.dev.doctor;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class DoctorServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DoctorServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(DoctorRepository doctorRepository, SlotRepository slotRepository) {
        return args -> {
            Doctor d1 = doctorRepository.save(new Doctor(null, "Dr. Ahmed Ben Ali", "Cardiologie"));
            Doctor d2 = doctorRepository.save(new Doctor(null, "Dr. Salma Trabelsi", "Dermatologie"));
            Doctor d3 = doctorRepository.save(new Doctor(null, "Dr. Yassine Gharbi", "Pediatrie"));

            LocalDate tomorrow = LocalDate.now().plusDays(1);
            for (Doctor doctor : List.of(d1, d2, d3)) {
                for (int hour : new int[]{9, 10, 11, 14}) {
                    slotRepository.save(new Slot(null, doctor.getId(), tomorrow.atTime(hour, 0), false));
                }
            }
        };
    }
}
