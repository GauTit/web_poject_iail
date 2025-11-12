package fr.ema.ceris.projet.repository;

import fr.ema.ceris.projet.model.Ecole;
import fr.ema.ceris.projet.model.Statistiques;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * Repository pour l'entité Statistiques
 */
@Repository
public interface StatistiquesRepository extends JpaRepository<Statistiques, UUID> {

    Optional<Statistiques> findByEcole(Ecole ecole);

    Optional<Statistiques> findByEcoleId(UUID ecoleId);
}
