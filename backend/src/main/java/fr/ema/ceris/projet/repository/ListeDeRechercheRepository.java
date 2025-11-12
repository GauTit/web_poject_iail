package fr.ema.ceris.projet.repository;

import fr.ema.ceris.projet.model.Eleve;
import fr.ema.ceris.projet.model.ListeDeRecherche;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repository pour l'entité ListeDeRecherche
 */
@Repository
public interface ListeDeRechercheRepository extends JpaRepository<ListeDeRecherche, UUID> {

    List<ListeDeRecherche> findByEleve(Eleve eleve);

    List<ListeDeRecherche> findByEleveId(UUID eleveId);
}
