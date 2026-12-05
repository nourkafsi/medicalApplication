package tn.tp.dev.notification;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class NotificationService {

    private final List<Notification> store = new CopyOnWriteArrayList<>();
    private final Sinks.Many<Notification> sink = Sinks.many().multicast().directBestEffort();

    public void add(Notification notification) {
        store.add(notification);
        sink.tryEmitNext(notification);
    }

    public Flux<Notification> findAll() {
        return Flux.fromIterable(store);
    }

    // Flux "temps reel" des nouvelles notifications
    public Flux<Notification> stream() {
        return sink.asFlux();
    }
}
