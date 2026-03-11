package com.restaurant.commande.service;

import com.restaurant.commande.dto.CreateCommandeRequest;
import com.restaurant.commande.model.Commande;

import java.util.List;

public interface CommandeService {

    Commande creerCommande(CreateCommandeRequest request);

    Commande getCommandeById(Long id);

    List<Commande> getCommandesByClient(Long clientId);

    List<Commande> getAllCommandes();

    List<Commande> getCommandesByStatut(String statut);

    Commande updateStatut(Long id, String nouveauStatut);

    Commande marquerCommePayee(Long id);

    void annulerCommande(Long id);

    // ← Ajouter cette ligne pour PUT
    Commande remplacerCommande(Long id, CreateCommandeRequest request);
}
