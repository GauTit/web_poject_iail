package fr.ema.ceris.projet.repository;

import fr.ema.ceris.projet.model.Eleve;
import fr.ema.ceris.projet.model.ListeDeLecture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * Repository pour l'entité ListeDeLecture
 */
@Repository
public interface ListeDeLectureRepository extends JpaRepository<ListeDeLecture, UUID> {

    Optional<ListeDeLecture> findByEleve(Eleve eleve);

    Optional<ListeDeLecture> findByEleveId(UUID eleveId);
}
