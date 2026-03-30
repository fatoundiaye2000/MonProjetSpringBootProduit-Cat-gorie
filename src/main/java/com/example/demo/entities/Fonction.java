package com.example.demo.entities;

import java.util.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Fonction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idFonction;

    private String vendeur;
    private String président;
    private String directeur;
	
    @ManyToOne
    private Employe employe;
	
    // Getters et Setters
	public long getIdFonction() {
		return idFonction;
	}
	public void setIdFonction(long idFonction) {
		this.idFonction = idFonction;
	}
	public String getVendeur() {
		return vendeur;
	}
	public void setVendeur(String vendeur) {
		this.vendeur = vendeur;
	}
	public String getPrésident() {
		return président;
	}
	public void setPrésident(String président) {
		this.président = président;
	}
	public String getDirecteur() {
		return directeur;
	}
	public void setDirecteur(String directeur) {
		this.directeur = directeur;
	}
	@Override
	public String toString() {
		return "Fonction [idFonction=" + idFonction + ", vendeur=" + vendeur + ", président=" + président
				+ ", directeur=" + directeur + "]";
	}
	
}
	
	
    