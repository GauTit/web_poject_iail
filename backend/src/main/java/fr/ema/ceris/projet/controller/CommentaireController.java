package fr.ema.ceris.projet.controller;

import fr.ema.ceris.projet.dto.CommentaireDTO;
import fr.ema.ceris.projet.dto.CreateCommentaireDTO;
import fr.ema.ceris.projet.service.CommentaireService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Contrôleur pour gérer les commentaires
 */
@RestController
@RequestMapping("/api/commentaires")
@CrossOrigin(origins = "http://localhost:3000")
public class CommentaireController {

    @Autowired
    private CommentaireService commentaireService;

    /**
     * Créer un nouveau commentaire
     * POST /api/commentaires
     */
    @PostMapping
    public ResponseEntity<CommentaireDTO> createCommentaire(@Valid @RequestBody CreateCommentaireDTO createDTO) {
        CommentaireDTO commentaire = commentaireService.createCommentaire(createDTO);
        return new ResponseEntity<>(commentaire, HttpStatus.CREATED);
    }

    /**
     * Récupérer les commentaires d'un post (avec threads)
     * GET /api/commentaires/post/{postId}
     */
    @GetMapping("/post/{postId}")
    public ResponseEntity<List<CommentaireDTO>> getCommentairesByPost(@PathVariable UUID postId) {
        List<CommentaireDTO> commentaires = commentaireService.getCommentairesByPost(postId);
        return ResponseEntity.ok(commentaires);
    }

    /**
     * Récupérer un commentaire par ID
     * GET /api/commentaires/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<CommentaireDTO> getCommentaireById(@PathVariable UUID id) {
        CommentaireDTO commentaire = commentaireService.getCommentaireById(id);
        return ResponseEntity.ok(commentaire);
    }

    /**
     * Mettre à jour un commentaire
     * PUT /api/commentaires/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<CommentaireDTO> updateCommentaire(
            @PathVariable UUID id,
            @RequestBody Map<String, String> body) {
        String nouveauContenu = body.get("contenu");
        CommentaireDTO commentaire = commentaireService.updateCommentaire(id, nouveauContenu);
        return ResponseEntity.ok(commentaire);
    }

    /**
     * Supprimer un commentaire
     * DELETE /api/commentaires/{id}
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ECOLE', 'ELEVE', 'ADMIN')")
    public ResponseEntity<Void> deleteCommentaire(@PathVariable UUID id) {
        commentaireService.deleteCommentaire(id);
        return ResponseEntity.noContent().build();
    }
}
