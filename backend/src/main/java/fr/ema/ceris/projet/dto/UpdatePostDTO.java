package fr.ema.ceris.projet.dto;

import jakarta.validation.constraints.Size;

/**
 * DTO pour la mise à jour d'un post
 */
public class UpdatePostDTO {

    @Size(max = 200, message = "Le titre ne peut pas dépasser 200 caractères")
    private String titre;

    @Size(max = 10000, message = "Le contenu ne peut pas dépasser 10000 caractères")
    private String contenu;

    public UpdatePostDTO() {
    }

    public UpdatePostDTO(String titre, String contenu) {
        this.titre = titre;
        this.contenu = contenu;
    }

    // Getters et Setters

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
}
