package tn.tp.dev.appointment;

import java.time.LocalDateTime;

public record SlotDto(Long id, Long doctorId, LocalDateTime dateTime, boolean booked) {
}
