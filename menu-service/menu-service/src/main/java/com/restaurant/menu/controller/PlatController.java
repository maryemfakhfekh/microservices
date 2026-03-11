package com.restaurant.menu.controller;

import com.restaurant.menu.exceptions.PlatNotFoundException;
import com.restaurant.menu.model.Plat;
import com.restaurant.menu.repository.PlatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/plats")
public class PlatController {

    @Autowired
    private PlatRepository platRepository;

    // ================= 1. Test endpoint =================
    @GetMapping("/ping")
    public String ping() {
        return "Menu Service API fonctionne - " + LocalDateTime.now();
    }

    // ================= 2. GET - Tous les plats =================
    @GetMapping
    public ResponseEntity<List<Plat>> getAllPlats() {
        List<Plat> plats = platRepository.findAll();
        return ResponseEntity.ok(plats);
    }

    // ================= 3. GET - Plats disponibles =================
    @GetMapping("/disponibles")
    public ResponseEntity<List<Plat>> getPlatsDisponibles() {
        List<Plat> platsDisponibles = platRepository.findByEstDisponible(true);
        return ResponseEntity.ok(platsDisponibles);
    }

    // ================= 4. GET - Plats par catégorie =================
    @GetMapping("/categorie/{categorie}")
    public ResponseEntity<List<Plat>> getPlatsByCategorie(@PathVariable String categorie) {
        List<Plat> plats = platRepository.findByCategorie(categorie);
        return ResponseEntity.ok(plats);
    }

    // ================= 5. GET - Plats disponibles par catégorie =================
    @GetMapping("/categorie/{categorie}/disponibles")
    public ResponseEntity<List<Plat>> getPlatsDisponiblesByCategorie(@PathVariable String categorie) {
        List<Plat> plats = platRepository.findByCategorieAndEstDisponible(categorie, true);
        return ResponseEntity.ok(plats);
    }

    // ================= 6. GET - Récupérer un plat par ID =================
    // CE ENDPOINT DOIT VENIR EN DERNIER DES GET POUR ÉVITER LE 400
    @GetMapping("/{id}")
    public ResponseEntity<Plat> getPlatById(@PathVariable Long id) {
        Plat plat = platRepository.findById(id)
                .orElseThrow(() -> new PlatNotFoundException(id));
        return ResponseEntity.ok(plat);
    }

    // ================= 7. POST - Créer un plat =================
    @PostMapping
    public ResponseEntity<Plat> createPlat(@RequestBody Plat plat) {
        // Validation
        if (plat.getCategorie() == null || plat.getCategorie().trim().isEmpty()) {
            throw new IllegalArgumentException("La catégorie est obligatoire");
        }
        if (plat.getPrix() == null || plat.getPrix() <= 0) {
            throw new IllegalArgumentException("Le prix doit être positif");
        }

        // Valeurs par défaut
        plat.setCreatedAt(LocalDateTime.now());
        plat.setUpdatedAt(LocalDateTime.now());
        if (plat.getEstDisponible() == null) {
            plat.setEstDisponible(true);
        }

        Plat savedPlat = platRepository.save(plat);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPlat);
    }

    // ================= 8. PUT - Mettre à jour un plat =================
    @PutMapping("/{id}")
    public ResponseEntity<Plat> updatePlat(@PathVariable Long id, @RequestBody Plat platDetails) {
        Plat plat = platRepository.findById(id)
                .orElseThrow(() -> new PlatNotFoundException(id));

        if (platDetails.getNom() != null) plat.setNom(platDetails.getNom());
        if (platDetails.getDescription() != null) plat.setDescription(platDetails.getDescription());
        if (platDetails.getPrix() != null) plat.setPrix(platDetails.getPrix());
        if (platDetails.getCategorie() != null) plat.setCategorie(platDetails.getCategorie());
        if (platDetails.getEstDisponible() != null) plat.setEstDisponible(platDetails.getEstDisponible());
        if (platDetails.getTempsPreparation() != null) plat.setTempsPreparation(platDetails.getTempsPreparation());
        if (platDetails.getImageUrl() != null) plat.setImageUrl(platDetails.getImageUrl());

        plat.setUpdatedAt(LocalDateTime.now());

        Plat updatedPlat = platRepository.save(plat);
        return ResponseEntity.ok(updatedPlat);
    }

    // ================= 9. PATCH - Changer disponibilité =================
    @PatchMapping("/{id}/disponibilite")
    public ResponseEntity<Plat> changerDisponibilite(@PathVariable Long id, @RequestParam Boolean disponible) {
        Plat plat = platRepository.findById(id)
                .orElseThrow(() -> new PlatNotFoundException(id));

        plat.setEstDisponible(disponible);
        plat.setUpdatedAt(LocalDateTime.now());

        Plat updatedPlat = platRepository.save(plat);
        return ResponseEntity.ok(updatedPlat);
    }

    // ================= 10. DELETE - Supprimer un plat =================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlat(@PathVariable Long id) {
        if (!platRepository.existsById(id)) {
            throw new PlatNotFoundException(id);
        }
        platRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
