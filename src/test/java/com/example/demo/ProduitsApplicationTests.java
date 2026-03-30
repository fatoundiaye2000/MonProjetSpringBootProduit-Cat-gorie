 package com.example.demo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.dto.ProduitDTO;
import com.example.demo.entities.Categorie;
import com.example.demo.entities.Produit;
import com.example.demo.repos.ProduitRepository;

@SpringBootTest
class ProduitsApplicationTests {

    private ModelMapper modelMapper;

    @Autowired
    private ProduitRepository produitRepository;

    @Test
    public void testCreateCategorieWithProduits() {
        // Créer une catégorie
        Categorie cat = new Categorie();
        cat.setNomCat("Électronique");
        cat.setDescriptionCat("Produits électroniques");

        // Créer des produits
        Produit prod1 = new Produit();
        prod1.setNomProduit("PC Dell");
        prod1.setPrixProduit(2200.50);
        prod1.setDateCreation(new Date());
        prod1.setCategorie(cat); // Associer le produit à la catégorie

        Produit prod2 = new Produit();
        prod2.setNomProduit("Smartphone Samsung");
        prod2.setPrixProduit(800.00);
        prod2.setDateCreation(new Date());
        prod2.setCategorie(cat); // Associer le produit à la catégorie

        // Ajouter les produits à la catégorie
        List<Produit> produits = new ArrayList<>();
        produits.add(prod1);
        produits.add(prod2);
        cat.setProduits(produits);

        // Sauvegarder la catégorie et les produits dans la base de données
        produitRepository.save(prod1);
        produitRepository.save(prod2);

        // Utilisation des getters
        System.out.println("Nom de la catégorie : " + cat.getNomCat());
        System.out.println("Description de la catégorie : " + cat.getDescriptionCat());

        // Utilisation du toString
        System.out.println(cat);
    }
}