package projet.ejb.dao.jpa;

import static javax.ejb.TransactionAttributeType.MANDATORY;
import static javax.ejb.TransactionAttributeType.NOT_SUPPORTED;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import projet.ejb.dao.IDaoCreneau;
import projet.ejb.data.Creneau;

@Stateless
@Local
@TransactionAttribute(MANDATORY)
public class DaoCreneau implements IDaoCreneau {

	@PersistenceContext
	private EntityManager em;

	@Override
	public int inserer(Creneau creneau) {
		em.persist(creneau);
		em.flush();
		return creneau.getId();
	}

	@Override
	public void modifier(Creneau creneau) {
		try {
			System.out.println(">>> merge id=" + creneau.getId());
			System.out
					.println(">>> classe ID = " + (creneau.getClasse() != null ? creneau.getClasse().getId() : "null"));
			System.out.println(">>> classe est instance de "
					+ (creneau.getClasse() != null ? creneau.getClasse().getClass().getName() : "null"));
			em.merge(creneau);
		} catch (Exception e) {
			System.err.println(">>> ERREUR dans DaoCreneau.modifier : " + e.getMessage());
			e.printStackTrace();
		}
	}

	@Override
	public void supprimer(int idCreneau) {
		em.remove(retrouver(idCreneau));
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public Creneau retrouver(int idCreneau) {
		return em.find(Creneau.class, idCreneau);
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<Creneau> listerTout() {
		String jpql = "SELECT c FROM Creneau c JOIN FETCH c.classe ORDER BY c.jour, c.plageHoraire DESC";
		return em.createQuery(jpql, Creneau.class).getResultList();
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<Creneau> listerParClasse(int idClasse) {
		var jpql = "SELECT c FROM Creneau c WHERE c.classe.id = :idClasse ORDER BY c.plageHoraire";
		return em.createQuery(jpql, Creneau.class).setParameter("idClasse", idClasse).getResultList();
	}

	@TransactionAttribute(NOT_SUPPORTED)
	public List<Creneau> listerDisponibles() {
		String jpql = "SELECT c FROM Creneau c WHERE c NOT IN (SELECT e.creneau FROM Enfant e WHERE e.creneau IS NOT NULL)";
		return em.createQuery(jpql, Creneau.class).getResultList();
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public boolean existePourClasse(Integer idClasse) {
		String jpql = "SELECT COUNT(c) FROM Creneau c WHERE c.classe.id = :idClasse";
		Long count = em.createQuery(jpql, Long.class).setParameter("idClasse", idClasse).getSingleResult();
		return count > 0;
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<Creneau> listerParNiveau(String niveau) {
		String jpql = "SELECT c FROM Creneau c WHERE c.classe.niveau = :niveau";
		return em.createQuery(jpql, Creneau.class).setParameter("niveau", niveau).getResultList();
	}

}
