package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Messager {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idMessager;

    private String nomMessager;
    private String prenomMessager;
    private String adresse;
    private String téléphone;
    
    @ManyToOne
    private Vente Vente;
	
    
    // Getters et Setters
	public long getIdMessager() {
		return idMessager;
	}
	public void setIdMessager(long idMessager) {
		this.idMessager = idMessager;
	}
	public String getNomMessager() {
		return nomMessager;
	}
	public void setNomMessager(String nomMessager) {
		this.nomMessager = nomMessager;
	}
	public String getPrenomMessager() {
		return prenomMessager;
	}
	public void setPrenomMessager(String prenomMessager) {
		this.prenomMessager = prenomMessager;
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
		return "Messager [idMessager=" + idMessager + ", nomMessager=" + nomMessager + ", prenomMessager="
				+ prenomMessager + ", adresse=" + adresse + ", téléphone=" + téléphone + "]";
	}
    
}
	
    
   