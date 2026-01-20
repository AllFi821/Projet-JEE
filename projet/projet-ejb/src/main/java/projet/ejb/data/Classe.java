package projet.ejb.data;

import static javax.persistence.GenerationType.IDENTITY;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "classe")
public class Classe {

	// -------
	// Champs
	// -------

	@Id
	@GeneratedValue(strategy = IDENTITY)
	@Column(name = "idClasse")
	private int id;

	@Column(name = "niveau")
	private String niveau;

	@Column(name = "capacite")
	private int capacite;

	@OneToMany(mappedBy = "classe", cascade = CascadeType.ALL)
	private List<Creneau> creneaux;

	// -------
	// Constructeurs
	// -------

	public Classe() {
	}

	public Classe(int id, String niveau, int capacite) {
		this.id = id;
		this.niveau = niveau;
		this.capacite = capacite;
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

	public List<Creneau> getCreneaux() {
		return creneaux;
	}

	public void setCreneaux(List<Creneau> creneaux) {
		this.creneaux = creneaux;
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
		Classe other = (Classe) obj;
		if (id != other.id)
			return false;
		return true;
	}
}
