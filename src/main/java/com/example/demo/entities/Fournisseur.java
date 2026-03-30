package com.example.demo.entities;

import java.util.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Fournisseur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idFournisseur;

    private String nomFournisseur;
    private String prenomFournisseur;
    private String adresse;
    private String téléphone;
	
	
    // Getters et Setters
	public long getIdFournisseur() {
		return idFournisseur;
	}
	public void setIdFournisseur(long idFournisseur) {
		this.idFournisseur = idFournisseur;
	}
	public String getNomFournisseur() {
		return nomFournisseur;
	}
	public void setNomFournisseur(String nomFournisseur) {
		this.nomFournisseur = nomFournisseur;
	}
	public String getPrenomFournisseur() {
		return prenomFournisseur;
	}
	public void setPrenomFournisseur(String prenomFournisseur) {
		this.prenomFournisseur = prenomFournisseur;
	}
	public String getAdresse() {
		return adresse;
	}
	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}
	public String getTéléphone() {
		return téléphone;
	}
	public void setTéléphone(String téléphone) {
		this.téléphone = téléphone;
	}
	@Override
	public String toString() {
		return "Fournisseur [idFournisseur=" + idFournisseur + ", nomFournisseur=" + nomFournisseur
				+ ", prenomFournisseur=" + prenomFournisseur + ", adresse=" + adresse + ", téléphone=" + téléphone
				+ "]";
	}
	
}
	
	
	