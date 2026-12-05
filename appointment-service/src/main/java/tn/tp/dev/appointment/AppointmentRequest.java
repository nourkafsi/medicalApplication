package tn.tp.dev.appointment;

public record AppointmentRequest(Long doctorId, Long slotId, String patientName) {
}
