package projet.ejb.dao;

import java.util.List;
import projet.ejb.data.Classe;

public interface IDaoClasse {

    int inserer(Classe classe);

    void modifier(Classe classe);

    void supprimer(int idClasse);

    Classe retrouver(int idClasse);

    List<Classe> listerTout();
}
