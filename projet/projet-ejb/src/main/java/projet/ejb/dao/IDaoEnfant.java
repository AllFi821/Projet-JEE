package projet.ejb.dao;

import java.util.List;

import projet.ejb.data.Enfant;

public interface IDaoEnfant {

	int inserer(Enfant enfant);

	void modifier(Enfant enfant);

	void supprimer(int idEnfant);

	Enfant retrouver(int idEnfant);

	List<Enfant> listerTout();

	List<Enfant> listerParParent(int idParent);

	int compterParCreneau(int idCreneau);

}
