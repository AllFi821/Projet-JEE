package projet.ejb.dao.jpa;

import static javax.ejb.TransactionAttributeType.MANDATORY;
import static javax.ejb.TransactionAttributeType.NOT_SUPPORTED;

import java.util.List;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import projet.ejb.dao.IDaoMouvement;
import projet.ejb.data.Mouvement;

@Stateless
@Local
@TransactionAttribute(MANDATORY)
public class DaoMouvement implements IDaoMouvement {

    @PersistenceContext
    private EntityManager em;

    @Override
    public int inserer(Mouvement mouvement) {
        em.persist(mouvement);
        em.flush();
        return mouvement.getId();
    }

    @Override
    public void modifier(Mouvement mouvement) {
        em.merge(mouvement);
    }

    @Override
    public void supprimer(int idMouvement) {
        em.remove(retrouver(idMouvement));
    }

    @Override
    @TransactionAttribute(NOT_SUPPORTED)
    public Mouvement retrouver(int idMouvement) {
        return em.find(Mouvement.class, idMouvement);
    }

    @Override
    @TransactionAttribute(NOT_SUPPORTED)
    public List<Mouvement> listerTout() {
        var jpql = "SELECT m FROM Mouvement m ORDER BY m.dateVersement DESC";
        return em.createQuery(jpql, Mouvement.class).getResultList();
    }

    @Override
    @TransactionAttribute(NOT_SUPPORTED)
    public List<Mouvement> listerParParent(int idParent) {
        var jpql = "SELECT m FROM Mouvement m WHERE m.parent.id = :idParent ORDER BY m.dateVersement DESC";
        return em.createQuery(jpql, Mouvement.class)
                 .setParameter("idParent", idParent)
                 .getResultList();
    }
}
