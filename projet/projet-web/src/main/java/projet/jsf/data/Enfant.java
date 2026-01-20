package projet.jsf.data;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.Objects;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.ws.rs.GET;

@SuppressWarnings("serial")
public class Enfant implements Serializable {

	// -------
	// Champs
	// -------

	private Integer id;

	private Parent parent;
	private Creneau creneau;

	@NotBlank(message = "Le nom doit être renseigné")
	@Size(max = 50, message = "Nom trop long (50 caractères max)")
	private String nom;

	@NotBlank(message = "Le prénom doit être renseigné")
	@Size(max = 50, message = "Prénom trop long (50 caractères max)")
	private String prenom;

	@NotNull(message = "La date de naissance doit être renseignée")
	private Date dateNaissance;

	@Size(max = 100, message = "Nom d’établissement trop long (100 caractères max)")
	private String etablissement;

	@Size(max = 10, message = "Niveau trop long (10 caractères max)")
	private String niveau;

	@Size(max = 20, message = "Mode de paiement trop long (20 caractères max)")
	private String modePaiement;

	private int nombreVersements = 1;
	private Integer idParent;

	// -------
	// Constructeurs
	// -------

	public Enfant() {
	}

	public Enfant(Integer id, String nom, String prenom, Date dateNaissance, String etablissement, String niveau,
			String modePaiement, Parent parent, Creneau creneau) {
		this.id = id;
		this.nom = nom;
		this.prenom = prenom;
		this.dateNaissance = dateNaissance;
		this.etablissement = etablissement;
		this.niveau = niveau;
		this.modePaiement = modePaiement;
		this.parent = parent;
		this.creneau = creneau;
	}

	// -------
	// Getters & setters
	// -------

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Parent getParent() {
		return parent;
	}

	public void setParent(Parent parent) {
		this.parent = parent;
	}

	public Creneau getCreneau() {
		return creneau;
	}

	public void setCreneau(Creneau creneau) {
		this.creneau = creneau;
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

	public int getNombreVersements() {
		return nombreVersements;
	}

	public void setNombreVersements(int nombreVersements) {
		this.nombreVersements = nombreVersements;
	}

	public Integer getIdParent() {
		if (idParent == null && parent != null) {
			return parent.getId(); // retour automatique
		}
		return idParent;
	}

	public void setIdParent(Integer idParent) {
		this.idParent = idParent;
	}

	// -------
	// equals() & hashCode()
	// -------

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		Enfant other = (Enfant) obj;
		return Objects.equals(id, other.id);
	}
}
