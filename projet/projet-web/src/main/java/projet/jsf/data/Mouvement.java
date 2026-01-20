package projet.jsf.data;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@SuppressWarnings("serial")
public class Mouvement implements Serializable {

	private Integer id;

	@Min(value = 1, message = "Le montant doit être supérieur à 0")
	private double montant;

	@NotNull(message = "La date de versement doit être renseignée")
	private Date dateVersement;

	private Parent parent;
	private Enfant enfant;
	private Integer idParent;

	public Mouvement() {
	}

	public Mouvement(Integer id, double montant, Date dateVersement, Parent parent) {
		this.id = id;
		this.montant = montant;
		this.dateVersement = dateVersement;
		this.parent = parent;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public double getMontant() {
		return montant;
	}

	public void setMontant(double montant) {
		this.montant = montant;
	}

	public Date getDateVersement() {
		return dateVersement;
	}

	public void setDateVersement(Date dateVersement) {
		this.dateVersement = dateVersement;
	}

	public Parent getParent() {
		return parent;
	}

	public void setParent(Parent parent) {
		this.parent = parent;
	}

	public Integer getIdParent() {
		return idParent;
	}

	public void setIdParent(Integer idParent) {
		this.idParent = idParent;
	}

	public Enfant getEnfant() {
		return enfant;
	}

	public void setEnfant(Enfant enfant) {
		this.enfant = enfant;
	}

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
		Mouvement other = (Mouvement) obj;
		return Objects.equals(id, other.id);
	}
}
