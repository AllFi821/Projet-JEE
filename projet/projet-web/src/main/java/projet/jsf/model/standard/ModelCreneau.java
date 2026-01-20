package projet.jsf.model.standard;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.ejb.EJB;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;

import projet.commun.dto.DtoCreneau;
import projet.commun.exception.ExceptionValidation;
import projet.commun.service.IServiceClasse;
import projet.commun.service.IServiceCreneau;
import projet.jsf.data.Classe;
import projet.jsf.data.Creneau;
import projet.jsf.data.mapper.IMapper;
import projet.jsf.util.UtilJsf;

@SuppressWarnings("serial")
@Named
@ViewScoped
public class ModelCreneau implements Serializable {

	// -------
	// Champs
	// -------

	private List<Creneau> liste;
	private Creneau courant;

	@EJB
	private IServiceCreneau serviceCreneau;

	@EJB
	private IServiceClasse serviceClasse;

	@Inject
	private IMapper mapper;

	private Integer idParam;
	private Integer idClasse;

	// -------
	// Getters
	// -------

	public List<Creneau> getListe() {
		if (liste == null) {
			liste = new ArrayList<>();
			for (DtoCreneau dto : serviceCreneau.listerTout()) {
				liste.add(mapper.map(dto));
			}
		}
		return liste;
	}

	public Creneau getCourant() {
		if (courant == null) {
			courant = new Creneau();
		}
		return courant;
	}

	public List<String> getJours() {
		return Arrays.asList("Lundi", "Mardi", "Mercredi", "Jeudi", "Vendredi");
	}

	public List<String> getPlagesHoraires() {
		return Arrays.asList("08:00 - 09:00", "09:00 - 10:00", "10:00 - 11:00", "11:00 - 12:00", "13:00 - 14:00",
				"14:00 - 15:00", "15:00 - 16:00");
	}

	public List<Classe> getClasses() {
		return serviceClasse.listerTout().stream().map(mapper::map).collect(Collectors.toList());
	}

	public Integer getIdParam() {
		return idParam;
	}

	public void setIdParam(Integer idParam) {
		this.idParam = idParam;
	}

	public Integer getIdClasse() {
		return idClasse;
	}

	public void setIdClasse(Integer idClasse) {
		this.idClasse = idClasse;
	}

	// -------
	// Initialisation
	// -------

	public String actualiserCourant() {
		if (idParam != null) {
			var dto = serviceCreneau.retrouver(idParam);
			if (dto == null) {
				UtilJsf.messageError("Le créneau demandé n'existe pas");
				return "liste";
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
			DtoCreneau dto = mapper.map(courant);
			dto.setId(courant.getId());
			dto.setIdClasse(courant.getClasse().getId());
			if (dto.getId() == null) {
				serviceCreneau.inserer(mapper.map(courant));
			} else {
				System.out.println(">>> appel serviceCreneau.modifier()");
				serviceCreneau.modifier(dto);
				System.out.println(">>> retour serviceCreneau.modifier()");
			}
			UtilJsf.messageInfo("Mise à jour effectuée avec succès.");
			return "liste";
		} catch (ExceptionValidation e) {
			UtilJsf.messageError(e);
			return null;
		} catch (Exception e) {
			e.printStackTrace();
			UtilJsf.messageError("Erreur technique : " + e.getMessage());
			return null;
		}
	}

	public String supprimer(Creneau item) {
		try {
			serviceCreneau.supprimer(item.getId());
			getListe().remove(item);
			UtilJsf.messageInfo("Suppression effectuée avec succès.");
		} catch (ExceptionValidation e) {
			UtilJsf.messageError(e);
		}
		return null;
	}
}
