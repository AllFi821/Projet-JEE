package projet.jsf.model.standard;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.ejb.EJB;
import javax.faces.event.ComponentSystemEvent;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;

import projet.commun.dto.DtoClasse;
import projet.commun.dto.DtoCreneau;
import projet.commun.dto.DtoEnfant;
import projet.commun.dto.DtoParent;
import projet.commun.exception.ExceptionValidation;
import projet.commun.service.IServiceClasse;
import projet.commun.service.IServiceCreneau;
import projet.commun.service.IServiceEnfant;
import projet.commun.service.IServiceMouvement;
import projet.commun.service.IServiceParent;
import projet.jsf.data.Classe;
import projet.jsf.data.Creneau;
import projet.jsf.data.Enfant;
import projet.jsf.data.Mouvement;
import projet.jsf.data.Parent;
import projet.jsf.data.mapper.IMapper;
import projet.jsf.util.CompteActif;
import projet.jsf.util.UtilJsf;

@SuppressWarnings("serial")
@Named
@ViewScoped
public class ModelEnfant implements Serializable {

	// -------
	// Champs
	// -------

	@Inject
	private CompteActif compteActif;

	private List<Enfant> liste;
	private Enfant courant;

	@EJB
	private IServiceEnfant serviceEnfant;

	@EJB
	private IServiceParent serviceParent;

	@EJB
	private IServiceCreneau serviceCreneau;

	@EJB
	private IServiceClasse serviceClasse;

	@EJB
	private IServiceMouvement serviceMouvement;

	@Inject
	private IMapper mapper;

	private List<Creneau> creneauxDisponiblesFiltres = new ArrayList<>();

	private Integer idParam;

	// -------
	// Getters
	// -------

	public List<Enfant> getListe() {
		if (liste == null) {
			liste = new ArrayList<>();
			for (DtoEnfant dto : serviceEnfant.listerTout()) {
				liste.add(mapper.map(dto));
			}
		}
		return liste;
	}

	public Enfant getCourant() {
		if (courant == null) {
			courant = new Enfant();

			// Injecter le parent à la première instanciation
			DtoParent dtoParent = serviceParent.retrouverParCompteId(compteActif.getId());
			if (dtoParent != null) {
				Parent parent = mapper.map(dtoParent);
				courant.setParent(parent);
				System.out.println(">>> Parent injecté dans courant : " + parent.getNom() + " " + parent.getPrenom());
			}
		}
		return courant;
	}

	public List<Enfant> listerParCompteActif() {
		List<Enfant> liste = new ArrayList<>();

		if (!compteActif.isAdmin()) {
			var parent = serviceParent.retrouverParCompteId(compteActif.getId());
			if (parent != null) {
				for (DtoEnfant dto : serviceEnfant.listerParParent(parent.getId())) {
					liste.add(mapper.map(dto));
				}
			}
		}

		return liste;
	}

	public double getTarifParNiveau(String niveau) {
		switch (niveau) {
		case "6e":
			return 120.0;
		case "5e":
			return 110.0;
		case "4e":
			return 100.0;
		case "3e":
			return 95.0;
		case "Seconde":
			return 130.0;
		case "Première":
			return 135.0;
		case "Terminale":
			return 140.0;
		default:
			return 0.0; // Niveau par défaut
		}
	}

	public List<DtoEnfant> getListeSelonParent() {
		System.out.println(">>> Appel de getListeSelonParent()");
		if (compteActif.isAdmin()) {
			return serviceEnfant.listerTout();
		} else {
			DtoParent dtoParent = serviceParent.retrouverParCompteId(compteActif.getId());
			if (dtoParent != null) {
				System.out.println(">>> Id parent récupéré : " + dtoParent.getId());
				return serviceEnfant.listerParParent(dtoParent.getId());
			} else {
				System.out.println(">>> Aucun parent lié à ce compte.");
				return new ArrayList<>();
			}
		}
	}

	public List<Creneau> getCreneauxDisponibles() {
		return serviceCreneau.listerDisponibles().stream().map(mapper::map).collect(Collectors.toList());
	}

	public List<Creneau> getCreneauxDisponiblesFiltres() {
		return creneauxDisponiblesFiltres;
	}

	public Integer getIdParam() {
		return idParam;
	}

	public void setIdParam(Integer idParam) {
		this.idParam = idParam;
	}

