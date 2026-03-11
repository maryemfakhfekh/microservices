package com.restaurant.commande.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "commande_items")
public class CommandeItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long platId;
    private String nomPlat;
    private Double prixUnitaire;
    private Integer quantite;
    private Double sousTotal;

    // AJOUTEZ CETTE RELATION - IMPORTANT !
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "commande_id", nullable = false)
    @JsonBackReference // Évite la sérialisation circulaire JSON
    private Commande commande;

    // Constructeur par défaut
    public CommandeItem() {
    }

    // Constructeur avec paramètres
    public CommandeItem(Long platId, String nomPlat, Double prixUnitaire,
                        Integer quantite, Commande commande) {
        this.platId = platId;
        this.nomPlat = nomPlat;
        this.prixUnitaire = prixUnitaire;
        this.quantite = quantite;
        this.commande = commande;
        this.calculerSousTotal();
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPlatId() { return platId; }
    public void setPlatId(Long platId) { this.platId = platId; }

    public String getNomPlat() { return nomPlat; }
    public void setNomPlat(String nomPlat) { this.nomPlat = nomPlat; }

    public Double getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(Double prixUnitaire) { this.prixUnitaire = prixUnitaire; }

    public Integer getQuantite() { return quantite; }
    public void setQuantite(Integer quantite) { this.quantite = quantite; }

    public Double getSousTotal() { return sousTotal; }
    public void setSousTotal(Double sousTotal) { this.sousTotal = sousTotal; }

    // AJOUTEZ CES GETTERS/SETTERS POUR LA RELATION
    public Commande getCommande() { return commande; }
    public void setCommande(Commande commande) { this.commande = commande; }

    // Méthode pour calculer le sous-total
    public void calculerSousTotal() {
        if (this.prixUnitaire != null && this.quantite != null) {
            this.sousTotal = this.prixUnitaire * this.quantite;
        }
    }
}