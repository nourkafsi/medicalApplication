package tn.tp.dev.appointment;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService service;
    private final AppointmentRepository repository;

    public AppointmentController(AppointmentService service, AppointmentRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @PostMapping
    public Appointment createAppointment(@RequestBody AppointmentRequest request,
                                         @RequestHeader("Authorization") String authHeader) {
        return service.create(request, authHeader);
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found"));
    }

    @GetMapping("/patient/{name}")
    public List<Appointment> getByPatient(@PathVariable String name) {
        return repository.findByPatientName(name);
    }
}
