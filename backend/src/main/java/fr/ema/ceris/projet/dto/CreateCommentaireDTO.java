package fr.ema.ceris.projet.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

/**
 * DTO pour la création d'un commentaire
 */
public class CreateCommentaireDTO {

    @NotBlank(message = "Le contenu est obligatoire")
    @Size(max = 2000, message = "Le contenu ne peut pas dépasser 2000 caractères")
    private String contenu;

    @NotNull(message = "L'ID du post est obligatoire")
    private UUID postId;

    // Optionnel : pour les réponses aux commentaires
    private UUID parentCommentaireId;

    public CreateCommentaireDTO() {
    }

    public CreateCommentaireDTO(String contenu, UUID postId) {
        this.contenu = contenu;
        this.postId = postId;
    }

    // Getters et Setters

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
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
}
