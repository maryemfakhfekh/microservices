package com.restaurant.commande.dto;

import java.time.LocalDateTime;
import java.util.List;

public class CommandeDTO {
    private Long id;
    private Long clientId;
    private String statut;
    private Double total;
    private Double totalGeneral;
    private Boolean estPaye;
    private LocalDateTime dateCommande;
    private List<CommandeItemDTO> items;

    // Constructeurs, getters, setters...

    public CommandeDTO() {}

    // Getters et setters pour tous les champs
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }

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

    public List<CommandeItemDTO> getItems() { return items; }
    public void setItems(List<CommandeItemDTO> items) { this.items = items; }
}