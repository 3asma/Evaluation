package ma.projet.dao;

import ma.projet.classes.EmployeeTache;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class EmployeTacheDaoImpl implements EmployeTacheDao {

    @Autowired
    private SessionFactory sessionFactory;

    protected Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public EmployeeTache create(EmployeeTache employeeTache) {
        getCurrentSession().save(employeeTache);
        return employeeTache;
    }

    @Override
    public EmployeeTache update(EmployeeTache employeeTache) {
        getCurrentSession().update(employeeTache);
        return employeeTache;
    }

    @Override
    public void delete(EmployeeTache employeeTache) {
        getCurrentSession().delete(employeeTache);
    }

    @Override
    public EmployeeTache findById(int id) {
        return getCurrentSession().get(EmployeeTache.class, id);
    }

    @Override
    public List<EmployeeTache> findAll() {
        return getCurrentSession()
                .createQuery("FROM EmployeeTache", EmployeeTache.class)
                .getResultList();
    }
}