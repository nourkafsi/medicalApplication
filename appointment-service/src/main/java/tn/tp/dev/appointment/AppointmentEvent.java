package tn.tp.dev.appointment;

// Evenement publie dans RabbitMQ quand un rendez-vous est cree
public record AppointmentEvent(Long appointmentId, String patientName, Long doctorId,
                               String doctorName, String slotTime, String status) {
}
