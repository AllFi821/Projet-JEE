package projet.commun.dto;

import java.io.Serializable;

@SuppressWarnings("serial")
public class DtoClasse implements Serializable {

	// -------
	// Champs
	// -------

	private Integer id;
	private String niveau;
	private int capacite;

	// -------
	// Getters & Setters
	// -------

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNiveau() {
		return niveau;
	}

	public void setNiveau(String niveau) {
		this.niveau = niveau;
	}

	public int getCapacite() {
		return capacite;
	}

	public void setCapacite(int capacite) {
		this.capacite = capacite;
	}
}
