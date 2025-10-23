package ma.projet.dao;

import ma.projet.classes.Employee;
import ma.projet.classes.Tache;
import ma.projet.classes.Project;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class EmployeDaoImpl implements EmployeDao {

    @Autowired
    private SessionFactory sessionFactory;

    // Méthode utilitaire pour obtenir la session courante
    protected Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public Employee create(Employee employee) {
        getCurrentSession().save(employee);
        return employee;
    }

    @Override
    public Employee update(Employee employee) {
        getCurrentSession().update(employee);
        return employee;
    }

    @Override
    public void delete(Employee employee) {
        getCurrentSession().delete(employee);
    }

    @Override
    public Employee findById(int id) {
        return getCurrentSession().get(Employee.class, id);
    }

    @Override
    public List<Employee> findAll() {
        return getCurrentSession()
                .createQuery("FROM Employee", Employee.class)
                .getResultList();
    }

    @Override
    public List<Tache> getTachesRealiseesParEmploye(int employeId) {
        Query<Tache> query = getCurrentSession().createQuery(
                "SELECT et.tache FROM EmployeeTache et WHERE et.employee.id = :employeId",
                Tache.class
        );
        query.setParameter("employeId", employeId);
        return query.getResultList();
    }

    @Override
    public List<Project> getProjetsGeresParEmploye(int employeId) {
        Query<Project> query = getCurrentSession().createQuery(
                "SELECT p FROM Project p WHERE p.chef.id = :employeId",
                Project.class
        );
        query.setParameter("employeId", employeId);
        return query.getResultList();
    }
}