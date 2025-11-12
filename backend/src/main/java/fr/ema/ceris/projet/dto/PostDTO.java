package fr.ema.ceris.projet.dto;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO pour l'entité Post (réponses)
 */
public class PostDTO {

    private UUID id;
    private String titre;
    private String contenu;
    private LocalDateTime date;
    private UUID proprietaireId;
    private String proprietaireNom;
    private String proprietaireUsername;
    private String fichierUrl;
    private int nombreCommentaires;
    private int nombreLikes;
    private boolean likedByCurrentUser;

    public PostDTO() {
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

    public UUID getProprietaireId() {
        return proprietaireId;
    }

    public void setProprietaireId(UUID proprietaireId) {
        this.proprietaireId = proprietaireId;
    }

    public String getProprietaireNom() {
        return proprietaireNom;
    }

    public void setProprietaireNom(String proprietaireNom) {
        this.proprietaireNom = proprietaireNom;
    }

    public String getProprietaireUsername() {
        return proprietaireUsername;
    }

    public void setProprietaireUsername(String proprietaireUsername) {
        this.proprietaireUsername = proprietaireUsername;
    }

    public String getFichierUrl() {
        return fichierUrl;
    }

    public void setFichierUrl(String fichierUrl) {
        this.fichierUrl = fichierUrl;
    }

    public int getNombreCommentaires() {
        return nombreCommentaires;
    }

    public void setNombreCommentaires(int nombreCommentaires) {
        this.nombreCommentaires = nombreCommentaires;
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
