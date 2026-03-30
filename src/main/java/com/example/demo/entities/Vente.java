package com.example.demo.entities;

import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Vente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVente;

    private String numeroVente;
    private String dateVente;

    @JsonIgnore
    @OneToMany(mappedBy = "Vente")
    private List<Messager> messager;

	
    // Getters et Setters
	public Long getIdVente() {
		return idVente;
	}

	public void setIdVente(Long idVente) {
		this.idVente = idVente;
	}

	public String getNumeroVente() {
		return numeroVente;
	}

	public void setNumeroVente(String numeroVente) {
		this.numeroVente = numeroVente;
	}

	public String getDateVente() {
		return dateVente;
	}

	public void setDateVente(String dateVente) {
		this.dateVente = dateVente;
	}

	public List<Messager> getMessager() {
		return messager;
	}

	public void setMessager(List<Messager> messager) {
		this.messager = messager;
	}

	@Override
	public String toString() {
		return "Vente [idVente=" + idVente + ", numeroVente=" + numeroVente + ", dateVente=" + dateVente + "]";
	}

}
	
