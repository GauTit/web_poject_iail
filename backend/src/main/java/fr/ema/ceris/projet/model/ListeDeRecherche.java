package fr.ema.ceris.projet.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Entité représentant une liste de résultats de recherche d'écoles
 * Utilisée pour stocker et afficher les résultats de recherche aux élèves
 */
@Entity
@Table(name = "listes_recherche")
public class ListeDeRecherche {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    // Optionnel : associer une recherche à un élève pour l'historique
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eleve_id")
    private Eleve eleve;

    @Column(length = 500)
    private String critereRecherche;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "liste_recherche_ecoles",
        joinColumns = @JoinColumn(name = "liste_recherche_id"),
        inverseJoinColumns = @JoinColumn(name = "ecole_id")
    )
    private List<Ecole> liste = new ArrayList<>();

    // Constructeurs
    public ListeDeRecherche() {
        // L'ID sera généré automatiquement par Hibernate
    }

    public ListeDeRecherche(List<Ecole> liste) {
        this();
        this.liste = liste;
    }

    public ListeDeRecherche(Eleve eleve, String critereRecherche) {
        this();
        this.eleve = eleve;
        this.critereRecherche = critereRecherche;
    }

    // Méthodes utilitaires

    /**
     * Ajoute une école à la liste de résultats
     * @param ecole l'école à ajouter
     */
    public void ajouterEcole(Ecole ecole) {
        if (ecole != null && !liste.contains(ecole)) {
            liste.add(ecole);
        }
    }

    /**
     * Retire une école de la liste
     * @param ecole l'école à retirer
     */
    public void retirerEcole(Ecole ecole) {
        liste.remove(ecole);
    }

    /**
     * Vide la liste de résultats
     */
    public void viderListe() {
        liste.clear();
    }

    // Getters et Setters

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Eleve getEleve() {
        return eleve;
    }

    public void setEleve(Eleve eleve) {
        this.eleve = eleve;
    }

    public String getCritereRecherche() {
        return critereRecherche;
    }

    public void setCritereRecherche(String critereRecherche) {
        this.critereRecherche = critereRecherche;
    }

    public List<Ecole> getListe() {
        return liste;
    }

    public void setListe(List<Ecole> liste) {
        this.liste = liste;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ListeDeRecherche)) return false;
        ListeDeRecherche that = (ListeDeRecherche) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "ListeDeRecherche{" +
                "id=" + id +
                ", critereRecherche='" + critereRecherche + '\'' +
                ", ecolesCount=" + liste.size() +
                '}';
    }
}
