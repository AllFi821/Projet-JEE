package projet.jsf.data;

import java.io.Serializable;
import java.util.Objects;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@SuppressWarnings("serial")
public class Classe implements Serializable {

	private Integer id;

	@NotBlank(message = "Le niveau doit être renseigné")
	@Size(max = 10, message = "Niveau trop long (10 caractères max)")
	private String niveau;

	@Min(value = 1, message = "La capacité doit être supérieure à zéro")
	private int capacite;

	public Classe() {
	}

	public Classe(Integer id, String niveau, int capacite) {
		this.id = id;
		this.niveau = niveau;
		this.capacite = capacite;
	}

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

	public String getLibelle() {
		return niveau + " (" + capacite + " élèves)";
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
		Classe other = (Classe) obj;
		return Objects.equals(id, other.id);
	}
}
