package ma.projet.dao;

import ma.projet.classes.Project;
import ma.projet.classes.Tache;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class ProjetDaoImpl implements ProjetDao {

    @Autowired
    private SessionFactory sessionFactory;

    protected Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public Project create(Project project) {
        getCurrentSession().save(project);
        return project;
    }

    @Override
    public Project update(Project project) {
        getCurrentSession().update(project);
        return project;
    }

    @Override
    public void delete(Project project) {
        getCurrentSession().delete(project);
    }

    @Override
    public Project findById(int id) {
        return getCurrentSession().get(Project.class, id);
    }

    @Override
    public List<Project> findAll() {
        return getCurrentSession()
                .createQuery("FROM Project", Project.class)
                .getResultList();
    }

    @Override
    public List<Tache> getTachesPlanifieesPourProjet(int projetId) {
        Query<Tache> query = getCurrentSession().createQuery(
                "SELECT t FROM Tache t WHERE t.project.id = :projetId",
                Tache.class
        );
        query.setParameter("projetId", projetId);
        return query.getResultList();
    }

    @Override
    public List<Object[]> getTachesRealiseesAvecDatesReelles(int projetId) {
        Query<Object[]> query = getCurrentSession().createQuery(
                "SELECT t, et.dateDebutReelle, et.dateFinReelle " +
                        "FROM Tache t JOIN t.employeeTaches et " +
                        "WHERE t.project.id = :projetId",
                Object[].class
        );
        query.setParameter("projetId", projetId);
        return query.getResultList();
    }
}