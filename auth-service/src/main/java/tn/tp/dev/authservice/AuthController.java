package tn.tp.dev.authservice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    // Utilisateurs de demonstration : admin (gere les medecins) et patient (prend des rendez-vous)
    private static final Map<String, String> PASSWORDS = Map.of("admin", "1234", "patient", "1234");
    private static final Map<String, String> ROLES = Map.of("admin", "ADMIN", "patient", "PATIENT");

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user) {
        String expected = PASSWORDS.get(user.getUsername());
        if (expected != null && expected.equals(user.getPassword())) {
            return ResponseEntity.ok(jwtService.generateToken(user.getUsername(), ROLES.get(user.getUsername())));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
    }
}
