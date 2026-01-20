package projet.commun.dto;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class DtoEnfant implements Serializable {

	// -------
	// Champs
	// -------

	private Integer id;
	private String nom;
	private String prenom;
	private Date dateNaissance;
	private String etablissement;
	private String niveau;
	private String modePaiement;

	private Integer idParent;
	private Integer idCreneau;

	private int nombreVersements = 1;

	// -------
	// Getters & Setters
	// -------

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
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

	public Date getDateNaissance() {
		return dateNaissance;
	}

	public void setDateNaissance(Date dateNaissance) {
		this.dateNaissance = dateNaissance;
	}

	public String getEtablissement() {
		return etablissement;
	}

	public void setEtablissement(String etablissement) {
		this.etablissement = etablissement;
	}

	public String getNiveau() {
		return niveau;
	}

	public void setNiveau(String niveau) {
		this.niveau = niveau;
	}

	public String getModePaiement() {
		return modePaiement;
	}

	public void setModePaiement(String modePaiement) {
		this.modePaiement = modePaiement;
	}

	public Integer getIdParent() {
		return idParent;
	}

	public void setIdParent(Integer idParent) {
		this.idParent = idParent;
	}

	public Integer getIdCreneau() {
		return idCreneau;
	}

	public void setIdCreneau(Integer idCreneau) {
		this.idCreneau = idCreneau;
	}

	public int getNombreVersements() {
		return nombreVersements;
	}

	public void setNombreVersements(int nombreVersements) {
		this.nombreVersements = nombreVersements;
	}
}
