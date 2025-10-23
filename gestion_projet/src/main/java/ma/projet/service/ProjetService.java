package ma.projet.service;

import ma.projet.classes.Project;
import ma.projet.classes.Tache;
import ma.projet.dao.ProjetDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.List;

@Service
@Transactional
public class ProjetService {

    @Autowired
    private ProjetDao projetDao;

    public Project create(Project project) {
        return projetDao.create(project);
    }

    public Project update(Project project) {
        return projetDao.update(project);
    }

    public void delete(Project project) {
        projetDao.delete(project);
    }

    public Project findById(int id) {
        return projetDao.findById(id);
    }

    public List<Project> findAll() {
        return projetDao.findAll();
    }

    public List<Tache> getTachesPlanifieesPourProjet(int projetId) {
        return projetDao.getTachesPlanifieesPourProjet(projetId);
    }

    public void afficherTachesRealiseesAvecDatesReelles(int projetId) {
        List<Object[]> results = projetDao.getTachesRealiseesAvecDatesReelles(projetId);
        Project projet = projetDao.findById(projetId);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("Projet : " + projet.getId() +
                "\tNom : " + projet.getNom() +
                "\tDate début : " + sdf.format(projet.getDateDebut()));
        System.out.println("Liste des tâches:");
        System.out.println("Num\tNom\t\tDate Début Réelle\tDate Fin Réelle");

        for (Object[] result : results) {
            Tache tache = (Tache) result[0];
            java.util.Date dateDebutReelle = (java.util.Date) result[1];
            java.util.Date dateFinReelle = (java.util.Date) result[2];

            System.out.println(tache.getId() + "\t" +
                    tache.getNom() + "\t\t" +
                    sdf.format(dateDebutReelle) + "\t\t" +
                    sdf.format(dateFinReelle));
        }
    }
}