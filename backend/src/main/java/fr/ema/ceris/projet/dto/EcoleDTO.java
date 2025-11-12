package fr.ema.ceris.projet.dto;

import java.util.List;
import java.util.UUID;

/**
 * DTO pour l'entité Ecole (réponses publiques)
 */
public class EcoleDTO {

    private UUID id;
    private String username;
    private String email;
    private String nom;
    private String adresse;
    private int range;
    private List<String> contact;
    private long nombreAbonnes;
    private long nombrePosts;

    public EcoleDTO() {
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

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public int getRange() {
        return range;
    }

    public void setRange(int range) {
        this.range = range;
    }

    public List<String> getContact() {
        return contact;
    }

    public void setContact(List<String> contact) {
        this.contact = contact;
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
}
