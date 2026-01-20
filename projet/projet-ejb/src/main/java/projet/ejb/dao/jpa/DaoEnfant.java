package projet.ejb.dao.jpa;

import static javax.ejb.TransactionAttributeType.MANDATORY;
import static javax.ejb.TransactionAttributeType.NOT_SUPPORTED;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import projet.ejb.dao.IDaoEnfant;
import projet.ejb.data.Enfant;

@Stateless
@Local
@TransactionAttribute(MANDATORY)
public class DaoEnfant implements IDaoEnfant {

	@PersistenceContext
	private EntityManager em;

	@Override
	public int inserer(Enfant enfant) {
		em.persist(enfant);
		em.flush();
		return enfant.getId();
	}

	@Override
	public void modifier(Enfant enfant) {
		em.merge(enfant);
	}

	@Override
	public void supprimer(int idEnfant) {
		em.remove(retrouver(idEnfant));
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public Enfant retrouver(int idEnfant) {
		return em.find(Enfant.class, idEnfant);
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<Enfant> listerTout() {
		var jpql = "SELECT e FROM Enfant e ORDER BY e.nom, e.prenom";
		return em.createQuery(jpql, Enfant.class).getResultList();
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<Enfant> listerParParent(int idParent) {
		var jpql = "SELECT e FROM Enfant e WHERE e.parent.id = :idParent ORDER BY e.nom";
		return em.createQuery(jpql, Enfant.class).setParameter("idParent", idParent).getResultList();
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public int compterParCreneau(int idCreneau) {
		var jpql = "SELECT COUNT(e) FROM Enfant e WHERE e.creneau.id = :idCreneau";
		return em.createQuery(jpql, Long.class).setParameter("idCreneau", idCreneau).getSingleResult().intValue();
	}

}
