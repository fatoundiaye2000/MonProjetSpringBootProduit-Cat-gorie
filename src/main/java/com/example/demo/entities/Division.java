package com.example.demo.entities;

import java.util.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Division {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idDivision;

    private String numéroDivision;
    private String nomDivision;
	
    @ManyToOne
    private Employe employe;

    // Getters et Setters
	public long getIdDivision() {
		return idDivision;
	}
	public void setIdDivision(long idDivision) {
		this.idDivision = idDivision;
	}
	public String getNuméroDivision() {
		return numéroDivision;
	}
	public void setNuméroDivision(String numéroDivision) {
		this.numéroDivision = numéroDivision;
	}
	public String getNomDivision() {
		return nomDivision;
	}
	public void setNomDivision(String nomDivision) {
		this.nomDivision = nomDivision;
	}
	@Override
	public String toString() {
		return "Division [idDivision=" + idDivision + ", numéroDivision=" + numéroDivision + ", nomDivision="
				+ nomDivision + "]";
	}
	
}	
	
	
