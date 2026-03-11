package com.restaurant.commande.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "commandes")
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clientId;

    @Column(name = "client_nom")
    private String clientNom;  // Champ ajouté

    private String statut;
    private Double total;
    private Double totalGeneral;
    private Boolean estPaye;
    private LocalDateTime dateCommande;

    // ← Champ manquant : numéro de table
    private Integer numeroTable;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<CommandeItem> items = new ArrayList<>();

    public Commande() {
        this.estPaye = false;
        this.statut = "EN_ATTENTE";
        this.dateCommande = LocalDateTime.now();
        this.clientNom = "Client";
    }

    // Getters et Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }

    public String getClientNom() { return clientNom; }
    public void setClientNom(String clientNom) { this.clientNom = clientNom; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public Double getTotalGeneral() { return totalGeneral; }
    public void setTotalGeneral(Double totalGeneral) { this.totalGeneral = totalGeneral; }

    public Boolean getEstPaye() { return estPaye; }
    public void setEstPaye(Boolean estPaye) { this.estPaye = estPaye; }

    public LocalDateTime getDateCommande() { return dateCommande; }
    public void setDateCommande(LocalDateTime dateCommande) { this.dateCommande = dateCommande; }

    public List<CommandeItem> getItems() { return items; }
    public void setItems(List<CommandeItem> items) {
        this.items = items;
        if (items != null) {
            for (CommandeItem item : items) {
                item.setCommande(this);
            }
        }
    }

    public void addItem(CommandeItem item) {
        if (items == null) {
            items = new ArrayList<>();
        }
        items.add(item);
        item.setCommande(this);
    }

    // ← GETTER / SETTER pour numeroTable
    public Integer getNumeroTable() {
        return numeroTable;
    }

    public void setNumeroTable(Integer numeroTable) {
        this.numeroTable = numeroTable;
    }
}
