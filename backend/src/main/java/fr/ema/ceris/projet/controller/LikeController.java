package fr.ema.ceris.projet.controller;

import fr.ema.ceris.projet.service.LikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

/**
 * Contrôleur pour gérer les likes
 */
@RestController
@RequestMapping("/api/likes")
@CrossOrigin(origins = "http://localhost:3000")
public class LikeController {

    @Autowired
    private LikeService likeService;

    /**
     * Liker un post
     * POST /api/likes/post/{postId}
     */
    @PostMapping("/post/{postId}")
    public ResponseEntity<Void> likePost(@PathVariable UUID postId) {
        likeService.likePost(postId);
        return ResponseEntity.ok().build();
    }

    /**
     * Unliker un post
     * DELETE /api/likes/post/{postId}
     */
    @DeleteMapping("/post/{postId}")
    public ResponseEntity<Void> unlikePost(@PathVariable UUID postId) {
        likeService.unlikePost(postId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Liker un commentaire
     * POST /api/likes/commentaire/{commentaireId}
     */
    @PostMapping("/commentaire/{commentaireId}")
    public ResponseEntity<Void> likeCommentaire(@PathVariable UUID commentaireId) {
        likeService.likeCommentaire(commentaireId);
        return ResponseEntity.ok().build();
    }

    /**
     * Unliker un commentaire
     * DELETE /api/likes/commentaire/{commentaireId}
     */
    @DeleteMapping("/commentaire/{commentaireId}")
    public ResponseEntity<Void> unlikeCommentaire(@PathVariable UUID commentaireId) {
        likeService.unlikeCommentaire(commentaireId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Compter les likes d'un post
     * GET /api/likes/post/{postId}/count
     */
    @GetMapping("/post/{postId}/count")
    public ResponseEntity<Long> countLikesByPost(@PathVariable UUID postId) {
        long count = likeService.countLikesByPost(postId);
        return ResponseEntity.ok(count);
    }

    /**
     * Compter les likes d'un commentaire
     * GET /api/likes/commentaire/{commentaireId}/count
     */
    @GetMapping("/commentaire/{commentaireId}/count")
    public ResponseEntity<Long> countLikesByCommentaire(@PathVariable UUID commentaireId) {
        long count = likeService.countLikesByCommentaire(commentaireId);
        return ResponseEntity.ok(count);
    }
}
