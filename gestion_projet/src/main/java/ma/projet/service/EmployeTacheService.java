package ma.projet.service;

import ma.projet.classes.EmployeeTache;
import ma.projet.dao.EmployeTacheDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EmployeTacheService {

    @Autowired
    private EmployeTacheDao employeTacheDao;

    public EmployeeTache create(EmployeeTache employeeTache) {
        return employeTacheDao.create(employeeTache);
    }

    public EmployeeTache update(EmployeeTache employeeTache) {
        return employeTacheDao.update(employeeTache);
    }

    public void delete(EmployeeTache employeeTache) {
        employeTacheDao.delete(employeeTache);
    }

    public EmployeeTache findById(int id) {
        return employeTacheDao.findById(id);
    }

    public List<EmployeeTache> findAll() {
        return employeTacheDao.findAll();
    }
}