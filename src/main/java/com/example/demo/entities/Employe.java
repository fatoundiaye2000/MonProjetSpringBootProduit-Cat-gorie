package com.example.demo.entities;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Employe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idEmploye;

    private String matricule;
    private String nom;
    private String prenom;

    @JsonIgnore
    @OneToMany(mappedBy = "employe")
    private List<Division> Division;

    @JsonIgnore
    @OneToMany(mappedBy = "employe")
    private List<Fonction> Fonction;
	
    
    // Getters et Setters
	public long getIdEmploye() {
		return idEmploye;
	}
	public void setIdEmploye(long idEmploye) {
		this.idEmploye = idEmploye;
	}
	public String getMatricule() {
		return matricule;
	}
	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public List<Division> getDivision() {
		return Division;
	}
	public void setDivision(List<Division> division) {
		Division = division;
	}
	public List<Fonction> getFonction() {
		return Fonction;
	}
	public void setFonction(List<Fonction> fonction) {
		Fonction = fonction;
		
	}
	@Override
	public String toString() {
		return "Employe [idEmploye=" + idEmploye + ", matricule=" + matricule + ", nom=" + nom + ", prenom=" + prenom
				+ ", Division=" + Division + ", Fonction=" + Fonction + "]";
	}
	
}
    
	
    