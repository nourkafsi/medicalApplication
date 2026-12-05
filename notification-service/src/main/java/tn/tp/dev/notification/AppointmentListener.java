package tn.tp.dev.notification;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class AppointmentListener {

    private final NotificationService notificationService;

    public AppointmentListener(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @RabbitListener(queues = RabbitConfig.QUEUE)
    public void receiveAppointment(AppointmentEvent event) {
        String message = "Rendez-vous confirme : " + event.patientName() + " avec "
                + event.doctorName() + " le " + event.slotTime();
        System.out.println("Nouvel evenement recu : " + event);
        System.out.println("Notification : " + message);

        notificationService.add(new Notification(UUID.randomUUID().toString(), message,
                event.patientName(), event.doctorName(), event.slotTime(), Instant.now().toString()));
    }
}
