package ma.projet.service;

import ma.projet.classes.Tache;
import ma.projet.dao.TacheDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class TacheService {

    @Autowired
    private TacheDao tacheDao;

    public Tache create(Tache tache) {
        return tacheDao.create(tache);
    }

    public Tache update(Tache tache) {
        return tacheDao.update(tache);
    }

    public void delete(Tache tache) {
        tacheDao.delete(tache);
    }

    public Tache findById(int id) {
        return tacheDao.findById(id);
    }

    public List<Tache> findAll() {
        return tacheDao.findAll();
    }

    public List<Tache> getTachesPrixSuperieurA1000() {
        return tacheDao.getTachesPrixSuperieurA1000();
    }

    public List<Tache> getTachesRealiseesEntreDates(Date dateDebut, Date dateFin) {
        return tacheDao.getTachesRealiseesEntreDates(dateDebut, dateFin);
    }
}