package com.example.demo.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.example.demo.entities.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
    List<Produit> findByCategorieIdCat(Long idCat);
}
