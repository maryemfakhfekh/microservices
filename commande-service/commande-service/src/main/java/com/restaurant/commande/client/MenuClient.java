package com.restaurant.commande.client;

import com.restaurant.commande.dto.PlatDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "MENU-SERVICE", fallback = MenuClientFallback.class)
public interface MenuClient {

    @GetMapping("/api/plats")
    List<PlatDTO> getAllPlats();

    @GetMapping("/api/plats/{id}")
    PlatDTO getPlatById(@PathVariable("id") Long id);

    @GetMapping("/api/plats/disponibles")
    List<PlatDTO> getPlatsDisponibles();
}