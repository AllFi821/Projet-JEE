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

import projet.commun.dto.DtoEnfant;
import projet.commun.exception.ExceptionValidation;
import projet.commun.service.IServiceEnfant;
import projet.ejb.dao.IDaoEnfant;
import projet.ejb.data.Creneau;
import projet.ejb.data.Enfant;
import projet.ejb.data.Parent;
import projet.ejb.data.mapper.IMapperEjb;

@Stateless
@Remote
public class ServiceEnfant implements IServiceEnfant {

	@PersistenceContext
	private EntityManager em;

	@Inject
	private IMapperEjb mapper;

	@Inject
	private IDaoEnfant daoEnfant;

	@Override
	public int inserer(DtoEnfant dtoEnfant) throws ExceptionValidation {
		verifierValiditeDonnees(dtoEnfant);

		Enfant entity = mapper.map(dtoEnfant);

		if (dtoEnfant.getIdParent() != null) {
			entity.setParent(em.getReference(Parent.class, dtoEnfant.getIdParent()));
		}
		if (dtoEnfant.getIdCreneau() != null) {
			entity.setCreneau(em.getReference(Creneau.class, dtoEnfant.getIdCreneau()));
		}

		return daoEnfant.inserer(entity);
	}

	@Override
	public void modifier(DtoEnfant dtoEnfant) throws ExceptionValidation {
		verifierValiditeDonnees(dtoEnfant);
		
		Enfant entity = mapper.map(dtoEnfant);

		if (dtoEnfant.getIdParent() != null) {
			entity.setParent(em.getReference(Parent.class, dtoEnfant.getIdParent()));
		}
		if (dtoEnfant.getIdCreneau() != null) {
			entity.setCreneau(em.getReference(Creneau.class, dtoEnfant.getIdCreneau()));
		}
		daoEnfant.modifier(mapper.map(dtoEnfant));
	}

	@Override
	public void supprimer(int id) throws ExceptionValidation {
		daoEnfant.supprimer(id);
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public DtoEnfant retrouver(int id) {
		Enfant entity = daoEnfant.retrouver(id);
		DtoEnfant dto = mapper.map(entity);

		if (entity.getParent() != null) {
			dto.setIdParent(entity.getParent().getId());
		}
		if (entity.getCreneau() != null) {
			dto.setIdCreneau(entity.getCreneau().getId());
		}

		return dto;
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<DtoEnfant> listerTout() {
		List<DtoEnfant> liste = new ArrayList<>();
		for (Enfant enfant : daoEnfant.listerTout()) {
			liste.add(mapper.map(enfant));
		}
		return liste;
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<DtoEnfant> listerParParent(int idParent) {
		List<DtoEnfant> liste = new ArrayList<>();
		for (Enfant enfant : daoEnfant.listerParParent(idParent)) {
			liste.add(mapper.map(enfant));
		}
		return liste;
	}

	@Override
	public int compterParCreneau(int idCreneau) {
		return daoEnfant.compterParCreneau(idCreneau);
	}

	private void verifierValiditeDonnees(DtoEnfant dtoEnfant) throws ExceptionValidation {
		StringBuilder message = new StringBuilder();

		if (dtoEnfant.getNom() == null || dtoEnfant.getNom().isBlank()) {
			message.append("\nLe nom est absent.");
		} else if (dtoEnfant.getNom().length() > 50) {
			message.append("\nLe nom est trop long.");
		}

		if (dtoEnfant.getPrenom() == null || dtoEnfant.getPrenom().isBlank()) {
			message.append("\nLe prénom est absent.");
		} else if (dtoEnfant.getPrenom().length() > 50) {
			message.append("\nLe prénom est trop long.");
		}

		if (dtoEnfant.getEtablissement() != null && dtoEnfant.getEtablissement().length() > 100) {
			message.append("\nLe nom de l’établissement est trop long.");
		}

		if (dtoEnfant.getNiveau() != null && dtoEnfant.getNiveau().length() > 10) {
			message.append("\nLe niveau est trop long.");
		}

		if (dtoEnfant.getModePaiement() != null && dtoEnfant.getModePaiement().length() > 20) {
			message.append("\nLe mode de paiement est trop long.");
		}

		if (dtoEnfant.getIdParent() == null) {
			message.append("\nL'enfant doit être rattaché à un parent.");
		}

		if (message.length() > 0) {
			throw new ExceptionValidation(message.substring(1));
		}
	}
}
