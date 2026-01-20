package projet.commun.service;

import java.util.List;

import projet.commun.dto.DtoClasse;
import projet.commun.exception.ExceptionValidation;

public interface IServiceClasse {

	int inserer(DtoClasse dtoClasse) throws ExceptionValidation;

	void modifier(DtoClasse dtoClasse) throws ExceptionValidation;

	void supprimer(int idClasse) throws ExceptionValidation;

	DtoClasse retrouver(int idClasse);

	List<DtoClasse> listerTout();
}
