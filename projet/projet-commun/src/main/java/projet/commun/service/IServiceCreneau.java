package projet.commun.service;

import java.util.List;

import projet.commun.dto.DtoCreneau;
import projet.commun.exception.ExceptionValidation;


public interface IServiceCreneau {

	int inserer(DtoCreneau dtoCreneau) throws ExceptionValidation;

	void modifier(DtoCreneau dtoCreneau) throws ExceptionValidation;

	void supprimer(int idCreneau) throws ExceptionValidation;

	DtoCreneau retrouver(int idCreneau);

	List<DtoCreneau> listerTout();

	List<DtoCreneau> listerParClasse(int idClasse);

	public List<DtoCreneau> listerDisponibles();

	List<DtoCreneau> listerParNiveau(String niveau);
}
