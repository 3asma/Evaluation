package ma.projet.service;

import ma.projet.classes.Employee;
import ma.projet.classes.Tache;
import ma.projet.classes.Project;
import ma.projet.dao.EmployeDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EmployeService {

    @Autowired
    private EmployeDao employeDao;

    public Employee create(Employee employee) {
        return employeDao.create(employee);
    }

    public Employee update(Employee employee) {
        return employeDao.update(employee);
    }

    public void delete(Employee employee) {
        employeDao.delete(employee);
    }

    public Employee findById(int id) {
        return employeDao.findById(id);
    }

    public List<Employee> findAll() {
        return employeDao.findAll();
    }

    public List<Tache> getTachesRealiseesParEmploye(int employeId) {
        return employeDao.getTachesRealiseesParEmploye(employeId);
    }

    public List<Project> getProjetsGeresParEmploye(int employeId) {
        return employeDao.getProjetsGeresParEmploye(employeId);
    }
}