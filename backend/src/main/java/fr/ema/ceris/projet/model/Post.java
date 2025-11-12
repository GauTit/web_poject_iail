package fr.ema.ceris.projet.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Entité représentant un post publié par une école
 */
@Entity
@Table(name = "posts")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    @NotBlank(message = "Le titre est obligatoire")
    @Column(nullable = false)
    private String titre;

    @NotBlank(message = "Le contenu est obligatoire")
    @Column(nullable = false, length = 10000)
    private String contenu;

    @CreationTimestamp
    @Column(name = "date_publication", nullable = false, updatable = false)
    private LocalDateTime date;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proprietaire_id", nullable = false)
    private Ecole proprietaire;

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Commentaire> commentaires = new ArrayList<>();

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Like> likes = new ArrayList<>();

    @Column(nullable = false)
    private int archives = 0;

    // Champ optionnel pour les fichiers uploadés
    @Column(length = 500)
    private String fichierUrl;

    // Constructeurs
    public Post() {
        // L'ID sera généré automatiquement par Hibernate
    }

    public Post(String titre, String contenu, Ecole proprietaire) {
        this();
        this.titre = titre;
        this.contenu = contenu;
        this.proprietaire = proprietaire;
    }

    // Méthodes métier selon le diagramme de classe

    /**
     * Édite le post
     * @param titre nouveau titre
     * @param contenu nouveau contenu
     */
    public void edit(String titre, String contenu) {
        if (titre != null && !titre.isBlank()) {
            this.titre = titre;
        }
        if (contenu != null && !contenu.isBlank()) {
            this.contenu = contenu;
        }
    }

    /**
     * Marque le post comme supprimé (soft delete)
     * La suppression réelle sera gérée par le service
     */
    public void delete() {
        this.archives = 1;
    }

    // Getters et Setters

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Ecole getProprietaire() {
        return proprietaire;
    }

    public void setProprietaire(Ecole proprietaire) {
        this.proprietaire = proprietaire;
    }

    public List<Commentaire> getCommentaires() {
        return commentaires;
    }

    public void setCommentaires(List<Commentaire> commentaires) {
        this.commentaires = commentaires;
    }

    public List<Like> getLikes() {
        return likes;
    }

    public void setLikes(List<Like> likes) {
        this.likes = likes;
    }

    public int getArchives() {
        return archives;
    }

    public void setArchives(int archives) {
        this.archives = archives;
    }

    public String getFichierUrl() {
        return fichierUrl;
    }

    public void setFichierUrl(String fichierUrl) {
        this.fichierUrl = fichierUrl;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Post)) return false;
        Post post = (Post) o;
        return id != null && id.equals(post.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Post{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", date=" + date +
                ", archives=" + archives +
                '}';
    }
}
