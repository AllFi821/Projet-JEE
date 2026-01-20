package projet.commun.dto;

import java.io.Serializable;

@SuppressWarnings("serial")
public class DtoCreneau implements Serializable {

	// -------
	// Champs
	// -------

	private Integer id;
	private String jour;
	private String plageHoraire;

	private Integer idClasse;

	private DtoClasse classe;

	// -------
	// Getters & Setters
	// -------

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getJour() {
		return jour;
	}

	public void setJour(String jour) {
		this.jour = jour;
	}

	public String getPlageHoraire() {
		return plageHoraire;
	}

	public void setPlageHoraire(String plageHoraire) {
		this.plageHoraire = plageHoraire;
	}

	public Integer getIdClasse() {
		return idClasse;
	}

	public void setIdClasse(Integer idClasse) {
		this.idClasse = idClasse;
	}

	public String getLibelle() {
		return jour.substring(0, 1).toUpperCase() + jour.substring(1).toLowerCase() + " (" + plageHoraire + ")";
	}

	public DtoClasse getClasse() {
		return classe;
	}

	public void setClasse(DtoClasse classe) {
		this.classe = classe;
	}

}