	public void actualiserCreneauxFiltres() {
		if (courant.getNiveau() != null) {
			System.out.println(">>> Niveau sélectionné : " + courant.getNiveau());

			List<DtoCreneau> dtoCreneaux = serviceCreneau.listerParNiveau(courant.getNiveau());

			creneauxDisponiblesFiltres = dtoCreneaux.stream().map(dto -> {
				Creneau creneau = mapper.map(dto);

				if (dto.getIdClasse() != null) {
					System.out.println(">>> DtoCreneau ID : " + dto.getId() + ", idClasse : " + dto.getIdClasse());

					DtoClasse dtoClasse = serviceClasse.retrouver(dto.getIdClasse());
					Classe classe = mapper.map(dtoClasse);

					if (classe == null) {
						System.out.println(">>> Classe NULL après mapping pour idClasse : " + dto.getIdClasse());
					} else {
						System.out
								.println(">>> Classe OK : id=" + classe.getId() + ", capacité=" + classe.getCapacite());
					}

					creneau.setClasse(classe);

				}

				return creneau;
			}).filter(creneau -> {
				if (creneau.getClasse() == null) {
					System.out.println(">>> Créneau sans classe : " + creneau.getId());
					return false;
				}
				int nbInscrits = serviceEnfant.compterParCreneau(creneau.getId());
				int capacite = creneau.getClasse().getCapacite();
				return nbInscrits < capacite;
			}).collect(Collectors.toList());

			System.out.println(">>> Créneaux restants après filtrage : " + creneauxDisponiblesFiltres.size());

		} else {
			creneauxDisponiblesFiltres = new ArrayList<>();
		}
	}

	// -------
	// Initialisation
	// -------

	public void actualiserCourant(ComponentSystemEvent event) {
		if (idParam != null) {
			DtoEnfant dto = serviceEnfant.retrouver(idParam);
			if (dto == null) {
				UtilJsf.messageError("L'enfant demandé n'existe pas.");
				courant = new Enfant();
			} else {
				courant = mapper.map(dto);

				if (dto.getIdParent() != null) {
					DtoParent dtoParent = serviceParent.retrouver(dto.getIdParent());
					if (dtoParent != null) {
						Parent parent = mapper.map(dtoParent);
						courant.setParent(parent);
						System.out.println(">>> Parent réinjecté après mapping : " + parent.getNom());
					}
				}
			}
		} else if (courant == null) {
			getCourant();
		}
	}

	// -------
	// Actions
	// -------

	public String validerMiseAJour() {
		if (courant == null) {
			getCourant();
		}

		try {
			System.out.println(">>> courant.getParent() = "
					+ (courant.getParent() != null ? courant.getParent().getNom() : "null"));

			DtoEnfant dto = mapper.map(courant);

			if (courant.getParent() != null) {
				dto.setIdParent(courant.getParent().getId());
			}
			if (courant.getCreneau() != null) {
				dto.setIdCreneau(courant.getCreneau().getId());
			}

			if (courant.getId() == null) {
				double tarif = getTarifParNiveau(courant.getNiveau());
				Parent parent = courant.getParent();

				if (parent != null) {
					double montantActuel = parent.getMontantRestant();
					parent.setMontantRestant(montantActuel + tarif);
					serviceParent.modifier(mapper.map(parent));
					System.out.println(
							"le tarif du parent : " + parent.getNom() + " " + parent.getPrenom() + " est : " + tarif);
				}

				serviceEnfant.inserer(dto);
				Mouvement mouvement = new Mouvement();
				mouvement.setDateVersement(new Date());
				mouvement.setMontant(tarif);
				mouvement.setIdParent(courant.getParent().getId());

				serviceMouvement.inserer(mapper.map(mouvement)); 
			}

			else {
				System.out.println(">>> appel serviceCreneau.modifier()");
				serviceEnfant.modifier(dto);
			}

			UtilJsf.messageInfo("Mise à jour effectuée avec succès.");
			return "liste";

		} catch (ExceptionValidation e) {
			UtilJsf.messageError(e);
			return null;

		} catch (Exception e) {
			e.printStackTrace();
			Throwable cause = e.getCause();
			while (cause != null) {
				System.err.println("CAUSE: " + cause.getMessage());
				cause = cause.getCause();
			}
			UtilJsf.messageError("Erreur technique : " + e.getMessage());
			return null;
		}
	}

	public String supprimer(DtoEnfant dto) {
		try {
			serviceEnfant.supprimer(dto.getId());
			UtilJsf.messageInfo("Suppression réussie.");
		} catch (ExceptionValidation e) {
			UtilJsf.messageError(e);
			return null;
		}
		return null;
	}

}
