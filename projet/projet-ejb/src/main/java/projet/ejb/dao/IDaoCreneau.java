package projet.ejb.dao;

import java.util.List;

import projet.ejb.data.Creneau;

public interface IDaoCreneau {

	int inserer(Creneau creneau);

	void modifier(Creneau creneau);

	void supprimer(int idCreneau);

	Creneau retrouver(int idCreneau);

	List<Creneau> listerTout();

	List<Creneau> listerParClasse(int idClasse);

	public List<Creneau> listerDisponibles();

	boolean existePourClasse(Integer idClasse);

	List<Creneau> listerParNiveau(String niveau);
}
