package com.restaurant.commande.controller;

import com.restaurant.commande.client.MenuClient;
import com.restaurant.commande.dto.PlatDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/test")
public class TestFeignController {

    private static final Logger log = LoggerFactory.getLogger(TestFeignController.class);

    private final MenuClient menuClient;

    // Constructeur manuel (remplace @RequiredArgsConstructor)
    public TestFeignController(MenuClient menuClient) {
        this.menuClient = menuClient;
    }

    /**
     * Test 1: Récupérer tous les plats via Feign
     */
    @GetMapping("/plats")
    public ResponseEntity<List<PlatDTO>> testGetAllPlats() {
        try {
            log.info("Test Feign: Récupération de tous les plats...");
            List<PlatDTO> plats = menuClient.getAllPlats();
            log.info("Succès! {} plats récupérés via Feign", plats.size());
            return ResponseEntity.ok(plats);
        } catch (Exception e) {
            log.error("ERREUR Feign: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Test 2: Récupérer un plat spécifique par ID
     */
    @GetMapping("/plats/{id}")
    public ResponseEntity<PlatDTO> testGetPlatById(@PathVariable Long id) {
        try {
            log.info("Test Feign: Récupération du plat ID={}...", id);
            PlatDTO plat = menuClient.getPlatById(id);
            log.info("Succès! Plat trouvé: {}", plat.getNom());
            return ResponseEntity.ok(plat);
        } catch (Exception e) {
            log.error("ERREUR Feign pour plat ID={}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Test 3: Récupérer les plats disponibles
     */
    @GetMapping("/plats/disponibles")
    public ResponseEntity<List<PlatDTO>> testGetPlatsDisponibles() {
        try {
            log.info("Test Feign: Récupération des plats disponibles...");
            List<PlatDTO> plats = menuClient.getPlatsDisponibles();
            log.info("Succès! {} plats disponibles récupérés", plats.size());
            return ResponseEntity.ok(plats);
        } catch (Exception e) {
            log.error("ERREUR Feign: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Test 4: Test simple de connexion
     */
    @GetMapping("/ping")
    public ResponseEntity<String> testPing() {
        try {
            log.info("Test Feign: Ping vers menu-service...");
            return ResponseEntity.ok("Commande-service est opérationnel. Feign Client configuré.");
        } catch (Exception e) {
            return ResponseEntity.ok("Commande-service fonctionne mais Feign a une erreur: " + e.getMessage());
        }
    }
}