package com.restaurant.menu.repository;

import com.restaurant.menu.model.Plat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PlatRepository extends JpaRepository<Plat, Long> {
    // AJOUTEZ CES 3 MÉTHODES ABSOLUMENT :
    List<Plat> findByEstDisponible(Boolean estDisponible);
    List<Plat> findByCategorie(String categorie);
    List<Plat> findByCategorieAndEstDisponible(String categorie, Boolean estDisponible);
}