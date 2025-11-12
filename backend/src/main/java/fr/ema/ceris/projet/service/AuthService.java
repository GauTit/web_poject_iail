package fr.ema.ceris.projet.service;

import fr.ema.ceris.projet.dto.AuthResponseDTO;
import fr.ema.ceris.projet.dto.LoginDTO;
import fr.ema.ceris.projet.dto.RegisterEcoleDTO;
import fr.ema.ceris.projet.dto.RegisterEleveDTO;
import fr.ema.ceris.projet.exception.BadRequestException;
import fr.ema.ceris.projet.model.*;
import fr.ema.ceris.projet.repository.EcoleRepository;
import fr.ema.ceris.projet.repository.EleveRepository;
import fr.ema.ceris.projet.repository.UtilisateurRepository;
import fr.ema.ceris.projet.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service d'authentification pour les 3 rôles : ECOLE, ELEVE, ADMIN
 */
@Service
public class AuthService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private EcoleRepository ecoleRepository;

    @Autowired
    private EleveRepository eleveRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider tokenProvider;

    /**
     * Inscription d'une école
     */
    @Transactional
    public AuthResponseDTO registerEcole(RegisterEcoleDTO registerDTO) {
        // Vérifier si le username existe déjà
        if (utilisateurRepository.existsByUsername(registerDTO.getUsername())) {
            throw new BadRequestException("Le username existe déjà");
        }

        // Vérifier si l'email existe déjà
        if (utilisateurRepository.existsByEmail(registerDTO.getEmail())) {
            throw new BadRequestException("L'email existe déjà");
        }

        // Créer une nouvelle école
        Ecole ecole = new Ecole();
        ecole.setUsername(registerDTO.getUsername());
        ecole.setEmail(registerDTO.getEmail());
        ecole.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        ecole.setNom(registerDTO.getNom());
        ecole.setAdresse(registerDTO.getAdresse());
        ecole.setRange(registerDTO.getRange());
        if (registerDTO.getContact() != null) {
            ecole.setContact(registerDTO.getContact());
        }

        // Créer les statistiques pour l'école
        Statistiques stats = new Statistiques(ecole);
        ecole.setStatistiques(stats);

        ecole = ecoleRepository.save(ecole);

        // Générer le token JWT
        String jwt = tokenProvider.generateTokenFromUsername(ecole.getUsername());

        return new AuthResponseDTO(jwt, ecole.getId(), ecole.getUsername(), ecole.getEmail(), ecole.getRole());
    }

    /**
     * Inscription d'un élève
     */
    @Transactional
    public AuthResponseDTO registerEleve(RegisterEleveDTO registerDTO) {
        // Vérifier si le username existe déjà
        if (utilisateurRepository.existsByUsername(registerDTO.getUsername())) {
            throw new BadRequestException("Le username existe déjà");
        }

        // Vérifier si l'email existe déjà
        if (utilisateurRepository.existsByEmail(registerDTO.getEmail())) {
            throw new BadRequestException("L'email existe déjà");
        }

        // Créer un nouvel élève
        Eleve eleve = new Eleve();
        eleve.setUsername(registerDTO.getUsername());
        eleve.setEmail(registerDTO.getEmail());
        eleve.setPassword(passwordEncoder.encode(registerDTO.getPassword()));

        // Créer la liste de lecture pour l'élève
        ListeDeLecture listeLecture = new ListeDeLecture("Ma liste de lecture", eleve);
        eleve.setListeLecture(listeLecture);

        eleve = eleveRepository.save(eleve);

        // Générer le token JWT
        String jwt = tokenProvider.generateTokenFromUsername(eleve.getUsername());

        return new AuthResponseDTO(jwt, eleve.getId(), eleve.getUsername(), eleve.getEmail(), eleve.getRole());
    }

    /**
     * Connexion (pour tous les types d'utilisateurs)
     */
    public AuthResponseDTO login(LoginDTO loginDTO) {
        // Authentifier l'utilisateur
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDTO.getUsernameOrEmail(),
                        loginDTO.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Générer le token JWT
        String jwt = tokenProvider.generateToken(authentication);

        // Récupérer l'utilisateur
        Utilisateur utilisateur = utilisateurRepository.findByUsername(loginDTO.getUsernameOrEmail())
                .orElseGet(() -> utilisateurRepository.findByEmail(loginDTO.getUsernameOrEmail())
                        .orElseThrow(() -> new BadRequestException("Utilisateur non trouvé")));

        return new AuthResponseDTO(jwt, utilisateur.getId(), utilisateur.getUsername(),
                utilisateur.getEmail(), utilisateur.getRole());
    }

    /**
     * Récupère l'utilisateur actuellement connecté
     */
    public Utilisateur getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return utilisateurRepository.findByUsername(username)
                .orElseThrow(() -> new BadRequestException("Utilisateur non trouvé"));
    }
}
