package com.restaurant.commande.controller;

import com.restaurant.commande.dto.CommandeDTO;
import com.restaurant.commande.dto.CreateCommandeRequest;
import com.restaurant.commande.dto.UpdateStatutRequest;
import com.restaurant.commande.mapper.CommandeMapper;
import com.restaurant.commande.model.Commande;
import com.restaurant.commande.service.CommandeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/commandes")
public class CommandeController {

    private final CommandeService commandeService;
    private final CommandeMapper commandeMapper;

    public CommandeController(CommandeService commandeService, CommandeMapper commandeMapper) {
        this.commandeService = commandeService;
        this.commandeMapper = commandeMapper;
    }

    // Ping pour tester l'API
    @GetMapping("/ping")
    public String ping() {
        return "API Commande Service OK";
    }

    // Créer une commande
    @PostMapping
    public ResponseEntity<CommandeDTO> creerCommande(
            @Valid @RequestBody CreateCommandeRequest request
    ) {
        Commande commande = commandeService.creerCommande(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(commandeMapper.toDTO(commande));
    }

    // Récupérer une commande par ID
    @GetMapping("/{id}")
    public ResponseEntity<CommandeDTO> getCommande(@PathVariable Long id) {
        Commande commande = commandeService.getCommandeById(id);
        return ResponseEntity.ok(commandeMapper.toDTO(commande));
    }

    // Récupérer toutes les commandes
    @GetMapping
    public ResponseEntity<List<CommandeDTO>> getAllCommandes() {
        List<CommandeDTO> dtos = commandeService.getAllCommandes()
                .stream()
                .map(commandeMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    // Récupérer les commandes d'un client
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<CommandeDTO>> getCommandesByClient(@PathVariable Long clientId) {
        List<CommandeDTO> dtos = commandeService.getCommandesByClient(clientId)
                .stream()
                .map(commandeMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    // Récupérer les commandes par statut
    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<CommandeDTO>> getCommandesByStatut(@PathVariable String statut) {
        List<CommandeDTO> dtos = commandeService.getCommandesByStatut(statut)
                .stream()
                .map(commandeMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    // Mettre à jour le statut d'une commande (PATCH)
    @PatchMapping("/{id}/statut")
    public ResponseEntity<CommandeDTO> updateStatut(
            @PathVariable Long id,
            @RequestBody UpdateStatutRequest request
    ) {
        Commande commande = commandeService.updateStatut(id, request.getStatut());
        return ResponseEntity.ok(commandeMapper.toDTO(commande));
    }

    // Marquer une commande comme payée (PATCH)
    @PatchMapping("/{id}/paiement")
    public ResponseEntity<CommandeDTO> marquerCommePayee(@PathVariable Long id) {
        Commande commande = commandeService.marquerCommePayee(id);
        return ResponseEntity.ok(commandeMapper.toDTO(commande));
    }

    // Annuler une commande (DELETE)
    @DeleteMapping("/{id}/annuler")
    public ResponseEntity<Void> annulerCommande(@PathVariable Long id) {
        commandeService.annulerCommande(id);
        return ResponseEntity.noContent().build();
    }

    // Remplacer complètement une commande (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<CommandeDTO> remplacerCommande(
            @PathVariable Long id,
            @Valid @RequestBody CreateCommandeRequest request
    ) {
        Commande commande = commandeService.remplacerCommande(id, request);
        return ResponseEntity.ok(commandeMapper.toDTO(commande));
    }
}
