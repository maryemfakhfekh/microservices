package com.restaurant.commande.repository;

import com.restaurant.commande.model.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommandeRepository extends JpaRepository<Commande, Long> {

    // Trouver toutes les commandes d'un client
    List<Commande> findByClientId(Long clientId);

    // Trouver les commandes par statut
    List<Commande> findByStatut(String statut);

    // Trouver les commandes d'un client avec un statut spécifique
    List<Commande> findByClientIdAndStatut(Long clientId, String statut);

    // Trouver les commandes non payées
    List<Commande> findByEstPayeFalse();
}