package EDU.POLYTECH.ds_web5_smida_hamdi.controller;

import EDU.POLYTECH.ds_web5_smida_hamdi.security.JwtService;
import EDU.POLYTECH.ds_web5_smida_hamdi.dto.MyApiResponse;
import EDU.POLYTECH.ds_web5_smida_hamdi.entity.User;
import EDU.POLYTECH.ds_web5_smida_hamdi.repository.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/users")
@Tag(name = "Auth", description = "Inscription, connexion et compte connecte")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Operation(summary = "Register", description = "Cree un compte, le mot de passe est hache avec BCrypt.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Compte cree"),
            @ApiResponse(responseCode = "400", description = "Donnees invalides"),
            @ApiResponse(responseCode = "409", description = "Email deja pris")
    })
    @PostMapping("/register")
    public ResponseEntity<MyApiResponse<User>> register(@Valid @RequestBody User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email deja pris");
        }
        user.setId(null);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(MyApiResponse.success("User created", userRepository.save(user)));
    }

    @Operation(summary = "Login", description = "Renvoie un token JWT a coller dans le bouton Authorize.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Connexion reussie + token"),
            @ApiResponse(responseCode = "401", description = "Email inconnu ou mauvais mot de passe")
    })
    @PostMapping("/login")
    public MyApiResponse<Map<String, String>> login(@RequestBody Map<String, String> body) {
        User user = userRepository.findByEmail(body.get("email"))
                .filter(u -> body.get("password") != null && passwordEncoder.matches(body.get("password"), u.getPassword()))
                .orElseThrow(() -> new BadCredentialsException("Email ou mot de passe incorrect"));
        String token = jwtService.generateToken(user.getId(), user.getEmail());
        return MyApiResponse.success("Login successful", Map.of("token", token));
    }

    @Operation(summary = "Me", description = "Renvoie le compte connecte (token obligatoire).",
            security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Compte connecte"),
            @ApiResponse(responseCode = "401", description = "Token manquant, faux ou expire")
    })
    @GetMapping("/me")
    public MyApiResponse<User> me(@AuthenticationPrincipal User user) {
        return MyApiResponse.success("Current user", user);
    }
}
