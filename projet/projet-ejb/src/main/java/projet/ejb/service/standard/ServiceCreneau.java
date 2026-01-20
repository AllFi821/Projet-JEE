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

import projet.commun.dto.DtoClasse;
import projet.commun.dto.DtoCreneau;
import projet.commun.exception.ExceptionValidation;
import projet.commun.service.IServiceCreneau;
import projet.ejb.dao.IDaoCreneau;
import projet.ejb.data.Creneau;
import projet.ejb.data.mapper.IMapperEjb;

@Stateless
@Remote
public class ServiceCreneau implements IServiceCreneau {

	@PersistenceContext
	private EntityManager em;

	@Inject
	private IMapperEjb mapper;

	@Inject
	private IDaoCreneau daoCreneau;

	@Override
	public int inserer(DtoCreneau dtoCreneau) throws ExceptionValidation {
		if (daoCreneau.existePourClasse(dtoCreneau.getIdClasse())) {
			throw new ExceptionValidation("Un créneau est déjà associé à cette classe.");
		}

		Creneau entity = mapper.map(dtoCreneau);
		return daoCreneau.inserer(entity);
	}

	@Override
	public void modifier(DtoCreneau dtoCreneau) throws ExceptionValidation {
		verifierValiditeDonnees(dtoCreneau);
		daoCreneau.modifier(mapper.map(dtoCreneau));
	}

	@Override
	public void supprimer(int id) throws ExceptionValidation {
		daoCreneau.supprimer(id);
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public DtoCreneau retrouver(int id) {
		return mapper.map(daoCreneau.retrouver(id));
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<DtoCreneau> listerTout() {
		List<DtoCreneau> liste = new ArrayList<>();
		for (Creneau c : daoCreneau.listerTout()) {
			DtoCreneau dto = mapper.map(c);

			if (c.getClasse() != null) {
				DtoClasse dtoClasse = mapper.map(c.getClasse());
				dto.setClasse(dtoClasse);
				System.out.println(">>> Creneau " + c.getId() + " → classe : " + c.getClasse().getNiveau());
			}

			liste.add(dto);
		}
		return liste;
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<DtoCreneau> listerParClasse(int idClasse) {
		List<DtoCreneau> liste = new ArrayList<>();
		for (Creneau c : daoCreneau.listerParClasse(idClasse)) {
			liste.add(mapper.map(c));
		}
		return liste;
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<DtoCreneau> listerDisponibles() {
		List<DtoCreneau> liste = new ArrayList<>();
		System.out.println(liste);
		for (Creneau c : daoCreneau.listerDisponibles()) {
			liste.add(mapper.map(c));
		}
		return liste;
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<DtoCreneau> listerParNiveau(String niveau) {
		List<DtoCreneau> liste = new ArrayList<>();
		for (Creneau c : daoCreneau.listerParNiveau(niveau)) {
			DtoCreneau dto = mapper.map(c);
			if (c.getClasse() != null) {
				dto.setIdClasse(c.getClasse().getId());
			}
			liste.add(dto);
		}
		return liste;
	}

	private void verifierValiditeDonnees(DtoCreneau dtoCreneau) throws ExceptionValidation {
		StringBuilder message = new StringBuilder();

		if (dtoCreneau.getJour() == null || dtoCreneau.getJour().isBlank()) {
			message.append("\nLe jour est obligatoire.");
		} else if (dtoCreneau.getJour().length() > 20) {
			message.append("\nLe jour est trop long.");
		}

		if (dtoCreneau.getPlageHoraire() == null || dtoCreneau.getPlageHoraire().isBlank()) {
			message.append("\nLa plage horaire est obligatoire.");
		} else if (dtoCreneau.getPlageHoraire().length() > 20) {
			message.append("\nLa plage horaire est trop longue.");
		}

		if (dtoCreneau.getIdClasse() == null) {
			message.append("\nLe créneau doit être rattaché à une classe.");
		}

		if (message.length() > 0) {
			throw new ExceptionValidation(message.substring(1));
		}
	}
}
