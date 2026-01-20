package projet.jsf.data;

import java.io.Serializable;
import java.util.Objects;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@SuppressWarnings("serial")
public class Creneau implements Serializable {

	private Integer id;

	@NotBlank(message = "Le jour doit être renseigné")
	@Size(max = 20, message = "Jour trop long (20 caractères max)")
	private String jour;

	@NotBlank(message = "La plage horaire doit être renseignée")
	@Size(max = 20, message = "Plage horaire trop longue (20 caractères max)")
	private String plageHoraire;

	private Classe classe;

	public Creneau() {
	}

	public Creneau(Integer id, String jour, String plageHoraire, Classe classe) {
		this.id = id;
		this.jour = jour;
		this.plageHoraire = plageHoraire;
		this.classe = classe;
	}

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

	public Classe getClasse() {
		return classe;
	}

	public void setClasse(Classe classe) {
		this.classe = classe;
	}

	public String getLibelle() {
		return jour + " " + plageHoraire;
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
		Creneau other = (Creneau) obj;
		return Objects.equals(id, other.id);
	}
}
