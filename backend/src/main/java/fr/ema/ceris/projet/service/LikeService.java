package fr.ema.ceris.projet.service;

import fr.ema.ceris.projet.exception.BadRequestException;
import fr.ema.ceris.projet.exception.ResourceNotFoundException;
import fr.ema.ceris.projet.model.*;
import fr.ema.ceris.projet.repository.CommentaireRepository;
import fr.ema.ceris.projet.repository.LikeRepository;
import fr.ema.ceris.projet.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Service pour gérer les likes
 */
@Service
public class LikeService {

    @Autowired
    private LikeRepository likeRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private CommentaireRepository commentaireRepository;

    @Autowired
    private AuthService authService;

    /**
     * Like un post
     */
    @Transactional
    public void likePost(UUID postId) {
        Utilisateur currentUser = authService.getCurrentUser();
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", postId));

        // Vérifier si l'utilisateur a déjà liké ce post
        if (likeRepository.existsByAuteurAndPost(currentUser, post)) {
            throw new BadRequestException("Vous avez déjà liké ce post");
        }

        Like like = new Like(currentUser, post);
        likeRepository.save(like);

        // Mettre à jour les statistiques de l'école
        Ecole ecole = post.getProprietaire();
        if (ecole.getStatistiques() != null) {
            ecole.getStatistiques().incrementerLikes();
        }
    }

    /**
     * Unlike un post
     */
    @Transactional
    public void unlikePost(UUID postId) {
        Utilisateur currentUser = authService.getCurrentUser();
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", postId));

        Like like = likeRepository.findByAuteurAndPost(currentUser, post)
                .orElseThrow(() -> new BadRequestException("Vous n'avez pas liké ce post"));

        likeRepository.delete(like);

        // Mettre à jour les statistiques de l'école
        Ecole ecole = post.getProprietaire();
        if (ecole.getStatistiques() != null) {
            ecole.getStatistiques().decrementerLikes();
        }
    }

    /**
     * Like un commentaire
     */
    @Transactional
    public void likeCommentaire(UUID commentaireId) {
        Utilisateur currentUser = authService.getCurrentUser();
        Commentaire commentaire = commentaireRepository.findById(commentaireId)
                .orElseThrow(() -> new ResourceNotFoundException("Commentaire", "id", commentaireId));

        // Vérifier si l'utilisateur a déjà liké ce commentaire
        if (likeRepository.existsByAuteurAndCommentaire(currentUser, commentaire)) {
            throw new BadRequestException("Vous avez déjà liké ce commentaire");
        }

        Like like = new Like(currentUser, commentaire);
        likeRepository.save(like);
    }

    /**
     * Unlike un commentaire
     */
    @Transactional
    public void unlikeCommentaire(UUID commentaireId) {
        Utilisateur currentUser = authService.getCurrentUser();
        Commentaire commentaire = commentaireRepository.findById(commentaireId)
                .orElseThrow(() -> new ResourceNotFoundException("Commentaire", "id", commentaireId));

        Like like = likeRepository.findByAuteurAndCommentaire(currentUser, commentaire)
                .orElseThrow(() -> new BadRequestException("Vous n'avez pas liké ce commentaire"));

        likeRepository.delete(like);
    }

    /**
     * Compte le nombre de likes d'un post
     */
    public long countLikesByPost(UUID postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", postId));
        return likeRepository.countByPost(post);
    }

    /**
     * Compte le nombre de likes d'un commentaire
     */
    public long countLikesByCommentaire(UUID commentaireId) {
        Commentaire commentaire = commentaireRepository.findById(commentaireId)
                .orElseThrow(() -> new ResourceNotFoundException("Commentaire", "id", commentaireId));
        return likeRepository.countByCommentaire(commentaire);
    }
}
