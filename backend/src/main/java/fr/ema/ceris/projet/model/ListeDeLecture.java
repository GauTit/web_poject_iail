package fr.ema.ceris.projet.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Entité représentant une liste de lecture personnalisée d'un élève
 * Relation Many-to-Many avec Post
 */
@Entity
@Table(name = "listes_lecture")
public class ListeDeLecture {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    @NotBlank(message = "Le nom de la liste est obligatoire")
    @Column(nullable = false)
    private String name;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eleve_id", nullable = false, unique = true)
    private Eleve eleve;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "liste_lecture_posts",
        joinColumns = @JoinColumn(name = "liste_lecture_id"),
        inverseJoinColumns = @JoinColumn(name = "post_id")
    )
    private List<Post> liste = new ArrayList<>();

    // Constructeurs
    public ListeDeLecture() {
        // L'ID sera généré automatiquement par Hibernate
    }

    public ListeDeLecture(String name, Eleve eleve) {
        this.name = name;
        this.eleve = eleve;
    }

    // Méthodes utilitaires

    /**
     * Ajoute un post à la liste de lecture
     * @param post le post à ajouter
     */
    public void ajouterPost(Post post) {
        if (post != null && !liste.contains(post)) {
            liste.add(post);
        }
    }

    /**
     * Retire un post de la liste de lecture
     * @param post le post à retirer
     */
    public void retirerPost(Post post) {
        liste.remove(post);
    }

    // Getters et Setters

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Eleve getEleve() {
        return eleve;
    }

    public void setEleve(Eleve eleve) {
        this.eleve = eleve;
    }

    public List<Post> getListe() {
        return liste;
    }

    public void setListe(List<Post> liste) {
        this.liste = liste;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ListeDeLecture)) return false;
        ListeDeLecture that = (ListeDeLecture) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "ListeDeLecture{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", postsCount=" + liste.size() +
                '}';
    }
}
