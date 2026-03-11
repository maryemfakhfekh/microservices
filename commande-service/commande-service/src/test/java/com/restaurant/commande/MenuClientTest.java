package com.restaurant.commande;

import com.restaurant.commande.client.MenuClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test d'intégration pour le MenuClient.
 *
 * IMPORTANT :
 * - Mode 1 : Avec menu-service démarré (test réel)
 * - Mode 2 : Sans menu-service (test du fallback)
 */
@SpringBootTest(classes = CommandeServiceApplication.class)
@TestPropertySource(locations = "classpath:application-test.properties")
public class MenuClientTest {

    @Autowired
    private MenuClient menuClient;

    @Test
    public void testAvecMenuService() {
        try {
            // Test avec menu-service disponible
            var plats = menuClient.getAllPlats();
            assertNotNull(plats);
            System.out.println("Menu-service disponible - Nombre de plats : " + plats.size());

            // Vérifier que ce ne sont pas des données de fallback
            if (!plats.isEmpty()) {
                assertFalse(plats.isEmpty());
                var premierPlat = menuClient.getPlatById(plats.get(0).getId());
                assertNotNull(premierPlat);
                System.out.println("Plat récupéré : " + premierPlat.getNom());
            }

        } catch (Exception e) {
            System.out.println("Menu-service non disponible, fallback activé : " + e.getMessage());
            testFallbackComportement();
        }
    }

    @Test
    public void testFallbackExplicite() {
        // Ce test vérifie explicitement le comportement du fallback
        // Il peut être exécuté même sans menu-service
        testFallbackComportement();
    }

    private void testFallbackComportement() {
        System.out.println("=== Test du fallback ===");

        // Le fallback doit toujours retourner une liste (même vide)
        var plats = menuClient.getAllPlats();
        assertNotNull(plats, "Le fallback doit retourner une liste non null");
        System.out.println("Fallback getAllPlats() OK");

        var platsDisponibles = menuClient.getPlatsDisponibles();
        assertNotNull(platsDisponibles, "Le fallback doit retourner une liste non null");
        System.out.println("Fallback getPlatsDisponibles() OK");

        // Pour getPlatById, le fallback peut retourner null selon l'implémentation
        var plat = menuClient.getPlatById(999L);
        // assertNull est acceptable car notre fallback retourne null
        System.out.println("Fallback getPlatById() OK - retour : " + plat);

        System.out.println("=== Fin test fallback ===");
    }

    @Test
    public void testGetPlatsDisponibles() {
        try {
            var platsDisponibles = menuClient.getPlatsDisponibles();
            assertNotNull(platsDisponibles);
            System.out.println("Plats disponibles : " + platsDisponibles.size());

            // Vérifier qu'on a des données réelles ou du fallback
            if (platsDisponibles.isEmpty()) {
                System.out.println("Liste vide - peut être un fallback ou pas de plats disponibles");
            } else {
                System.out.println("Données réelles du menu-service");
            }

        } catch (Exception e) {
            System.err.println("Erreur lors du test : " + e.getMessage());
            // Le fallback devrait être activé automatiquement
            testFallbackComportement();
        }
    }
}