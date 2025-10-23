package ma.projet.dao;

import ma.projet.classes.Employee;
import ma.projet.classes.Tache;
import ma.projet.classes.Project;
import java.util.List;

public interface EmployeDao extends IDao<Employee> {
    List<Tache> getTachesRealiseesParEmploye(int employeId);
    List<Project> getProjetsGeresParEmploye(int employeId);
}