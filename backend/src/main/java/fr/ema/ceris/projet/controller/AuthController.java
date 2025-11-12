package fr.ema.ceris.projet.controller;

import fr.ema.ceris.projet.dto.AuthResponseDTO;
import fr.ema.ceris.projet.dto.LoginDTO;
import fr.ema.ceris.projet.dto.RegisterEcoleDTO;
import fr.ema.ceris.projet.dto.RegisterEleveDTO;
import fr.ema.ceris.projet.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur d'authentification
 * Endpoints publics pour l'inscription et la connexion
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired
    private AuthService authService;

    /**
     * Inscription d'une école
     * POST /api/auth/register/ecole
     */
    @PostMapping("/register/ecole")
    public ResponseEntity<AuthResponseDTO> registerEcole(@Valid @RequestBody RegisterEcoleDTO registerDTO) {
        AuthResponseDTO response = authService.registerEcole(registerDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Inscription d'un élève
     * POST /api/auth/register/eleve
     */
    @PostMapping("/register/eleve")
    public ResponseEntity<AuthResponseDTO> registerEleve(@Valid @RequestBody RegisterEleveDTO registerDTO) {
        AuthResponseDTO response = authService.registerEleve(registerDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Connexion (tous types d'utilisateurs)
     * POST /api/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginDTO loginDTO) {
        AuthResponseDTO response = authService.login(loginDTO);
        return ResponseEntity.ok(response);
    }

    /**
     * Test de connexion - endpoint public
     * GET /api/auth/test
     */
    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Auth controller fonctionne !");
    }
}
