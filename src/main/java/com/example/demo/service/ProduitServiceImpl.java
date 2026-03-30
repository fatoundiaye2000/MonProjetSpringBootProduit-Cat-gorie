package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.dto.ProduitDTO;
import com.example.demo.entities.Produit;
import com.example.demo.repos.ProduitRepository;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;

@Service
public class ProduitServiceImpl implements ProduitService {

    @Autowired
    private ProduitRepository produitRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public ProduitDTO convertEntityToDto(Produit produit) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        ProduitDTO produitDTO = modelMapper.map(produit, ProduitDTO.class);
        
     // Vérification pour éviter NullPointerException
        if (produit.getCategorie() != null) {
            produitDTO.setNomCat(produit.getCategorie().getNomCat());
        } else {
            produitDTO.setNomCat("Aucune catégorie"); // Ou une valeur par défaut
        }

        return produitDTO;
    }

    @Override
    public Produit convertDtoToEntity(ProduitDTO produitDto) {
        Produit produit = modelMapper.map(produitDto, Produit.class);
        return produit;
    }

    @Override
    public ProduitDTO saveProduit(ProduitDTO p) {
        Produit produit = convertDtoToEntity1(p);
        return convertEntityToDto(produitRepository.save(produit));
    }

    @Override
    public ProduitDTO getProduit(Long id) {
        return convertEntityToDto(produitRepository.findById(id).get());
    }

    @Override
    public List<ProduitDTO> getAllProduits() {
        return produitRepository.findAll().stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProduitDTO updateProduit(ProduitDTO p) {
        return convertEntityToDto(produitRepository.save(convertDtoToEntity1(p)));
    }

    @Override
    public void deleteProduit(Long id) {
        produitRepository.deleteById(id);
    }

	@Override
	public Produit convertDtoToEntity1(ProduitDTO produitDto) {
		// TODO Auto-generated method stub
		return null;
	}
}    