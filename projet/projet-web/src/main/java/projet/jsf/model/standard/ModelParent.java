package projet.jsf.model.standard;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.ejb.EJB;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import projet.commun.dto.DtoEnfant;
import projet.commun.dto.DtoParent;
import projet.commun.exception.ExceptionValidation;
import projet.commun.service.IServiceCompte;
import projet.commun.service.IServiceEnfant;
import projet.commun.service.IServiceParent;
import projet.jsf.data.Compte;
import projet.jsf.data.Parent;
import projet.jsf.data.mapper.IMapper;
import projet.jsf.util.UtilJsf;

@SuppressWarnings("serial")
@Named
@ViewScoped
public class ModelParent implements Serializable {

	// -------
	// Champs
	// -------

	private static final Logger logger = LoggerFactory.getLogger(ModelParent.class);

	private List<Parent> liste;
	private Parent courant;

	@EJB
	private IServiceParent serviceParent;

	@EJB
	private IServiceEnfant serviceEnfant;
	
	@EJB
	private IServiceCompte serviceCompte;

	@Inject
	private IMapper mapper;

	// -------
	// Getters
	// -------

	public List<Parent> getListe() {
		if (liste == null) {
			liste = new ArrayList<>();
			for (DtoParent dto : serviceParent.listerTout()) {
				liste.add(mapper.map(dto));
			}
		}
		return liste;
	}

	public Parent getCourant() {
		if (courant == null) {
			courant = new Parent();
		}
		return courant;
	}

	// -------
	// Initialisation
	// -------

	public String actualiserCourant() {
		if (courant != null && courant.getId() != null) {
			DtoParent dto = serviceParent.retrouver(courant.getId());
			if (dto == null) {
				UtilJsf.messageError("Le parent demandé n'existe pas");
				return "parents";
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
				serviceParent.inserer(mapper.map(courant));
			} else {
				serviceParent.modifier(mapper.map(courant));
			}
			UtilJsf.messageInfo("Mise à jour effectuée avec succès.");
			return "parents";
		} catch (ExceptionValidation e) {
			UtilJsf.messageError(e);
			return null;
		}
	}

	public String supprimer(Parent item) {
		try {
			serviceParent.supprimer(item.getId());
			getListe().remove(item);
			UtilJsf.messageInfo("Suppression effectuée avec succès.");
		} catch (ExceptionValidation e) {
			UtilJsf.messageError(e);
		}
		return null;
	}

	public boolean afficherVersement() {
		var parent = courant;
		if (parent == null)
			return false;

		var enfants = serviceEnfant.listerParParent(parent.getId());

		for (DtoEnfant enfant : enfants) {
			if ("Versement".equals(enfant.getModePaiement())) {
				return true;
			}
		}
		return false;
	}

	public double getMontantParVersementParent(Parent parent) {
		// Vérifie que le parent a bien été enregistré
		if (parent == null || parent.getId() == null) {
			return 0.0; // Aucun calcul si parent pas encore en base
		}

		int nbVersements = 1;
		var enfants = serviceEnfant.listerParParent(parent.getId());

		for (DtoEnfant enfant : enfants) {
			if ("Versement".equals(enfant.getModePaiement())) {
				nbVersements = getNombreVersementsSimulé(enfant);
				break;
			}
		}

		return Math.round((parent.getMontantRestant() / nbVersements) * 100.0) / 100.0;
	}

	private int getNombreVersementsSimulé(DtoEnfant enfant) {
		// ici : tous les paiements en "Versement" -> 3 fois
		return 3;
	}

	public double getMontantRestantPourParent() {
		return courant != null ? courant.getMontantRestant() : 0.0;
	}

	public List<Compte> getComptesUtilisateurs() {
		return serviceCompte.listerNonAdmin().stream().map(mapper::map).collect(Collectors.toList());
	}

}
