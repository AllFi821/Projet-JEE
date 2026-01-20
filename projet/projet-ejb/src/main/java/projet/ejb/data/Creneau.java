package projet.ejb.data;

import static javax.persistence.GenerationType.IDENTITY;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "creneau")
public class Creneau {

	// -------
	// Champs
	// -------

	@Id
	@GeneratedValue(strategy = IDENTITY)
	@Column(name = "idCreneau")
	private int id;

	@Column(name = "jour")
	private String jour;

	@Column(name = "plageHoraire")
	private String plageHoraire;

	@ManyToOne
	@JoinColumn(name = "idClasse")
	private Classe classe;

	// -------
	// Constructeurs
	// -------

	public Creneau() {
	}

	public Creneau(int id, String jour, String plageHoraire, Classe classe) {
		this.id = id;
		this.jour = jour;
		this.plageHoraire = plageHoraire;
		this.classe = classe;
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

	public Classe getClasse() {
		return classe;
	}

	public void setClasse(Classe classe) {
		this.classe = classe;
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
		Creneau other = (Creneau) obj;
		if (id != other.id)
			return false;
		return true;
	}
}
