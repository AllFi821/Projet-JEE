package projet.ejb.dao.jpa;

import static javax.ejb.TransactionAttributeType.MANDATORY;
import static javax.ejb.TransactionAttributeType.NOT_SUPPORTED;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;

import projet.ejb.dao.IDaoParent;
import projet.ejb.data.Parent;

@Stateless
@Local
@TransactionAttribute(MANDATORY)
public class DaoParent implements IDaoParent {

	@PersistenceContext
	private EntityManager em;

	@Override
	public int inserer(Parent parent) {
		em.persist(parent);
		em.flush();
		return parent.getId();
	}

	@Override
	public void modifier(Parent parent) {
		em.merge(parent);
	}

	@Override
	public void supprimer(int idParent) {
		em.remove(retrouver(idParent));
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public Parent retrouver(int idParent) {
		return em.find(Parent.class, idParent);
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<Parent> listerTout() {
		var jpql = "SELECT p FROM Parent p ORDER BY p.nom, p.prenom";
		return em.createQuery(jpql, Parent.class).getResultList();
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public Parent retrouverParCompteId(Integer compteId) {
		try {
			var jpql = "SELECT p FROM Parent p WHERE p.compte.id = :compteId";
			var query = em.createQuery(jpql, Parent.class);
			query.setParameter("compteId", compteId);
			return query.getSingleResult();
		} catch (NoResultException e) {
			return null; // Aucun parent trouvé pour ce compte
		}
	}

}
