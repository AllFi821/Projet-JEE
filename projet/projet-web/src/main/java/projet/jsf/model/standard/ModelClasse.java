package projet.jsf.model.standard;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import projet.commun.dto.DtoClasse;
import projet.commun.exception.ExceptionValidation;
import projet.commun.service.IServiceClasse;
import projet.jsf.data.Classe;
import projet.jsf.data.mapper.IMapper;
import projet.jsf.util.UtilJsf;

@SuppressWarnings("serial")
@Named
@ViewScoped
public class ModelClasse implements Serializable {

	// -------
	// Champs
	// -------

	private static final Logger logger = LoggerFactory.getLogger(ModelClasse.class);

	private List<Classe> liste;
	private Classe courant;

	@EJB
	private IServiceClasse serviceClasse;

	@Inject
	private IMapper mapper;

	// -------
	// Getters
	// -------

	public List<Classe> getListe() {
		if (liste == null) {
			liste = new ArrayList<>();
			for (DtoClasse dto : serviceClasse.listerTout()) {
				liste.add(mapper.map(dto));
			}
		}
		return liste;
	}

	public Classe getCourant() {
		if (courant == null) {
			courant = new Classe();
		}
		return courant;
	}

	// -------
	// Initialisation
	// -------

	public String actualiserCourant() {
		if (courant != null) {
			DtoClasse dto = serviceClasse.retrouver(courant.getId());
			if (dto == null) {
				UtilJsf.messageError("La classe demandée n'existe pas");
				return "classe/liste";
			} else {
				courant = mapper.map(dto);
			}
		}
		return null;
	}

	// -------
	// Actions
	// -------

	public String validerMiseAJour() {
		try {
			if (courant.getId() == null) {
				serviceClasse.inserer(mapper.map(courant));
			} else {
				serviceClasse.modifier(mapper.map(courant));
			}
			UtilJsf.messageInfo("Mise à jour effectuée avec succès.");
			return "liste";
		} catch (ExceptionValidation e) {
			UtilJsf.messageError(e);
			return null;
		}
	}

	public String supprimer(Classe item) {
		try {
			serviceClasse.supprimer(item.getId());
			getListe().remove(item);
			UtilJsf.messageInfo("Suppression effectuée avec succès.");
		} catch (ExceptionValidation e) {
			UtilJsf.messageError(e);
		}
		return null;
	}
}
