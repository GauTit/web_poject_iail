package fr.ema.ceris.projet.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité représentant une école d'ingénieurs
 * Peut poster du contenu et être suivie par des élèves
 */
@Entity
@DiscriminatorValue("ECOLE")
public class Ecole extends Utilisateur {

    @NotBlank(message = "Le nom de l'école est obligatoire")
    @Column(nullable = false)
    private String nom;

    private String adresse;

    @Min(value = 0, message = "Le rang doit être positif")
    @Column(name = "`range`")
    private int range;

    @ElementCollection
    @CollectionTable(name = "ecole_contacts", joinColumns = @JoinColumn(name = "ecole_id"))
    @Column(name = "contact")
    private List<String> contact = new ArrayList<>();

    @OneToMany(mappedBy = "proprietaire", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Post> listePosts = new ArrayList<>();

    @OneToOne(mappedBy = "ecole", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Statistiques statistiques;

    // Constructeurs
    public Ecole() {
        super();
        super.setRole(Role.ECOLE);
    }

    public Ecole(String username, String email, String password, String nom) {
        super(username, email, password, Role.ECOLE);
        this.nom = nom;
    }

    // Méthodes métier selon le diagramme de classe

    /**
     * Crée un nouveau post pour cette école
     * @param titre le titre du post
     * @param contenu le contenu du post
     * @return le post créé
     */
    public Post createPost(String titre, String contenu) {
        Post post = new Post(titre, contenu, this);
        this.listePosts.add(post);
        return post;
    }

    // Getters et Setters (tous sauf setter pour listePosts comme spécifié)

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public int getRange() {
        return range;
    }

    public void setRange(int range) {
        this.range = range;
    }

    public List<String> getContact() {
        return contact;
    }

    public void setContact(List<String> contact) {
        this.contact = contact;
    }

    public List<Post> getListePosts() {
        return listePosts;
    }

    // Pas de setter pour listePosts comme spécifié dans le diagramme

    public Statistiques getStatistiques() {
        return statistiques;
    }

    public void setStatistiques(Statistiques statistiques) {
        this.statistiques = statistiques;
        if (statistiques != null) {
            statistiques.setEcole(this);
        }
    }

    @Override
    public String toString() {
        return "Ecole{" +
                "id=" + getId() +
                ", nom='" + nom + '\'' +
                ", username='" + getUsername() + '\'' +
                ", adresse='" + adresse + '\'' +
                ", range=" + range +
                '}';
    }
}
