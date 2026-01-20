package projet.ejb.dao.jpa;

import static javax.ejb.TransactionAttributeType.MANDATORY;
import static javax.ejb.TransactionAttributeType.NOT_SUPPORTED;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import projet.ejb.dao.IDaoClasse;
import projet.ejb.data.Classe;

@Stateless
@Local
@TransactionAttribute(MANDATORY)
public class DaoClasse implements IDaoClasse {

	@PersistenceContext
	private EntityManager em;

	@Override
	public int inserer(Classe classe) {
		em.persist(classe);
		em.flush();
		return classe.getId();
	}

	@Override
	public void modifier(Classe classe) {
		em.merge(classe);
	}

	@Override
	public void supprimer(int idClasse) {
		em.remove(retrouver(idClasse));
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public Classe retrouver(int idClasse) {
		return em.find(Classe.class, idClasse);
	}

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
	public List<Classe> listerTout() {
		var jpql = "SELECT c FROM Classe c ORDER BY c.niveau DESC";
		return em.createQuery(jpql, Classe.class).getResultList();
	}
}
