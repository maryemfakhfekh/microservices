package com.restaurant.commande.service;

import com.restaurant.commande.client.MenuClient;
import com.restaurant.commande.dto.CreateCommandeRequest;
import com.restaurant.commande.dto.PlatDTO;
import com.restaurant.commande.model.Commande;
import com.restaurant.commande.model.CommandeItem;
import com.restaurant.commande.repository.CommandeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class CommandeServiceImpl implements CommandeService {

    private static final Logger log = LoggerFactory.getLogger(CommandeServiceImpl.class);

    @Autowired
    private CommandeRepository commandeRepository;

    @Autowired
    private MenuClient menuClient;

    @Override
    public Commande creerCommande(CreateCommandeRequest request) {
        if (request.getPlatIds() == null || request.getPlatIds().isEmpty()) {
            throw new RuntimeException("La liste des plats ne peut pas être vide");
        }

        double montantTotal = 0.0;
        List<CommandeItem> items = new ArrayList<>();

        for (Long platId : request.getPlatIds()) {
            PlatDTO plat = menuClient.getPlatById(platId);

            // Ignorer les plats non disponibles
            if (plat == null || plat.getEstDisponible() == null || !plat.getEstDisponible()) {
                log.warn("Plat non disponible ou introuvable : {}", platId);
                continue;
            }

            CommandeItem item = new CommandeItem();
            item.setPlatId(plat.getId());
            item.setNomPlat(plat.getNom());
            item.setPrixUnitaire(plat.getPrix());
            item.setQuantite(1);
            item.calculerSousTotal();

            items.add(item);
            montantTotal += plat.getPrix();
        }

        if (items.isEmpty()) {
            throw new RuntimeException("Aucun plat disponible dans la commande");
        }

        Commande commande = new Commande();
        commande.setClientId(request.getClientId());
        commande.setClientNom(request.getClientNom() != null ? request.getClientNom() : "Client #" + request.getClientId());
        commande.setNumeroTable(request.getNumeroTable());
        commande.setStatut(request.getStatut() != null ? request.getStatut() : "EN_ATTENTE");
        commande.setTotal(montantTotal);
        commande.setTotalGeneral(montantTotal);
        commande.setEstPaye(false);
        commande.setDateCommande(LocalDateTime.now());

        for (CommandeItem item : items) {
            commande.addItem(item);
        }

        return commandeRepository.save(commande);
    }

    @Override
    public Commande getCommandeById(Long id) {
        return commandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée avec l'ID: " + id));
    }

    @Override
    public List<Commande> getAllCommandes() {
        return commandeRepository.findAll();
    }

    @Override
    public List<Commande> getCommandesByClient(Long clientId) {
        return commandeRepository.findByClientId(clientId);
    }

    @Override
    public List<Commande> getCommandesByStatut(String statut) {
        return commandeRepository.findByStatut(statut);
    }

    @Override
    public Commande updateStatut(Long id, String nouveauStatut) {
        if (nouveauStatut == null || nouveauStatut.trim().isEmpty()) {
            throw new IllegalArgumentException("Le statut ne peut pas être null ou vide");
        }

        List<String> statutsValides = List.of("EN_ATTENTE", "EN_PREPARATION", "PRETE", "LIVREE", "ANNULEE");

        if (!statutsValides.contains(nouveauStatut)) {
            throw new IllegalArgumentException("Statut invalide: " + nouveauStatut);
        }

        Commande commande = getCommandeById(id);

        if ("ANNULEE".equals(commande.getStatut())) {
            throw new RuntimeException("Impossible de modifier une commande annulée");
        }

        commande.setStatut(nouveauStatut);
        return commandeRepository.save(commande);
    }

    @Override
    public Commande marquerCommePayee(Long id) {
        Commande commande = getCommandeById(id);

        if ("ANNULEE".equals(commande.getStatut())) {
            throw new RuntimeException("Impossible de payer une commande annulée");
        }

        commande.setEstPaye(true);
        return commandeRepository.save(commande);
    }

    @Override
    public void annulerCommande(Long id) {
        Commande commande = getCommandeById(id);

        if ("LIVREE".equals(commande.getStatut())) {
            throw new RuntimeException("Impossible d'annuler une commande déjà livrée");
        }

        commande.setStatut("ANNULEE");
        commandeRepository.save(commande);
    }

    @Override
    public Commande remplacerCommande(Long id, CreateCommandeRequest request) {
        Commande existingCommande = getCommandeById(id);

        if ("ANNULEE".equals(existingCommande.getStatut())) {
            throw new RuntimeException("Impossible de remplacer une commande annulée");
        }

        existingCommande.setClientId(request.getClientId());
        existingCommande.setClientNom(request.getClientNom() != null ? request.getClientNom() : "Client #" + request.getClientId());
        existingCommande.setNumeroTable(request.getNumeroTable());
        existingCommande.setStatut(request.getStatut() != null ? request.getStatut() : existingCommande.getStatut());

        if (request.getPlatIds() != null && !request.getPlatIds().isEmpty()) {
            existingCommande.getItems().clear();
            double montantTotal = 0.0;

            for (Long platId : request.getPlatIds()) {
                PlatDTO plat = menuClient.getPlatById(platId);
                if (plat == null || plat.getEstDisponible() == null || !plat.getEstDisponible()) {
                    log.warn("Plat non disponible ou introuvable : {}", platId);
                    continue;
                }

                CommandeItem item = new CommandeItem();
                item.setPlatId(plat.getId());
                item.setNomPlat(plat.getNom());
                item.setPrixUnitaire(plat.getPrix());
                item.setQuantite(1);
                item.calculerSousTotal();

                existingCommande.addItem(item);
                montantTotal += plat.getPrix();
            }

            if (existingCommande.getItems().isEmpty()) {
                throw new RuntimeException("Aucun plat disponible pour remplacer la commande");
            }

            existingCommande.setTotal(montantTotal);
            existingCommande.setTotalGeneral(montantTotal);
        }

        return commandeRepository.save(existingCommande);
    }
}
