package ma.projet.dao;

import ma.projet.classes.Tache;
import java.util.Date;
import java.util.List;

public interface TacheDao extends IDao<Tache> {
    List<Tache> getTachesPrixSuperieurA1000();
    List<Tache> getTachesRealiseesEntreDates(Date dateDebut, Date dateFin);
}