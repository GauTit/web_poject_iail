package fr.ema.ceris.projet.repository;

import fr.ema.ceris.projet.model.Commentaire;
import fr.ema.ceris.projet.model.Like;
import fr.ema.ceris.projet.model.Post;
import fr.ema.ceris.projet.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * Repository pour l'entité Like
 */
@Repository
public interface LikeRepository extends JpaRepository<Like, UUID> {

    Optional<Like> findByAuteurAndPost(Utilisateur auteur, Post post);

    Optional<Like> findByAuteurAndCommentaire(Utilisateur auteur, Commentaire commentaire);

    boolean existsByAuteurAndPost(Utilisateur auteur, Post post);

    boolean existsByAuteurAndCommentaire(Utilisateur auteur, Commentaire commentaire);

    @Query("SELECT COUNT(l) FROM Like l WHERE l.post = :post")
    long countByPost(@Param("post") Post post);

    @Query("SELECT COUNT(l) FROM Like l WHERE l.commentaire = :commentaire")
    long countByCommentaire(@Param("commentaire") Commentaire commentaire);

    void deleteByAuteurAndPost(Utilisateur auteur, Post post);

    void deleteByAuteurAndCommentaire(Utilisateur auteur, Commentaire commentaire);
}
