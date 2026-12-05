package tn.tp.dev.aiassistant;

import java.util.List;

// Acces a l'annuaire des medecins (implemente par RestDoctorDirectory via doctor-service)
public interface DoctorDirectory {

    List<DoctorInfo> doctors(String authHeader);

    List<SlotInfo> availableSlots(Long doctorId, String authHeader);
}
