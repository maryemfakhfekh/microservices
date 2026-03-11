package com.restaurant.commande.client;

import com.restaurant.commande.dto.PlatDTO;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@Profile("mock") // ← AJOUTEZ CECI et SUPPRIMEZ @Primary
public class MockMenuService implements MenuClient {

    @Override
    public List<PlatDTO> getAllPlats() {
        PlatDTO plat1 = new PlatDTO();
        plat1.setId(1L);
        plat1.setNom("Pizza Margherita");
        plat1.setDescription("Pizza classique");
        plat1.setPrix(12.50);
        plat1.setEstDisponible(true);
        plat1.setCategorie("PLAT_PRINCIPAL");

        PlatDTO plat2 = new PlatDTO();
        plat2.setId(2L);
        plat2.setNom("Salade César");
        plat2.setDescription("Salade fraîche");
        plat2.setPrix(9.80);
        plat2.setEstDisponible(true);
        plat2.setCategorie("ENTREE");

        PlatDTO plat3 = new PlatDTO();
        plat3.setId(3L);
        plat3.setNom("Tiramisu");
        plat3.setDescription("Dessert italien");
        plat3.setPrix(6.50);
        plat3.setEstDisponible(true);
        plat3.setCategorie("DESSERT");

        return Arrays.asList(plat1, plat2, plat3);
    }

    @Override
    public PlatDTO getPlatById(Long id) {
        if (id == 1L) {
            PlatDTO plat = new PlatDTO();
            plat.setId(1L);
            plat.setNom("Pizza Margherita");
            plat.setDescription("Pizza classique");
            plat.setPrix(12.50);
            plat.setEstDisponible(true);
            plat.setCategorie("PLAT_PRINCIPAL");
            return plat;
        } else if (id == 2L) {
            PlatDTO plat = new PlatDTO();
            plat.setId(2L);
            plat.setNom("Salade César");
            plat.setDescription("Salade fraîche");
            plat.setPrix(9.80);
            plat.setEstDisponible(true);
            plat.setCategorie("ENTREE");
            return plat;
        } else if (id == 3L) {
            PlatDTO plat = new PlatDTO();
            plat.setId(3L);
            plat.setNom("Tiramisu");
            plat.setDescription("Dessert italien");
            plat.setPrix(6.50);
            plat.setEstDisponible(true);
            plat.setCategorie("DESSERT");
            return plat;
        }

        PlatDTO plat = new PlatDTO();
        plat.setId(id);
        plat.setNom("Plat Test " + id);
        plat.setDescription("Description test");
        plat.setPrix(10.0);
        plat.setEstDisponible(true);
        plat.setCategorie("TEST");
        return plat;
    }

    @Override
    public List<PlatDTO> getPlatsDisponibles() {
        return getAllPlats();
    }
}