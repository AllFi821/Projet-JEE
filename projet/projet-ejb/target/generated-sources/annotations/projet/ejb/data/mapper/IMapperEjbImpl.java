package projet.ejb.data.mapper;

import javax.annotation.processing.Generated;
import javax.enterprise.context.ApplicationScoped;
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

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-05-11T23:09:02+0200",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.100.v20220318-0906, environment: Java 17.0.12 (Eclipse Adoptium)"
)
@ApplicationScoped
public class IMapperEjbImpl implements IMapperEjb {

    @Override
    public Compte map(DtoCompte source) {
        if ( source == null ) {
            return null;
        }

        Compte compte = new Compte();

        compte.setEmail( source.getEmail() );
        compte.setFlagAdmin( source.isFlagAdmin() );
        compte.setId( source.getId() );
        compte.setMotDePasse( source.getMotDePasse() );
        compte.setPseudo( source.getPseudo() );

        return compte;
    }

    @Override
    public DtoCompte map(Compte source) {
        if ( source == null ) {
            return null;
        }

        DtoCompte dtoCompte = new DtoCompte();

        dtoCompte.setEmail( source.getEmail() );
        dtoCompte.setFlagAdmin( source.isFlagAdmin() );
        dtoCompte.setId( source.getId() );
        dtoCompte.setMotDePasse( source.getMotDePasse() );
        dtoCompte.setPseudo( source.getPseudo() );

        return dtoCompte;
    }

    @Override
    public Parent map(DtoParent source) {
        if ( source == null ) {
            return null;
        }

        Parent parent = new Parent();

        parent.setAdresseEmail( source.getAdresseEmail() );
        parent.setAdressePostale( source.getAdressePostale() );
        parent.setCompte( map( source.getCompte() ) );
        parent.setId( source.getId() );
        parent.setNom( source.getNom() );
        parent.setPrenom( source.getPrenom() );
        parent.setTelephone( source.getTelephone() );

        return parent;
    }

    @Override
    public DtoParent map(Parent source) {
        if ( source == null ) {
            return null;
        }

        DtoParent dtoParent = new DtoParent();

        dtoParent.setAdresseEmail( source.getAdresseEmail() );
        dtoParent.setAdressePostale( source.getAdressePostale() );
        dtoParent.setCompte( map( source.getCompte() ) );
        dtoParent.setId( source.getId() );
        dtoParent.setNom( source.getNom() );
        dtoParent.setPrenom( source.getPrenom() );
        dtoParent.setTelephone( source.getTelephone() );

        return dtoParent;
    }

    @Override
    public Enfant map(DtoEnfant source) {
        if ( source == null ) {
            return null;
        }

        Enfant enfant = new Enfant();

        enfant.setDateNaissance( source.getDateNaissance() );
        enfant.setEtablissement( source.getEtablissement() );
        if ( source.getId() != null ) {
            enfant.setId( source.getId() );
        }
        enfant.setModePaiement( source.getModePaiement() );
        enfant.setNiveau( source.getNiveau() );
        enfant.setNom( source.getNom() );
        enfant.setPrenom( source.getPrenom() );

        return enfant;
    }

    @Override
    public DtoEnfant map(Enfant source) {
        if ( source == null ) {
            return null;
        }

        DtoEnfant dtoEnfant = new DtoEnfant();

        dtoEnfant.setDateNaissance( source.getDateNaissance() );
        dtoEnfant.setEtablissement( source.getEtablissement() );
        dtoEnfant.setId( source.getId() );
        dtoEnfant.setModePaiement( source.getModePaiement() );
        dtoEnfant.setNiveau( source.getNiveau() );
        dtoEnfant.setNom( source.getNom() );
        dtoEnfant.setPrenom( source.getPrenom() );

        return dtoEnfant;
    }

    @Override
    public Classe map(DtoClasse source) {
        if ( source == null ) {
            return null;
        }

        Classe classe = new Classe();

        classe.setCapacite( source.getCapacite() );
        if ( source.getId() != null ) {
            classe.setId( source.getId() );
        }
        classe.setNiveau( source.getNiveau() );

        return classe;
    }

    @Override
    public DtoClasse map(Classe source) {
        if ( source == null ) {
            return null;
        }

        DtoClasse dtoClasse = new DtoClasse();

        dtoClasse.setCapacite( source.getCapacite() );
        dtoClasse.setId( source.getId() );
        dtoClasse.setNiveau( source.getNiveau() );

        return dtoClasse;
    }

    @Override
    public Creneau map(DtoCreneau source) {
        if ( source == null ) {
            return null;
        }

        Creneau creneau = new Creneau();

        creneau.setClasse( map( source.getClasse() ) );
        if ( source.getId() != null ) {
            creneau.setId( source.getId() );
        }
        creneau.setJour( source.getJour() );
        creneau.setPlageHoraire( source.getPlageHoraire() );

        return creneau;
    }

    @Override
    public DtoCreneau map(Creneau source) {
        if ( source == null ) {
            return null;
        }

        DtoCreneau dtoCreneau = new DtoCreneau();

        dtoCreneau.setClasse( map( source.getClasse() ) );
        dtoCreneau.setId( source.getId() );
        dtoCreneau.setJour( source.getJour() );
        dtoCreneau.setPlageHoraire( source.getPlageHoraire() );

        return dtoCreneau;
    }

    @Override
    public Mouvement map(DtoMouvement source) {
        if ( source == null ) {
            return null;
        }

        Mouvement mouvement = new Mouvement();

        mouvement.setDateVersement( source.getDateVersement() );
        if ( source.getId() != null ) {
            mouvement.setId( source.getId() );
        }
        mouvement.setMontant( source.getMontant() );

        return mouvement;
    }

    @Override
    public DtoMouvement map(Mouvement source) {
        if ( source == null ) {
            return null;
        }

        DtoMouvement dtoMouvement = new DtoMouvement();

        dtoMouvement.setDateVersement( source.getDateVersement() );
        dtoMouvement.setId( source.getId() );
        dtoMouvement.setMontant( source.getMontant() );

        return dtoMouvement;
    }
}
