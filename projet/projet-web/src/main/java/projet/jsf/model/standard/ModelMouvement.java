package projet.jsf.model.standard;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.ejb.EJB;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;

import projet.commun.dto.DtoMouvement;
import projet.commun.exception.ExceptionValidation;
import projet.commun.service.IServiceMouvement;
import projet.commun.service.IServiceParent;
import projet.jsf.data.Mouvement;
import projet.jsf.data.Parent;
import projet.jsf.data.mapper.IMapper;
import projet.jsf.util.CompteActif;
import projet.jsf.util.UtilJsf;

@SuppressWarnings("serial")
@Named
@ViewScoped
public class ModelMouvement implements Serializable {

	// -------
	// Champs
	// -------

	@Inject
	private CompteActif compteActif;

	private Mouvement courant;

	@EJB
	private IServiceMouvement serviceMouvement;

	@EJB
	private IServiceParent serviceParent;

	@Inject
	private IMapper mapper;

	// -------
	// Getters
	// -------

	public List<Mouvement> getListe() {
		List<Mouvement> liste = new ArrayList<>();

		// Charger tous les parents côté JSF (et les mapper)
		List<Parent> parents = serviceParent.listerTout().stream().map(mapper::map).collect(Collectors.toList());

		// Récupérer les DTO
		List<DtoMouvement> dtos = serviceMouvement.listerTout();

		for (DtoMouvement dto : dtos) {
			Mouvement mouvement = mapper.map(dto);
			// Complément manuel de l'idParent (si le mapper ne le fait pas)
//			if (mouvement.getParent() != null && dto.getIdParent() == null) {
//				dto.setIdParent(mouvement.getParent().getId());
//			}
			System.out.println("DTO mouvement ID = " + dto.getId() + ", idParent = " + dto.getIdParent());
			 
			if (dto.getIdParent() != null) {
				System.out.println("Parents disponibles :");
				for (Parent p : parents) {
					System.out.println(" - ID = " + p.getId() + ", nom = " + p.getNom());
					if (p.getId().equals(dto.getIdParent())) {
						mouvement.setParent(p);
						break;
					}
				}
			}

			liste.add(mouvement);
		}

		return liste;
	}

	public Mouvement getCourant() {
		if (courant == null) {
			courant = new Mouvement();
		}
		return courant;
	}

	public List<Mouvement> getListePourParentActif() {
		var parent = serviceParent.retrouverParCompteId(compteActif.getId());
		if (parent == null)
			return new ArrayList<>();
		System.out.println(">>> ID du parent actif = " + parent.getId());
		return serviceMouvement.listerParParent(parent.getId()).stream().map(mapper::map).collect(Collectors.toList());
	}

	public List<Parent> getParents() {
		return serviceParent.listerTout().stream().map(mapper::map).collect(Collectors.toList());
	}

	// -------
	// Initialisation
	// -------

	public String actualiserCourant() {
		if (courant != null) {
			DtoMouvement dto = serviceMouvement.retrouver(courant.getId());
			if (dto == null) {
				UtilJsf.messageError("Le mouvement demandé n'existe pas");
				return "mouvement/liste";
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
				System.out.println(">>> ID parent courant : "
						+ (courant.getParent() != null ? courant.getParent().getId() : "NULL"));

				serviceMouvement.inserer(mapper.map(courant));
			} else {
				serviceMouvement.modifier(mapper.map(courant));
			}
			UtilJsf.messageInfo("Mise à jour effectuée avec succès.");
			return "liste";
		} catch (ExceptionValidation e) {
			UtilJsf.messageError(e);
			return null;
		}
	}

	public String supprimer(Mouvement item) {
		try {
			serviceMouvement.supprimer(item.getId());
			getListe().remove(item);
			UtilJsf.messageInfo("Suppression effectuée avec succès.");
		} catch (ExceptionValidation e) {
			UtilJsf.messageError(e);
		}
		return null;
	}
}
