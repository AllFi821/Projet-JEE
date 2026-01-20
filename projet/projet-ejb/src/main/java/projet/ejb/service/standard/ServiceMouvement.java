package projet.ejb.service.standard;

import static javax.ejb.TransactionAttributeType.NOT_SUPPORTED;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.slf4j.Logger; // à inclure dans le pom comme dépendance  
import org.slf4j.LoggerFactory;

import projet.commun.dto.DtoMouvement;
import projet.commun.exception.ExceptionValidation;
import projet.commun.service.IServiceMouvement;
import projet.ejb.dao.IDaoMouvement;
import projet.ejb.data.Mouvement;
import projet.ejb.data.Parent;
import projet.ejb.data.mapper.IMapperEjb;

@Stateless
@Remote
public class ServiceMouvement implements IServiceMouvement {

	// -------
	// Champs
	// -------

	private static final Logger logger = LoggerFactory.getLogger(ServiceMouvement.class);

	@PersistenceContext
	private EntityManager em;

	@Inject
	private IMapperEjb mapper;

	@Inject
	private IDaoMouvement daoMouvement;

	@Inject
	private projet.ejb.dao.IDaoParent daoParent;

	// -------
	// Actions
	// -------

	@Override
	public int inserer(DtoMouvement dtoMouvement) throws ExceptionValidation {
		verifierValiditeDonnees(dtoMouvement);

		Mouvement mouvement = mapper.map(dtoMouvement);

		if (dtoMouvement.getIdParent() != null) {
			Parent parent = daoParent.retrouver(dtoMouvement.getIdParent());
			System.out.println(">>> Parent récupéré = " + (parent != null ? parent.getNom() : "NULL"));
			mouvement.setParent(parent);

		}

		return daoMouvement.inserer(mouvement);
	}

	@Override
	public void modifier(DtoMouvement dtoMouvement) throws ExceptionValidation {
		verifierValiditeDonnees(dtoMouvement);
		daoMouvement.modifier(mapper.map(dtoMouvement));
	}

	@Override
	public void supprimer(int id) throws ExceptionValidation {
		daoMouvement.supprimer(id);
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public DtoMouvement retrouver(int id) {
		return mapper.map(daoMouvement.retrouver(id));
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<DtoMouvement> listerTout() {
		List<DtoMouvement> liste = new ArrayList<>();
		for (Mouvement mouvement : daoMouvement.listerTout()) {
			liste.add(mapper.map(mouvement));
		}
		return liste;
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<DtoMouvement> listerParParent(int idParent) {
		List<DtoMouvement> liste = new ArrayList<>();
		for (Mouvement mouvement : daoMouvement.listerParParent(idParent)) {
			liste.add(mapper.map(mouvement));
		}
		return liste;
	}

	// -------
	// Méthodes auxiliaires
	// -------

	private void verifierValiditeDonnees(DtoMouvement dtoMouvement) throws ExceptionValidation {
		StringBuilder message = new StringBuilder();

		if (dtoMouvement.getMontant() <= 0) {
			message.append("\nLe montant doit être supérieur à 0.");
		}

		if (dtoMouvement.getDateVersement() == null) {
			message.append("\nLa date de versement est absente.");
		} else if (dtoMouvement.getDateVersement().after(new Date())) {
			message.append("\nLa date de versement ne peut pas être future.");
		}

		if (dtoMouvement.getIdParent() == null) {
			message.append("\nAucun parent n'est associé à ce mouvement.");
		}

		if (message.length() > 0) {
			throw new ExceptionValidation(message.substring(1));
		}
	}
}
