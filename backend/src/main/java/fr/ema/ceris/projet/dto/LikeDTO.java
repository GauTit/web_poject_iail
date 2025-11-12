package fr.ema.ceris.projet.dto;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO pour l'entité Like (réponses)
 */
public class LikeDTO {

    private UUID id;
    private UUID auteurId;
    private String auteurUsername;
    private LocalDateTime date;

    public LikeDTO() {
    }

    // Getters et Setters

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
