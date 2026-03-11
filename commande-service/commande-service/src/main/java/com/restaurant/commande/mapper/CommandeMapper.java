package com.restaurant.commande.mapper;

import com.restaurant.commande.dto.CommandeDTO;
import com.restaurant.commande.dto.CommandeItemDTO;
import com.restaurant.commande.model.Commande;
import com.restaurant.commande.model.CommandeItem;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.stream.Collectors;

@Component
public class CommandeMapper {

    public CommandeDTO toDTO(Commande commande) {
        if (commande == null) {
            return null;
        }

        CommandeDTO dto = new CommandeDTO();

        // Seulement les champs qui existent réellement dans votre Commande
        dto.setId(commande.getId());
        dto.setClientId(commande.getClientId());
        dto.setStatut(commande.getStatut());
        dto.setTotal(commande.getTotal());
        dto.setTotalGeneral(commande.getTotalGeneral());
        dto.setEstPaye(commande.getEstPaye());
        dto.setDateCommande(commande.getDateCommande());



        if (commande.getItems() != null) {
            dto.setItems(commande.getItems().stream()
                    .map(this::toItemDTO)
                    .collect(Collectors.toList()));
        } else {
            dto.setItems(Collections.emptyList());
        }

        return dto;
    }

    private CommandeItemDTO toItemDTO(CommandeItem item) {
        CommandeItemDTO dto = new CommandeItemDTO();
        dto.setId(item.getId());
        dto.setPlatId(item.getPlatId());
        dto.setNomPlat(item.getNomPlat());
        dto.setPrixUnitaire(item.getPrixUnitaire());
        dto.setQuantite(item.getQuantite());
        dto.setSousTotal(item.getSousTotal());
        return dto;
    }

    public CommandeItem toItemFromPlat(com.restaurant.commande.dto.PlatDTO plat, Integer quantite) {
        CommandeItem item = new CommandeItem();
        item.setPlatId(plat.getId());
        item.setNomPlat(plat.getNom());
        item.setPrixUnitaire(plat.getPrix());
        item.setQuantite(quantite);
        item.calculerSousTotal();
        return item;
    }
}