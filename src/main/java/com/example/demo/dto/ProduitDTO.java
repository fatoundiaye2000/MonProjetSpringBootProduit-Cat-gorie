package com.example.demo.dto;

import java.util.Date;

public class ProduitDTO {
    private String nomProduit;
    private Double prixProduit;
    private Date dateCreation;
    private String nomCat; // Ajouté pour inclure le nom de la catégorie

    // Constructeur sans arguments
    public ProduitDTO() {
    }

    // Constructeur avec arguments
    public ProduitDTO(String nomProduit, Double prixProduit, Date dateCreation, String nomCat) {
        this.nomProduit = nomProduit;
        this.prixProduit = prixProduit;
        this.dateCreation = dateCreation;
        this.nomCat = nomCat;
    }

    // Getters et Setters
    public String getNomProduit() {
        return nomProduit;
    }

    public void setNomProduit(String nomProduit) {
        this.nomProduit = nomProduit;
    }

    public Double getPrixProduit() {
        return prixProduit;
    }

    public void setPrixProduit(Double prixProduit) {
        this.prixProduit = prixProduit;
    }

    public Date getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }

    public String getNomCat() {
        return nomCat;
    }

    public void setNomCat(String nomCat) {
        this.nomCat = nomCat;
    }

	public void setIdProduit(Long id) {
		// TODO Auto-generated method stub
		
	}
}
