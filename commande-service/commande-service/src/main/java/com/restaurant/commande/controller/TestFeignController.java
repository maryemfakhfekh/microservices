package com.restaurant.commande.controller;

import com.restaurant.commande.client.MenuClient;
import com.restaurant.commande.dto.PlatDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/test-feign")
public class TestFeignController {

    private static final Logger log = LoggerFactory.getLogger(TestFeignController.class);

    @Autowired
    private MenuClient menuClient;

    /**
     * Récupère un plat par son ID via Feign
     */
    @GetMapping("/plat/{id}")
    public ResponseEntity<PlatDTO> testFeignById(@PathVariable Long id) {
        try {
            log.info("🧪 TEST FEIGN: Appel GET /api/plats/{}", id);
            PlatDTO plat = menuClient.getPlatById(id);

            if (plat == null) {
                log.warn("❌ FEIGN ERROR: Plat null reçu pour ID {}", id);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            return ResponseEntity.ok(plat);

        } catch (Exception e) {
            log.error("❌ FEIGN EXCEPTION: {} - {}", e.getClass().getSimpleName(), e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Récupère tous les plats via Feign
     */
    @GetMapping("/plats")
    public ResponseEntity<List<PlatDTO>> testFeignAll() {
        try {
            log.info("🧪 TEST FEIGN: Appel GET /api/plats");
            List<PlatDTO> plats = menuClient.getAllPlats();

            if (plats == null || plats.isEmpty()) {
                log.warn("❌ FEIGN ERROR: Aucun plat reçu");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            return ResponseEntity.ok(plats);

        } catch (Exception e) {
            log.error("❌ FEIGN EXCEPTION: {} - {}", e.getClass().getSimpleName(), e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
