package fr.ema.ceris.projet.repository;

import fr.ema.ceris.projet.model.Ecole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository pour l'entité Ecole
 */
@Repository
public interface EcoleRepository extends JpaRepository<Ecole, UUID> {

    Optional<Ecole> findByUsername(String username);

    Optional<Ecole> findByNom(String nom);

    List<Ecole> findByNomContainingIgnoreCase(String nom);

    List<Ecole> findByAdresseContainingIgnoreCase(String adresse);

    @Query("SELECT e FROM Ecole e ORDER BY e.range ASC")
    List<Ecole> findAllOrderByRange();

    @Query("SELECT COUNT(el) FROM Eleve el JOIN el.abonnements ecole WHERE ecole.id = :ecoleId")
    long countAbonnes(@Param("ecoleId") UUID ecoleId);
}
