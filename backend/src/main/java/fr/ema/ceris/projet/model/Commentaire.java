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
 * Entité représentant un commentaire sur un post ou un autre commentaire
 * Support des commentaires imbriqués (threads)
 */
@Entity
@Table(name = "commentaires")
public class Commentaire {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    @NotBlank(message = "Le contenu est obligatoire")
    @Column(nullable = false, length = 2000)
    private String contenu;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auteur_id", nullable = false)
    private Utilisateur auteur;

    @CreationTimestamp
    @Column(name = "date_creation", nullable = false, updatable = false)
    private LocalDateTime date;

    // Relation vers le post (peut être null si c'est une réponse à un commentaire)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id")
    private Post post;

    // Relation self-référencée pour les réponses aux commentaires (thread)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_commentaire_id")
    private Commentaire parentCommentaire;

    @OneToMany(mappedBy = "parentCommentaire", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Commentaire> commentaires = new ArrayList<>();

    @OneToMany(mappedBy = "commentaire", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Like> likes = new ArrayList<>();

    // Constructeurs
    public Commentaire() {
        // L'ID sera généré automatiquement par Hibernate
    }

    public Commentaire(String contenu, Utilisateur auteur) {
        this();
        this.contenu = contenu;
        this.auteur = auteur;
    }

    // Méthodes métier selon le diagramme de classe

    /**
     * Édite le contenu du commentaire
     * @param contenu nouveau contenu
     */
    public void edit(String contenu) {
        if (contenu != null && !contenu.isBlank()) {
            this.contenu = contenu;
        }
    }

    /**
     * Supprime le commentaire
     * La suppression sera gérée par le service (cascade)
     */
    public void delete() {
        // La suppression cascade sera gérée par JPA
    }

    // Getters et Setters

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
    }

    public Utilisateur getAuteur() {
        return auteur;
    }

    public void setAuteur(Utilisateur auteur) {
        this.auteur = auteur;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }

    public Commentaire getParentCommentaire() {
        return parentCommentaire;
    }

    public void setParentCommentaire(Commentaire parentCommentaire) {
        this.parentCommentaire = parentCommentaire;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Commentaire)) return false;
        Commentaire that = (Commentaire) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Commentaire{" +
                "id=" + id +
                ", date=" + date +
                ", auteur=" + (auteur != null ? auteur.getUsername() : "null") +
                '}';
    }
}
