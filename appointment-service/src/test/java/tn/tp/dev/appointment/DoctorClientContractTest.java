package tn.tp.dev.appointment;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.contract.stubrunner.spring.AutoConfigureStubRunner;
import org.springframework.cloud.contract.stubrunner.spring.StubRunnerProperties;

// Le test utilise le stub genere par doctor-service (mvn clean install), pas le vrai service
@SpringBootTest(properties = {
        "eureka.client.enabled=false",
        "spring.cloud.loadbalancer.enabled=false",
        "doctor-service.url=http://localhost:8090"
})
@AutoConfigureStubRunner(
        ids = "tn.tp.dev:doctor-service:+:stubs:8090",
        stubsMode = StubRunnerProperties.StubsMode.LOCAL
)
public class DoctorClientContractTest {

    @Autowired
    private DoctorClient doctorClient;

    @Test
    void shouldReturnStubbedDoctor() {
        DoctorDto doctor = doctorClient.getDoctor(1L, null);
        Assertions.assertEquals("Dr. Ahmed Ben Ali", doctor.name());
        Assertions.assertEquals("Cardiologie", doctor.specialty());
    }
}
