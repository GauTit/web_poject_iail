package fr.ema.ceris.projet.dto;

import java.util.UUID;

/**
 * DTO pour l'entité Eleve (réponses publiques)
 */
public class EleveDTO {

    private UUID id;
    private String username;
    private String email;
    private int nombreAbonnements;

    public EleveDTO() {
    }

    // Getters et Setters

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getNombreAbonnements() {
        return nombreAbonnements;
    }

    public void setNombreAbonnements(int nombreAbonnements) {
        this.nombreAbonnements = nombreAbonnements;
    }
}
