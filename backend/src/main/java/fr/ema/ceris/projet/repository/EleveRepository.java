package fr.ema.ceris.projet.repository;

import fr.ema.ceris.projet.model.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * Repository pour l'entité Eleve
 */
@Repository
public interface EleveRepository extends JpaRepository<Eleve, UUID> {

    Optional<Eleve> findByUsername(String username);

    @Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END FROM Eleve e JOIN e.abonnements ecole WHERE e.id = :eleveId AND ecole.id = :ecoleId")
    boolean isAbonneToEcole(@Param("eleveId") UUID eleveId, @Param("ecoleId") UUID ecoleId);
}
