package tn.tp.dev.appointment;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class AppointmentPublisher {

    private final RabbitTemplate rabbitTemplate;

    public AppointmentPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publish(AppointmentEvent event) {
        try {
            rabbitTemplate.convertAndSend(AppConfig.EXCHANGE, AppConfig.ROUTING_KEY, event);
            System.out.println("Evenement publie : " + event);
        } catch (Exception e) {
            System.err.println("Erreur de publication RabbitMQ : " + e.getMessage());
        }
    }
}
