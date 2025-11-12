package fr.ema.ceris.projet.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité représentant un étudiant en prépa
 * Peut suivre des écoles, liker et commenter
 */
@Entity
@DiscriminatorValue("ELEVE")
public class Eleve extends Utilisateur {

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "eleve_abonnements",
        joinColumns = @JoinColumn(name = "eleve_id"),
        inverseJoinColumns = @JoinColumn(name = "ecole_id")
    )
    private List<Ecole> abonnements = new ArrayList<>();

    @OneToOne(mappedBy = "eleve", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private ListeDeLecture listeLecture;

    // Constructeurs
    public Eleve() {
        super();
        super.setRole(Role.ELEVE);
    }

    public Eleve(String username, String email, String password) {
        super(username, email, password, Role.ELEVE);
    }

    // Méthodes métier selon le diagramme de classe

    /**
     * Abonne l'élève à une école
     * @param ecole l'école à suivre
     * @param estConnecte vérifie si l'élève est connecté
     * @return true si l'abonnement a réussi
     */
    public boolean subscribing(Ecole ecole, boolean estConnecte) {
        if (estConnecte && ecole != null && !abonnements.contains(ecole)) {
            abonnements.add(ecole);
            return true;
        }
        return false;
    }

    /**
     * Like un post ou un commentaire
     * Implémenté via la création d'une entité Like dans le service
     */
    public void like() {
        // La logique sera implémentée dans le service
        // pour créer une entité Like associée au post/commentaire
    }

    /**
     * Retire un like d'un post ou commentaire
     * Implémenté via la suppression d'une entité Like dans le service
     */
    public void unliked() {
        // La logique sera implémentée dans le service
        // pour supprimer l'entité Like associée
    }

    // Getters et Setters

    public List<Ecole> getAbonnements() {
        return abonnements;
    }

    public void setAbonnements(List<Ecole> abonnements) {
        this.abonnements = abonnements;
    }

    public ListeDeLecture getListeLecture() {
        return listeLecture;
    }

    public void setListeLecture(ListeDeLecture listeLecture) {
        this.listeLecture = listeLecture;
        if (listeLecture != null) {
            listeLecture.setEleve(this);
        }
    }

    @Override
    public String toString() {
        return "Eleve{" +
                "id=" + getId() +
                ", username='" + getUsername() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", abonnementsCount=" + abonnements.size() +
                '}';
    }
}
