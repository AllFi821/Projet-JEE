package projet.jsf.data.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import projet.commun.dto.DtoClasse;
import projet.commun.dto.DtoCompte;
import projet.commun.dto.DtoCreneau;
import projet.commun.dto.DtoEnfant;
import projet.commun.dto.DtoMouvement;
import projet.commun.dto.DtoParent;
import projet.jsf.data.Classe;
import projet.jsf.data.Compte;
import projet.jsf.data.Creneau;
import projet.jsf.data.Enfant;
import projet.jsf.data.Mouvement;
import projet.jsf.data.Parent;

@Mapper(componentModel = "cdi")
public interface IMapper {

	// -------
	// Compte
	// -------

	Compte map(DtoCompte source);

	DtoCompte map(Compte source);

	Compte duplicate(Compte source);

	Compte update(@MappingTarget Compte target, Compte source);

	// -------
	// Parent
	// -------

	Parent map(DtoParent source);

	DtoParent map(Parent source);

	Parent duplicate(Parent source);

	Parent update(@MappingTarget Parent target, Parent source);

	// -------
	// Enfant
	// -------

	Enfant map(DtoEnfant source);

	DtoEnfant map(Enfant source);

	Enfant duplicate(Enfant source);

	Enfant update(@MappingTarget Enfant target, Enfant source);

	// -------
	// Classe
	// -------

	Classe map(DtoClasse source);

	DtoClasse map(Classe source);

	Classe duplicate(Classe source);

	Classe update(@MappingTarget Classe target, Classe source);

	// -------
	// Creneau
	// -------

	Creneau map(DtoCreneau source);

	DtoCreneau map(Creneau source);

	Creneau duplicate(Creneau source);

	Creneau update(@MappingTarget Creneau target, Creneau source);

	// -------
	// Mouvement
	// -------

	Mouvement map(DtoMouvement source);

	DtoMouvement map(Mouvement source);

	Mouvement duplicate(Mouvement source);

	Mouvement update(@MappingTarget Mouvement target, Mouvement source);
}
