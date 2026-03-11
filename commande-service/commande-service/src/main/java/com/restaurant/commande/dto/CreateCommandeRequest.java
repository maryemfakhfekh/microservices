package com.restaurant.commande.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

/**
 * DTO pour créer une commande.
 * Contient les informations du client, le numéro de table, les plats et le statut.
 */
public class CreateCommandeRequest {

    @NotNull(message = "L'ID du client est obligatoire")
    private Long clientId;

    private String clientNom;  // Optionnel

    private Integer numeroTable; // Optionnel

    @NotEmpty(message = "La commande doit contenir au moins un plat")
    private List<Long> platIds = new ArrayList<>();
    private String statut = "EN_ATTENTE"; // Valeur par défaut

    public CreateCommandeRequest() {}

    // --------------------- GETTERS / SETTERS ---------------------

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public String getClientNom() {
        return clientNom;
    }

    public void setClientNom(String clientNom) {
        this.clientNom = clientNom;
    }

    public Integer getNumeroTable() {
        return numeroTable;
    }

    public void setNumeroTable(Integer numeroTable) {
        this.numeroTable = numeroTable;
    }

    public List<Long> getPlatIds() {
        return platIds;
    }

    public void setPlatIds(List<Long> platIds) {
        if (platIds != null) {
            this.platIds = platIds;
        }
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        if (statut != null && !statut.isBlank()) {
            this.statut = statut;
        }
    }


    public boolean hasPlats() {
        return platIds != null && !platIds.isEmpty();
    }

}
