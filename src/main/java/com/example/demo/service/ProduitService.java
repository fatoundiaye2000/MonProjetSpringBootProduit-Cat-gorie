package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.ProduitDTO;
import com.example.demo.entities.Produit;

public interface ProduitService {
    ProduitDTO convertEntityToDto(Produit produit);
    Produit convertDtoToEntity(ProduitDTO produitDto);

    ProduitDTO saveProduit(ProduitDTO p);
    ProduitDTO getProduit(Long id);
    List<ProduitDTO> getAllProduits();
    ProduitDTO updateProduit(ProduitDTO p);
    void deleteProduit(Long id);
	Produit convertDtoToEntity1(ProduitDTO produitDto);
}