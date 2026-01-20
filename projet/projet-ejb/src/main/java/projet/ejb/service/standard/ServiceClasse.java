package projet.ejb.service.standard;

import static javax.ejb.TransactionAttributeType.NOT_SUPPORTED;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import projet.commun.dto.DtoClasse;
import projet.commun.exception.ExceptionValidation;
import projet.commun.service.IServiceClasse;
import projet.ejb.dao.IDaoClasse;
import projet.ejb.data.Classe;
import projet.ejb.data.mapper.IMapperEjb;

@Stateless
@Remote
public class ServiceClasse implements IServiceClasse {

	private static final Logger logger = LoggerFactory.getLogger(ServiceClasse.class);

	@PersistenceContext
	private EntityManager em;

	@Inject
	private IMapperEjb mapper;

	@Inject
	private IDaoClasse daoClasse;

	@Override
	public int inserer(DtoClasse dtoClasse) throws ExceptionValidation {
		verifierValiditeDonnees(dtoClasse);
		return daoClasse.inserer(mapper.map(dtoClasse));
	}

	@Override
	public void modifier(DtoClasse dtoClasse) throws ExceptionValidation {
		verifierValiditeDonnees(dtoClasse);
		daoClasse.modifier(mapper.map(dtoClasse));
	}

	@Override
	public void supprimer(int id) throws ExceptionValidation {
		daoClasse.supprimer(id);
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public DtoClasse retrouver(int id) {
		return mapper.map(daoClasse.retrouver(id));
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<DtoClasse> listerTout() {
		List<DtoClasse> liste = new ArrayList<>();
		for (Classe entity : daoClasse.listerTout()) {
			liste.add(mapper.map(entity));
		}
		return liste;
	}

	private void verifierValiditeDonnees(DtoClasse dtoClasse) throws ExceptionValidation {
		var message = new StringBuilder();

		if (dtoClasse.getNiveau() == null || dtoClasse.getNiveau().isBlank()) {
			message.append("\nLe niveau est obligatoire.");
		} else if (dtoClasse.getNiveau().length() > 10) {
			message.append("\nLe niveau est trop long.");
		}

		if (dtoClasse.getCapacite() <= 0) {
			message.append("\nLa capacité doit être strictement positive.");
		}

		if (message.length() > 0) {
			throw new ExceptionValidation(message.substring(1));
		}
	}
}
