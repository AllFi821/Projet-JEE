package projet.ejb.data.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import projet.commun.dto.DtoClasse;
import projet.commun.dto.DtoCompte;
import projet.commun.dto.DtoCreneau;
import projet.commun.dto.DtoEnfant;
import projet.commun.dto.DtoMouvement;
import projet.commun.dto.DtoParent;
import projet.ejb.data.Classe;
import projet.ejb.data.Compte;
import projet.ejb.data.Creneau;
import projet.ejb.data.Enfant;
import projet.ejb.data.Mouvement;
import projet.ejb.data.Parent;

@Mapper(componentModel = "cdi")
public interface IMapperEjb {

	static final IMapperEjb INSTANCE = Mappers.getMapper(IMapperEjb.class);

	// Compte

	Compte map(DtoCompte source);

	DtoCompte map(Compte source);

	// Parent

	Parent map(DtoParent source);

	DtoParent map(Parent source);

	// Enfant

	Enfant map(DtoEnfant source);

	DtoEnfant map(Enfant source);

	// Classe

	Classe map(DtoClasse source);

	DtoClasse map(Classe source);

	// Creneau

	Creneau map(DtoCreneau source);

	DtoCreneau map(Creneau source);

	// Mouvement

	Mouvement map(DtoMouvement source);

	DtoMouvement map(Mouvement source);
}
 