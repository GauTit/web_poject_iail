package fr.ema.ceris.projet.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entité représentant les statistiques d'une école
 * Calculées à partir des posts, likes, commentaires et abonnés
 */
@Entity
@Table(name = "statistiques")
public class Statistiques {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ecole_id", nullable = false, unique = true)
    private Ecole ecole;

    @Column(nullable = false)
    private long nombreAbonnes = 0;

    @Column(nullable = false)
    private long nombrePosts = 0;

    @Column(nullable = false)
    private long nombreLikesTotal = 0;

    @Column(nullable = false)
    private long nombreCommentairesTotal = 0;

    @Column(nullable = false)
    private long nombreVuesTotal = 0;

    @Column
    private LocalDateTime derniereMiseAJour;

    // Constructeurs
    public Statistiques() {
        // L'ID sera généré automatiquement par Hibernate
        this.derniereMiseAJour = LocalDateTime.now();
    }

    public Statistiques(Ecole ecole) {
        this();
        this.ecole = ecole;
    }

    // Méthode métier selon le diagramme de classe

    /**
     * Calcule et met à jour les statistiques de l'école
     * Cette méthode sera appelée par le service pour recalculer les stats
     */
    public void calculer() {
        if (ecole == null) {
            return;
        }

        // Nombre de posts
        this.nombrePosts = ecole.getListePosts().size();

        // Nombre de likes total (sur tous les posts)
        this.nombreLikesTotal = ecole.getListePosts().stream()
                .mapToLong(post -> post.getLikes().size())
                .sum();

        // Nombre de commentaires total (sur tous les posts)
        this.nombreCommentairesTotal = ecole.getListePosts().stream()
                .mapToLong(post -> post.getCommentaires().size())
                .sum();

        // Note : le nombre d'abonnés sera calculé via une requête dans le service
        // car c'est une relation ManyToMany inverse

        this.derniereMiseAJour = LocalDateTime.now();
    }

    // Méthodes utilitaires pour incrémenter/décrémenter

    public void incrementerAbonnes() {
        this.nombreAbonnes++;
        this.derniereMiseAJour = LocalDateTime.now();
    }

    public void decrementerAbonnes() {
        if (this.nombreAbonnes > 0) {
            this.nombreAbonnes--;
        }
        this.derniereMiseAJour = LocalDateTime.now();
    }

    public void incrementerPosts() {
        this.nombrePosts++;
        this.derniereMiseAJour = LocalDateTime.now();
    }

    public void decrementerPosts() {
        if (this.nombrePosts > 0) {
            this.nombrePosts--;
        }
        this.derniereMiseAJour = LocalDateTime.now();
    }

    public void incrementerLikes() {
        this.nombreLikesTotal++;
        this.derniereMiseAJour = LocalDateTime.now();
    }

    public void decrementerLikes() {
        if (this.nombreLikesTotal > 0) {
            this.nombreLikesTotal--;
        }
        this.derniereMiseAJour = LocalDateTime.now();
    }

    public void incrementerCommentaires() {
        this.nombreCommentairesTotal++;
        this.derniereMiseAJour = LocalDateTime.now();
    }

    public void decrementerCommentaires() {
        if (this.nombreCommentairesTotal > 0) {
            this.nombreCommentairesTotal--;
        }
        this.derniereMiseAJour = LocalDateTime.now();
    }

    public void incrementerVues() {
        this.nombreVuesTotal++;
        this.derniereMiseAJour = LocalDateTime.now();
    }

    // Getters et Setters

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Ecole getEcole() {
        return ecole;
    }

    public void setEcole(Ecole ecole) {
        this.ecole = ecole;
    }

    public long getNombreAbonnes() {
        return nombreAbonnes;
    }

    public void setNombreAbonnes(long nombreAbonnes) {
        this.nombreAbonnes = nombreAbonnes;
    }

    public long getNombrePosts() {
        return nombrePosts;
    }

    public void setNombrePosts(long nombrePosts) {
        this.nombrePosts = nombrePosts;
    }

    public long getNombreLikesTotal() {
        return nombreLikesTotal;
    }

    public void setNombreLikesTotal(long nombreLikesTotal) {
        this.nombreLikesTotal = nombreLikesTotal;
    }

    public long getNombreCommentairesTotal() {
        return nombreCommentairesTotal;
    }

    public void setNombreCommentairesTotal(long nombreCommentairesTotal) {
        this.nombreCommentairesTotal = nombreCommentairesTotal;
    }

    public long getNombreVuesTotal() {
        return nombreVuesTotal;
    }

    public void setNombreVuesTotal(long nombreVuesTotal) {
        this.nombreVuesTotal = nombreVuesTotal;
    }

    public LocalDateTime getDerniereMiseAJour() {
        return derniereMiseAJour;
    }

    public void setDerniereMiseAJour(LocalDateTime derniereMiseAJour) {
        this.derniereMiseAJour = derniereMiseAJour;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Statistiques)) return false;
        Statistiques that = (Statistiques) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Statistiques{" +
                "id=" + id +
                ", nombreAbonnes=" + nombreAbonnes +
                ", nombrePosts=" + nombrePosts +
                ", nombreLikesTotal=" + nombreLikesTotal +
                ", nombreCommentairesTotal=" + nombreCommentairesTotal +
                ", nombreVuesTotal=" + nombreVuesTotal +
                ", derniereMiseAJour=" + derniereMiseAJour +
                '}';
    }
}
