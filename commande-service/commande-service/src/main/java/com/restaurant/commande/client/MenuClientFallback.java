package com.restaurant.commande.client;

import com.restaurant.commande.dto.PlatDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class MenuClientFallback implements MenuClient {

    private static final Logger log = LoggerFactory.getLogger(MenuClientFallback.class);

    @Override
    public List<PlatDTO> getAllPlats() {
        log.warn("Fallback activé pour getAllPlats() - menu-service indisponible");
        return Collections.emptyList();
    }

    @Override
    public PlatDTO getPlatById(Long id) {
        log.warn("Fallback activé pour getPlatById({}) - menu-service indisponible ou plat introuvable", id);

        // Retourner un plat par défaut au lieu de null
        PlatDTO platDefault = new PlatDTO();
        platDefault.setId(id);
        platDefault.setNom("Plat Indisponible");
        platDefault.setDescription("Le plat demandé n'est pas disponible");
        platDefault.setPrix(0.0);
        platDefault.setEstDisponible(false);
        platDefault.setCategorie("INDISPONIBLE");

        return platDefault;
    }

    @Override
    public List<PlatDTO> getPlatsDisponibles() {
        log.warn("Fallback activé pour getPlatsDisponibles() - menu-service indisponible");
        return Collections.emptyList();
    }
}