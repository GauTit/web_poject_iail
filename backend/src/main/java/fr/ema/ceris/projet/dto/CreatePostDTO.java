package fr.ema.ceris.projet.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO pour la création d'un post
 */
public class CreatePostDTO {

    @NotBlank(message = "Le titre est obligatoire")
    @Size(max = 200, message = "Le titre ne peut pas dépasser 200 caractères")
    private String titre;

    @NotBlank(message = "Le contenu est obligatoire")
    @Size(max = 10000, message = "Le contenu ne peut pas dépasser 10000 caractères")
    private String contenu;

    private String fichierUrl;

    public CreatePostDTO() {
    }

    public CreatePostDTO(String titre, String contenu) {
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

    public String getFichierUrl() {
        return fichierUrl;
    }

    public void setFichierUrl(String fichierUrl) {
        this.fichierUrl = fichierUrl;
    }
}
