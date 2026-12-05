package tn.tp.dev.notification;

public record Notification(String id, String message, String patientName, String doctorName,
                           String slotTime, String createdAt) {
}
