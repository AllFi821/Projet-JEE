package projet.jsf.data.mapper;

import javax.annotation.processing.Generated;
import javax.enterprise.context.ApplicationScoped;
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

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-05-13T10:08:12+0200",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.100.v20220318-0906, environment: Java 17.0.12 (Eclipse Adoptium)"
)
@ApplicationScoped
public class IMapperImpl implements IMapper {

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
        if ( source.getId() != null ) {
            dtoCompte.setId( source.getId() );
        }
        dtoCompte.setMotDePasse( source.getMotDePasse() );
        dtoCompte.setPseudo( source.getPseudo() );

        return dtoCompte;
    }

    @Override
    public Compte duplicate(Compte source) {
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
    public Compte update(Compte target, Compte source) {
        if ( source == null ) {
            return target;
        }

        target.setEmail( source.getEmail() );
        target.setFlagAdmin( source.isFlagAdmin() );
        target.setId( source.getId() );
        target.setMotDePasse( source.getMotDePasse() );
        target.setPseudo( source.getPseudo() );

        return target;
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
        if ( source.getId() != null ) {
            dtoParent.setId( source.getId() );
        }
        dtoParent.setNom( source.getNom() );
        dtoParent.setPrenom( source.getPrenom() );
        dtoParent.setTelephone( source.getTelephone() );

        return dtoParent;
    }

    @Override
    public Parent duplicate(Parent source) {
        if ( source == null ) {
            return null;
        }

        Parent parent = new Parent();

        parent.setAdresseEmail( source.getAdresseEmail() );
        parent.setAdressePostale( source.getAdressePostale() );
        parent.setCompte( duplicate( source.getCompte() ) );
        parent.setId( source.getId() );
        parent.setMontantRestant( source.getMontantRestant() );
        parent.setNom( source.getNom() );
        parent.setPrenom( source.getPrenom() );
        parent.setTelephone( source.getTelephone() );

        return parent;
    }

    @Override
    public Parent update(Parent target, Parent source) {
        if ( source == null ) {
            return target;
        }

        target.setAdresseEmail( source.getAdresseEmail() );
        target.setAdressePostale( source.getAdressePostale() );
        if ( source.getCompte() != null ) {
            if ( target.getCompte() == null ) {
                target.setCompte( new Compte() );
            }
            update( target.getCompte(), source.getCompte() );
        }
        else {
            target.setCompte( null );
        }
        target.setId( source.getId() );
        target.setMontantRestant( source.getMontantRestant() );
        target.setNom( source.getNom() );
        target.setPrenom( source.getPrenom() );
        target.setTelephone( source.getTelephone() );

        return target;
    }

    @Override
    public Enfant map(DtoEnfant source) {
        if ( source == null ) {
            return null;
        }

        Enfant enfant = new Enfant();

        enfant.setDateNaissance( source.getDateNaissance() );
        enfant.setEtablissement( source.getEtablissement() );
        enfant.setId( source.getId() );
        enfant.setIdParent( source.getIdParent() );
        enfant.setModePaiement( source.getModePaiement() );
        enfant.setNiveau( source.getNiveau() );
        enfant.setNom( source.getNom() );
        enfant.setNombreVersements( source.getNombreVersements() );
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
        dtoEnfant.setIdParent( source.getIdParent() );
        dtoEnfant.setModePaiement( source.getModePaiement() );
        dtoEnfant.setNiveau( source.getNiveau() );
        dtoEnfant.setNom( source.getNom() );
        dtoEnfant.setNombreVersements( source.getNombreVersements() );
        dtoEnfant.setPrenom( source.getPrenom() );

        return dtoEnfant;
    }

    @Override
    public Enfant duplicate(Enfant source) {
        if ( source == null ) {
            return null;
        }

        Enfant enfant = new Enfant();

        enfant.setCreneau( duplicate( source.getCreneau() ) );
        enfant.setDateNaissance( source.getDateNaissance() );
        enfant.setEtablissement( source.getEtablissement() );
        enfant.setId( source.getId() );
        enfant.setIdParent( source.getIdParent() );
        enfant.setModePaiement( source.getModePaiement() );
        enfant.setNiveau( source.getNiveau() );
        enfant.setNom( source.getNom() );
        enfant.setNombreVersements( source.getNombreVersements() );
        enfant.setParent( duplicate( source.getParent() ) );
        enfant.setPrenom( source.getPrenom() );

        return enfant;
    }

    @Override
    public Enfant update(Enfant target, Enfant source) {
        if ( source == null ) {
            return target;
        }

        if ( source.getCreneau() != null ) {
            if ( target.getCreneau() == null ) {
                target.setCreneau( new Creneau() );
            }
            update( target.getCreneau(), source.getCreneau() );
        }
        else {
            target.setCreneau( null );
        }
        target.setDateNaissance( source.getDateNaissance() );
        target.setEtablissement( source.getEtablissement() );
        target.setId( source.getId() );
        target.setIdParent( source.getIdParent() );
        target.setModePaiement( source.getModePaiement() );
        target.setNiveau( source.getNiveau() );
        target.setNom( source.getNom() );
        target.setNombreVersements( source.getNombreVersements() );
        if ( source.getParent() != null ) {
            if ( target.getParent() == null ) {
                target.setParent( new Parent() );
            }
            update( target.getParent(), source.getParent() );
        }
        else {
            target.setParent( null );
        }
        target.setPrenom( source.getPrenom() );

        return target;
    }

    @Override
    public Classe map(DtoClasse source) {
        if ( source == null ) {
            return null;
        }

        Classe classe = new Classe();

        classe.setCapacite( source.getCapacite() );
        classe.setId( source.getId() );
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
    public Classe duplicate(Classe source) {
        if ( source == null ) {
            return null;
        }

        Classe classe = new Classe();

        classe.setCapacite( source.getCapacite() );
        classe.setId( source.getId() );
        classe.setNiveau( source.getNiveau() );

        return classe;
    }

    @Override
    public Classe update(Classe target, Classe source) {
        if ( source == null ) {
            return target;
        }

        target.setCapacite( source.getCapacite() );
        target.setId( source.getId() );
        target.setNiveau( source.getNiveau() );

        return target;
    }

    @Override
    public Creneau map(DtoCreneau source) {
        if ( source == null ) {
            return null;
        }

        Creneau creneau = new Creneau();

        creneau.setClasse( map( source.getClasse() ) );
        creneau.setId( source.getId() );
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
    public Creneau duplicate(Creneau source) {
        if ( source == null ) {
            return null;
        }

        Creneau creneau = new Creneau();

        creneau.setClasse( duplicate( source.getClasse() ) );
        creneau.setId( source.getId() );
        creneau.setJour( source.getJour() );
        creneau.setPlageHoraire( source.getPlageHoraire() );

        return creneau;
    }

    @Override
    public Creneau update(Creneau target, Creneau source) {
        if ( source == null ) {
            return target;
        }

        if ( source.getClasse() != null ) {
            if ( target.getClasse() == null ) {
                target.setClasse( new Classe() );
            }
            update( target.getClasse(), source.getClasse() );
        }
        else {
            target.setClasse( null );
        }
        target.setId( source.getId() );
        target.setJour( source.getJour() );
        target.setPlageHoraire( source.getPlageHoraire() );

        return target;
    }

    @Override
    public Mouvement map(DtoMouvement source) {
        if ( source == null ) {
            return null;
        }

        Mouvement mouvement = new Mouvement();

        mouvement.setDateVersement( source.getDateVersement() );
        mouvement.setId( source.getId() );
        mouvement.setIdParent( source.getIdParent() );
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
        dtoMouvement.setIdParent( source.getIdParent() );
        dtoMouvement.setMontant( source.getMontant() );

        return dtoMouvement;
    }

    @Override
    public Mouvement duplicate(Mouvement source) {
        if ( source == null ) {
            return null;
        }

        Mouvement mouvement = new Mouvement();

        mouvement.setDateVersement( source.getDateVersement() );
        mouvement.setEnfant( duplicate( source.getEnfant() ) );
        mouvement.setId( source.getId() );
        mouvement.setIdParent( source.getIdParent() );
        mouvement.setMontant( source.getMontant() );
        mouvement.setParent( duplicate( source.getParent() ) );

        return mouvement;
    }

    @Override
    public Mouvement update(Mouvement target, Mouvement source) {
        if ( source == null ) {
            return target;
        }

        target.setDateVersement( source.getDateVersement() );
        if ( source.getEnfant() != null ) {
            if ( target.getEnfant() == null ) {
                target.setEnfant( new Enfant() );
            }
            update( target.getEnfant(), source.getEnfant() );
        }
        else {
            target.setEnfant( null );
        }
        target.setId( source.getId() );
        target.setIdParent( source.getIdParent() );
        target.setMontant( source.getMontant() );
        if ( source.getParent() != null ) {
            if ( target.getParent() == null ) {
                target.setParent( new Parent() );
            }
            update( target.getParent(), source.getParent() );
        }
        else {
            target.setParent( null );
        }

        return target;
    }
}
