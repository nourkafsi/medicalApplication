package tn.tp.dev.doctor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorRepository doctorRepository;
    private final SlotRepository slotRepository;

    public DoctorController(DoctorRepository doctorRepository, SlotRepository slotRepository) {
        this.doctorRepository = doctorRepository;
        this.slotRepository = slotRepository;
    }

    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
    }

    // GET /doctors/1/slots  ou  /doctors/1/slots?availableOnly=true
    @GetMapping("/{id}/slots")
    public List<Slot> getSlots(@PathVariable Long id,
                               @RequestParam(defaultValue = "false") boolean availableOnly) {
        return availableOnly ? slotRepository.findByDoctorIdAndBookedFalse(id)
                             : slotRepository.findByDoctorId(id);
    }

    // ADMIN uniquement
    @PostMapping
    public Doctor addDoctor(@RequestBody Doctor doctor) {
        doctor.setId(null);
        return doctorRepository.save(doctor);
    }

    // ADMIN uniquement : ajouter un creneau de disponibilite
    @PostMapping("/{id}/slots")
    public Slot addSlot(@PathVariable Long id, @RequestBody Slot slot) {
        getDoctorById(id);
        slot.setId(null);
        slot.setDoctorId(id);
        slot.setBooked(false);
        return slotRepository.save(slot);
    }

    // Appele par appointment-service pour reserver un creneau
    @PutMapping("/{doctorId}/slots/{slotId}/book")
    public Slot bookSlot(@PathVariable Long doctorId, @PathVariable Long slotId) {
        Slot slot = slotRepository.findById(slotId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Slot not found"));
        if (!slot.getDoctorId().equals(doctorId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Slot does not belong to this doctor");
        }
        if (slot.isBooked()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Slot already booked");
        }
        slot.setBooked(true);
        return slotRepository.save(slot);
    }
}
