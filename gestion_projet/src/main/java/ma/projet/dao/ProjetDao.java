package ma.projet.dao;

import ma.projet.classes.Project;
import ma.projet.classes.Tache;
import java.util.List;

public interface ProjetDao extends IDao<Project> {
    List<Tache> getTachesPlanifieesPourProjet(int projetId);
    List<Object[]> getTachesRealiseesAvecDatesReelles(int projetId);
}