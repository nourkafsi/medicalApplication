# Plateforme de gestion de rendez-vous medicaux (Sujet 1)

Mini-projet Microservices - Spring Boot 3.3.2, Spring Cloud 2023.0.3, JDK 21 (group `tn.tp.dev`).

## Architecture

| Service | Port | Role | Notions |
|---|---|---|---|
| discovery-server | 8761 | Eureka Server | TP3 |
| api-gateway | 8888 | Point d'entree unique, routage via Eureka | TP3 |
| auth-service | 8081 | Login, generation du JWT | TP4 |
| doctor-service | 8082 | Medecins + calendrier de disponibilites (JPA/H2), **producteur du contrat** | TP2, TP4, TP6 |
| appointment-service | 8083 | Reservation d'un creneau, appelle doctor-service, **publie l'evenement RabbitMQ**, consommateur du contrat | TP2, TP4, TP5, TP6 |
| notification-service | 8084 | **WebFlux**, consomme l'evenement et expose les notifications (`Flux`) | TP5, TP7 |

Chaque projet est independant (importer chaque `pom.xml` dans IntelliJ, JDK 21).

## Ordre de demarrage

1. RabbitMQ : `docker compose up -d` (interface : http://localhost:15672, guest/guest)
2. discovery-server (verifier http://localhost:8761)
3. auth-service, doctor-service, appointment-service, notification-service
4. api-gateway

## Utilisateurs de test

- `admin` / `1234` (role ADMIN : peut creer medecins et creneaux)
- `patient` / `1234` (role PATIENT)

## Scenario de test (via la Gateway, port 8888)

```bash
# 1. Login -> recuperer le token
curl -X POST "http://localhost:8888/auth-service/auth/login" -H "Content-Type: application/json" -d "{\"username\":\"patient\",\"password\":\"1234\"}"

# 2. Liste des medecins et creneaux libres
curl http://localhost:8888/doctor-service/doctors -H "Authorization: Bearer <token>"
curl "http://localhost:8888/doctor-service/doctors/1/slots?availableOnly=true" -H "Authorization: Bearer <token>"

# 3. Prendre un rendez-vous
curl -X POST "http://localhost:8888/appointment-service/appointments" -H "Authorization: Bearer <token>" -H "Content-Type: application/json" -d "{\"doctorId\":1,\"slotId\":1,\"patientName\":\"Ahmed\"}"

# 4. Reessayer le meme creneau -> 409 Conflict
# 5. Notifications recues (Flux)
curl http://localhost:8888/notification-service/notifications -H "Authorization: Bearer <token>"
curl -N http://localhost:8888/notification-service/notifications/stream -H "Authorization: Bearer <token>"
```

PowerShell : utiliser `curl.exe` avec `--data-raw '{ "doctorId": 1, "slotId": 1, "patientName": "Ahmed" }'`.

Sans token : **403 Forbidden**. Token invalide ou expire : **401 Unauthorized**.
Ajouter un medecin (ADMIN) : `POST /doctor-service/doctors` avec `{"name":"Dr. X","specialty":"ORL"}`.
Console H2 : http://localhost:8082/h2-console (`jdbc:h2:mem:doctordb`) et http://localhost:8083/h2-console (`jdbc:h2:mem:appointmentdb`).

Resultat attendu : la console de notification-service affiche "Nouvel evenement recu" puis "Notification : Rendez-vous confirme ...".

## Test de contrat (Spring Cloud Contract)

1. Dans `doctor-service` : `mvn clean install` (genere les tests JUnit depuis `src/test/resources/contracts/get_doctor_by_id.groovy`, verifie l'API, et installe le stub dans le repository Maven local).
2. Dans `appointment-service` : `mvn test` -> `DoctorClientContractTest` appelle le stub (port 8090), sans demarrer doctor-service.
