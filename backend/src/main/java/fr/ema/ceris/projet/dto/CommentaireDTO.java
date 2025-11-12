package fr.ema.ceris.projet.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * DTO pour l'entité Commentaire (réponses)
 */
public class CommentaireDTO {

    private UUID id;
    private String contenu;
    private LocalDateTime date;
    private UUID auteurId;
    private String auteurUsername;
    private UUID postId;
    private UUID parentCommentaireId;
    private List<CommentaireDTO> reponses = new ArrayList<>();
    private int nombreLikes;
    private boolean likedByCurrentUser;

    public CommentaireDTO() {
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

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public UUID getAuteurId() {
        return auteurId;
    }

    public void setAuteurId(UUID auteurId) {
        this.auteurId = auteurId;
    }

    public String getAuteurUsername() {
        return auteurUsername;
    }

    public void setAuteurUsername(String auteurUsername) {
        this.auteurUsername = auteurUsername;
    }

    public UUID getPostId() {
        return postId;
    }

    public void setPostId(UUID postId) {
        this.postId = postId;
    }

    public UUID getParentCommentaireId() {
        return parentCommentaireId;
    }

    public void setParentCommentaireId(UUID parentCommentaireId) {
        this.parentCommentaireId = parentCommentaireId;
    }

    public List<CommentaireDTO> getReponses() {
        return reponses;
    }

    public void setReponses(List<CommentaireDTO> reponses) {
        this.reponses = reponses;
    }

    public int getNombreLikes() {
        return nombreLikes;
    }

    public void setNombreLikes(int nombreLikes) {
        this.nombreLikes = nombreLikes;
    }

    public boolean isLikedByCurrentUser() {
        return likedByCurrentUser;
    }

    public void setLikedByCurrentUser(boolean likedByCurrentUser) {
        this.likedByCurrentUser = likedByCurrentUser;
    }
}
