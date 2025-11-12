package fr.ema.ceris.projet.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entité représentant un "like" sur un post ou un commentaire
 */
@Entity
@Table(name = "likes", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"auteur_id", "post_id"}),
    @UniqueConstraint(columnNames = {"auteur_id", "commentaire_id"})
})
public class Like {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auteur_id", nullable = false)
    private Utilisateur auteur;

    @CreationTimestamp
    @Column(name = "date_like", nullable = false, updatable = false)
    private LocalDateTime date;

    // Le "name" mentionné dans le diagramme est le username de l'auteur
    // On l'obtient via auteur.getUsername()

    // Un like est soit sur un post, soit sur un commentaire
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id")
    private Post post;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "commentaire_id")
    private Commentaire commentaire;

    // Constructeurs
    public Like() {
        // L'ID sera généré automatiquement par Hibernate
    }

    public Like(Utilisateur auteur) {
        this();
        this.auteur = auteur;
    }

    public Like(Utilisateur auteur, Post post) {
        this(auteur);
        this.post = post;
    }

    public Like(Utilisateur auteur, Commentaire commentaire) {
        this(auteur);
        this.commentaire = commentaire;
    }

    // Méthode pour obtenir le "name" (username de l'auteur)
    public String getName() {
        return auteur != null ? auteur.getUsername() : null;
    }

    // Getters et Setters

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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

    public Commentaire getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(Commentaire commentaire) {
        this.commentaire = commentaire;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Like)) return false;
        Like like = (Like) o;
        return id != null && id.equals(like.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Like{" +
                "id=" + id +
                ", auteur=" + (auteur != null ? auteur.getUsername() : "null") +
                ", date=" + date +
                '}';
    }
}
