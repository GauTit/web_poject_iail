package fr.ema.ceris.projet.repository;

import fr.ema.ceris.projet.model.Ecole;
import fr.ema.ceris.projet.model.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repository pour l'entité Post
 */
@Repository
public interface PostRepository extends JpaRepository<Post, UUID> {

    List<Post> findByProprietaire(Ecole ecole);

    List<Post> findByProprietaireOrderByDateDesc(Ecole ecole);

    @Query("SELECT p FROM Post p WHERE p.archives = 0 ORDER BY p.date DESC")
    List<Post> findAllNonArchived();

    @Query("SELECT p FROM Post p WHERE p.archives = 0 ORDER BY p.date DESC")
    Page<Post> findAllNonArchived(Pageable pageable);

    @Query("SELECT p FROM Post p WHERE p.proprietaire = :ecole AND p.archives = 0 ORDER BY p.date DESC")
    List<Post> findByProprietaireNonArchived(@Param("ecole") Ecole ecole);

    @Query("SELECT p FROM Post p WHERE p.archives = 0 AND (LOWER(p.titre) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(p.contenu) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Post> searchByKeyword(@Param("keyword") String keyword);

    @Query("SELECT p FROM Post p WHERE p.archives = 0 ORDER BY SIZE(p.likes) DESC")
    Page<Post> findAllOrderByLikesDesc(Pageable pageable);

    @Query("SELECT p FROM Post p JOIN p.proprietaire e WHERE p.archives = 0 AND e.id = :ecoleId ORDER BY p.date DESC")
    List<Post> findByEcoleIdNonArchived(@Param("ecoleId") UUID ecoleId);
}
