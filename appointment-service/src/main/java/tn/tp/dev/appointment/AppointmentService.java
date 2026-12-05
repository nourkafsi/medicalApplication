package tn.tp.dev.appointment;

import org.springframework.stereotype.Service;

@Service
public class AppointmentService {

    private final AppointmentRepository repository;
    private final DoctorClient doctorClient;
    private final AppointmentPublisher publisher;

    public AppointmentService(AppointmentRepository repository, DoctorClient doctorClient,
                              AppointmentPublisher publisher) {
        this.repository = repository;
        this.doctorClient = doctorClient;
        this.publisher = publisher;
    }

    public Appointment create(AppointmentRequest request, String authHeader) {
        // 1. Verifier le medecin (appel REST a doctor-service)
        DoctorDto doctor = doctorClient.getDoctor(request.doctorId(), authHeader);
        // 2. Reserver le creneau (404 si inexistant, 409 si deja reserve)
        SlotDto slot = doctorClient.bookSlot(request.doctorId(), request.slotId(), authHeader);
        // 3. Enregistrer le rendez-vous
        Appointment appointment = repository.save(new Appointment(null, doctor.id(), doctor.name(),
                slot.id(), slot.dateTime().toString(), request.patientName(), "CONFIRMED"));
        // 4. Publier l'evenement (communication asynchrone)
        publisher.publish(new AppointmentEvent(appointment.getId(), appointment.getPatientName(),
                appointment.getDoctorId(), appointment.getDoctorName(),
                appointment.getSlotTime(), appointment.getStatus()));
        return appointment;
    }
}
