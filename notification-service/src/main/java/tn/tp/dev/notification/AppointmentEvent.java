package tn.tp.dev.notification;

public record AppointmentEvent(Long appointmentId, String patientName, Long doctorId,
                               String doctorName, String slotTime, String status) {
}
