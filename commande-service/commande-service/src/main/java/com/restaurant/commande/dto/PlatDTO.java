package com.restaurant.commande.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true) // ← AJOUTER CETTE LIGNE
public class PlatDTO {
    private Long id;
    private String nom;
    private String description;
    private Double prix;

    // CORRECTION : Utilisez un seul champ avec le bon nom
    @JsonProperty("estDisponible")
    private Boolean estDisponible;

    private String categorie;

    // Constructeur par défaut
    public PlatDTO() {}

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getPrix() { return prix; }
    public void setPrix(Double prix) { this.prix = prix; }

    // UNIQUEMENT ce getter
    public Boolean getEstDisponible() { return estDisponible; }
    public void setEstDisponible(Boolean estDisponible) { this.estDisponible = estDisponible; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }
}