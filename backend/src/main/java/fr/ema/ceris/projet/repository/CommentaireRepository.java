package fr.ema.ceris.projet.repository;

import fr.ema.ceris.projet.model.Commentaire;
import fr.ema.ceris.projet.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repository pour l'entité Commentaire
 */
@Repository
public interface CommentaireRepository extends JpaRepository<Commentaire, UUID> {

    List<Commentaire> findByPost(Post post);

    @Query("SELECT c FROM Commentaire c WHERE c.post = :post AND c.parentCommentaire IS NULL ORDER BY c.date DESC")
    List<Commentaire> findTopLevelCommentsByPost(@Param("post") Post post);

    @Query("SELECT c FROM Commentaire c WHERE c.parentCommentaire.id = :parentId ORDER BY c.date ASC")
    List<Commentaire> findRepliesByParentId(@Param("parentId") UUID parentId);

    @Query("SELECT c FROM Commentaire c WHERE c.auteur.id = :auteurId ORDER BY c.date DESC")
    List<Commentaire> findByAuteurId(@Param("auteurId") UUID auteurId);
}
