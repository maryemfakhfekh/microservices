package com.restaurant.menu.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "plats")
public class Plat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Double prix;

    @Column(nullable = false, length = 50)
    private String categorie; // ENTREE, PLAT_PRINCIPAL, DESSERT, BOISSON

    @Column(name = "est_disponible")
    private Boolean estDisponible = true;

    @Column(name = "temps_preparation")
    private Integer tempsPreparation; // en minutes

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // ========== CONSTRUCTEURS ==========

    public Plat() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Plat(String nom, String description, Double prix, String categorie) {
        this();
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.categorie = categorie;
    }

    public Plat(String nom, String description, Double prix, String categorie,
                Boolean estDisponible, Integer tempsPreparation) {
        this(nom, description, prix, categorie);
        this.estDisponible = estDisponible;
        this.tempsPreparation = tempsPreparation;
    }

    // ========== GETTERS ==========

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    public Double getPrix() {
        return prix;
    }

    public String getCategorie() {
        return categorie;
    }

    public Boolean getEstDisponible() {
        return estDisponible;
    }

    public Integer getTempsPreparation() {
        return tempsPreparation;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    // ========== SETTERS ==========

    public void setId(Long id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public void setEstDisponible(Boolean estDisponible) {
        this.estDisponible = estDisponible;
    }

    public void setTempsPreparation(Integer tempsPreparation) {
        this.tempsPreparation = tempsPreparation;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    // ========== MÉTHODES DE CALLBACK JPA ==========

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        if (updatedAt == null) {
            updatedAt = LocalDateTime.now();
        }
        if (estDisponible == null) {
            estDisponible = true;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // ========== MÉTHODES UTILITAIRES ==========

    public boolean estPlusCherQue(Double prixMax) {
        return this.prix > prixMax;
    }

    public boolean appartientACategorie(String categorieRecherche) {
        return this.categorie.equalsIgnoreCase(categorieRecherche);
    }

    public void rendreIndisponible() {
        this.estDisponible = false;
    }

    public void rendreDisponible() {
        this.estDisponible = true;
    }

    // ========== MÉTHODE TOSTRING ==========

    @Override
    public String toString() {
        return "Plat{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prix=" + prix +
                ", categorie='" + categorie + '\'' +
                ", estDisponible=" + estDisponible +
                '}';
    }

    // ========== MÉTHODE EQUALS/HASHCODE ==========

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Plat plat = (Plat) o;
        return id != null && id.equals(plat.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}