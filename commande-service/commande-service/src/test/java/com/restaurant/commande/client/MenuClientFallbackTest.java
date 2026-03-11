package com.restaurant.commande.client;

import com.restaurant.commande.dto.PlatDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test pour le fallback du MenuClient.
 * Ces tests vérifient que le fallback fonctionne même sans menu-service.
 */
@SpringBootTest
@TestPropertySource(properties = {
        "feign.circuitbreaker.enabled=true",
        "menu-service.ribbon.listOfServers="  // Force le fallback en ne spécifiant pas de serveur
})
public class MenuClientFallbackTest {

    @Autowired
    private MenuClient menuClient;

    @Test
    public void testFallbackGetAllPlats() {
        // Quand le menu-service est indisponible, le fallback doit retourner une liste vide
        List<PlatDTO> plats = menuClient.getAllPlats();
        assertNotNull(plats);
        assertTrue(plats.isEmpty());
        System.out.println("Fallback getAllPlats() : liste vide retournée (comportement attendu)");
    }

    @Test
    public void testFallbackGetPlatById() {
        // Quand le menu-service est indisponible, le fallback doit retourner null
        PlatDTO plat = menuClient.getPlatById(1L);
        assertNull(plat);
        System.out.println("Fallback getPlatById() : null retourné (comportement attendu)");
    }

    @Test
    public void testFallbackGetPlatsDisponibles() {
        // Quand le menu-service est indisponible, le fallback doit retourner une liste vide
        List<PlatDTO> plats = menuClient.getPlatsDisponibles();
        assertNotNull(plats);
        assertTrue(plats.isEmpty());
        System.out.println("Fallback getPlatsDisponibles() : liste vide retournée (comportement attendu)");
    }
}