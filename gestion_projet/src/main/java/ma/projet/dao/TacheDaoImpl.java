package ma.projet.dao;

import ma.projet.classes.Tache;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Repository
@Transactional
public class TacheDaoImpl implements TacheDao {

    @Autowired
    private SessionFactory sessionFactory;

    protected Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public Tache create(Tache tache) {
        getCurrentSession().save(tache);
        return tache;
    }

    @Override
    public Tache update(Tache tache) {
        getCurrentSession().update(tache);
        return tache;
    }

    @Override
    public void delete(Tache tache) {
        getCurrentSession().delete(tache);
    }

    @Override
    public Tache findById(int id) {
        return getCurrentSession().get(Tache.class, id);
    }

    @Override
    public List<Tache> findAll() {
        return getCurrentSession()
                .createQuery("FROM Tache", Tache.class)
                .getResultList();
    }

    @Override
    public List<Tache> getTachesPrixSuperieurA1000() {
        Query<Tache> query = getCurrentSession()
                .createNamedQuery("Tache.findByPrixGreaterThan", Tache.class);
        query.setParameter("prix", 1000.0);
        return query.getResultList();
    }

    @Override
    public List<Tache> getTachesRealiseesEntreDates(Date dateDebut, Date dateFin) {
        Query<Tache> query = getCurrentSession().createQuery(
                "SELECT DISTINCT et.tache FROM EmployeeTache et " +
                        "WHERE et.dateDebutReelle BETWEEN :dateDebut AND :dateFin " +
                        "OR et.dateFinReelle BETWEEN :dateDebut AND :dateFin",
                Tache.class
        );
        query.setParameter("dateDebut", dateDebut);
        query.setParameter("dateFin", dateFin);
        return query.getResultList();
    }
}