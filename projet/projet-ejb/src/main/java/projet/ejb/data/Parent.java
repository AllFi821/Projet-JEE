package projet.ejb.data;

import static javax.persistence.GenerationType.IDENTITY;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "parent")
public class Parent {

	// -------
	// Champs
	// -------

	@Id
	@GeneratedValue(strategy = IDENTITY)
	@Column(name = "idparent")
	private int id;

	@Column(name = "nom", length = 50, nullable = false)
	private String nom;

	@Column(name = "prenom", length = 50, nullable = false)
	private String prenom;

	@Column(name = "adressepostale", length = 255, nullable = false)
	private String adressePostale;

	@Column(name = "adresseemail", length = 255, nullable = false)
	private String adresseEmail;

	@Column(name = "telephone", length = 15, nullable = false)
	private String telephone;

	@Column(name = "montantrestant", nullable = false)
	private Double montantRestant = 0.0;

	@ManyToOne
	@JoinColumn(name = "idCompte", nullable = false)
	private Compte compte;

	@OneToMany(mappedBy = "parent", cascade = CascadeType.ALL)
	private List<Enfant> enfants;

	@OneToMany(mappedBy = "parent", cascade = CascadeType.ALL)
	private List<Mouvement> mouvements;

	// -------
	// Constructeurs
	// -------

	public Parent() {
	}

	public Parent(int id, Compte compte, String nom, String prenom, String adressePostale, String adresseEmail,
			String telephone, Double montantRestant) {
		this.id = id;
		this.compte = compte;
		this.nom = nom;
		this.prenom = prenom;
		this.adressePostale = adressePostale;
		this.adresseEmail = adresseEmail;
		this.telephone = telephone;
		this.montantRestant = montantRestant;
	}

	// -------
	// Getters & setters
	// -------

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Compte getCompte() {
		return compte;
	}

	public void setCompte(Compte compte) {
		this.compte = compte;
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

	public String getAdressePostale() {
		return adressePostale;
	}

	public void setAdressePostale(String adressePostale) {
		this.adressePostale = adressePostale;
	}

	public String getAdresseEmail() {
		return adresseEmail;
	}

	public void setAdresseEmail(String adresseEmail) {
		this.adresseEmail = adresseEmail;
	}

	public String getTelephone() {
		return telephone;
	}

	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}

	public Double getMontantRestant() {
		return montantRestant;
	}

	public void setMontantRestant(Double montantRestant) {
		this.montantRestant = montantRestant;
	}

	public List<Enfant> getEnfants() {
		return enfants;
	}

	public void setEnfants(List<Enfant> enfants) {
		this.enfants = enfants;
	}

	public List<Mouvement> getMouvements() {
		return mouvements;
	}

	public void setMouvements(List<Mouvement> mouvements) {
		this.mouvements = mouvements;
	}

	// -------
	// equals() et hashCode()
	// -------

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + id;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Parent other = (Parent) obj;
		if (id != other.id)
			return false;
		return true;
	}
}