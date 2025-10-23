package ma.projet.test;

import ma.projet.classes.*;
import ma.projet.service.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestApplication {
    public static void main(String[] args) {
        // Utiliser le fichier applicationContext.xml existant
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // Récupération des services
        EmployeService employeService = context.getBean(EmployeService.class);
        ProjetService projetService = context.getBean(ProjetService.class);
        TacheService tacheService = context.getBean(TacheService.class);
        EmployeTacheService employeTacheService = context.getBean(EmployeTacheService.class);

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            System.out.println("=== CRÉATION DES DONNÉES ===");

            // Création des employés
            Employee chef1 = new Employee("ALAOUI", "Mohamed", "0612345678");
            Employee chef2 = new Employee("SAIDI", "Fatima", "0623456789");
            Employee emp1 = new Employee("BENNANI", "Karim", "0634567890");
            Employee emp2 = new Employee("CHAFIK", "Amina", "0645678901");

            employeService.create(chef1);
            employeService.create(chef2);
            employeService.create(emp1);
            employeService.create(emp2);

            System.out.println("Employés créés avec succès!");

            // Création des projets
            Project projet1 = new Project("Gestion de stock", sdf.parse("14/01/2013"), sdf.parse("30/06/2013"), chef1);
            Project projet2 = new Project("Site E-commerce", sdf.parse("01/02/2013"), sdf.parse("31/07/2013"), chef2);

            projetService.create(projet1);
            projetService.create(projet2);

            System.out.println("Projets créés avec succès!");

            // Création des tâches
            Tache tache1 = new Tache("Analyse", sdf.parse("01/02/2013"), sdf.parse("28/02/2013"), 1500, projet1);
            Tache tache2 = new Tache("Conception", sdf.parse("01/03/2013"), sdf.parse("31/03/2013"), 2000, projet1);
            Tache tache3 = new Tache("Développement", sdf.parse("01/04/2013"), sdf.parse("30/04/2013"), 3500, projet1);
            Tache tache4 = new Tache("Analyse", sdf.parse("15/02/2013"), sdf.parse("15/03/2013"), 800, projet2);

            tacheService.create(tache1);
            tacheService.create(tache2);
            tacheService.create(tache3);
            tacheService.create(tache4);

            System.out.println("Tâches créées avec succès!");

            // Création des affectations employé-tâche
            EmployeeTache et1 = new EmployeeTache(sdf.parse("10/02/2013"), sdf.parse("20/02/2013"), emp1, tache1);
            EmployeeTache et2 = new EmployeeTache(sdf.parse("10/03/2013"), sdf.parse("15/03/2013"), emp2, tache2);
            EmployeeTache et3 = new EmployeeTache(sdf.parse("10/04/2013"), sdf.parse("25/04/2013"), emp1, tache3);

            employeTacheService.create(et1);
            employeTacheService.create(et2);
            employeTacheService.create(et3);

            System.out.println("Affectations employé-tâche créées avec succès!\n");

            // =================================================================
            // TESTS DES FONCTIONNALITÉS DEMANDÉES
            // =================================================================

            System.out.println("=== TEST 1: Tâches réalisées par un employé (Karim BENNANI) ===");
            List<Tache> tachesEmp1 = employeService.getTachesRealiseesParEmploye(emp1.getId());
            System.out.println("Tâches réalisées par " + emp1.getPrenom() + " " + emp1.getNom() + ":");
            for (Tache t : tachesEmp1) {
                System.out.println("  - " + t.getNom() + " (Projet: " + t.getProject().getNom() + ")");
            }

            System.out.println("\n=== TEST 2: Projets gérés par un employé (Mohamed ALAOUI) ===");
            List<Project> projetsChef1 = employeService.getProjetsGeresParEmploye(chef1.getId());
            System.out.println("Projets gérés par " + chef1.getPrenom() + " " + chef1.getNom() + ":");
            for (Project p : projetsChef1) {
                System.out.println("  - " + p.getNom());
            }

            System.out.println("\n=== TEST 3: Tâches planifiées pour un projet (Gestion de stock) ===");
            List<Tache> tachesProjet1 = projetService.getTachesPlanifieesPourProjet(projet1.getId());
            System.out.println("Tâches planifiées pour le projet '" + projet1.getNom() + "':");
            for (Tache t : tachesProjet1) {
                System.out.println("  - " + t.getNom() + " (Prix: " + t.getPrix() + " DH)");
            }

            System.out.println("\n=== TEST 4: Tâches réalisées avec dates réelles (Format demandé) ===");
            projetService.afficherTachesRealiseesAvecDatesReelles(projet1.getId());

            System.out.println("\n=== TEST 5: Tâches avec prix > 1000 DH (Requête nommée) ===");
            List<Tache> tachesChere = tacheService.getTachesPrixSuperieurA1000();
            System.out.println("Tâches avec prix supérieur à 1000 DH:");
            for (Tache t : tachesChere) {
                System.out.println("  - " + t.getNom() + " (Projet: " + t.getProject().getNom() + ", Prix: " + t.getPrix() + " DH)");
            }

            System.out.println("\n=== TEST 6: Tâches réalisées entre deux dates (01/03/2013 - 31/03/2013) ===");
            Date dateDebut = sdf.parse("01/03/2013");
            Date dateFin = sdf.parse("31/03/2013");
            List<Tache> tachesPeriode = tacheService.getTachesRealiseesEntreDates(dateDebut, dateFin);
            System.out.println("Tâches réalisées entre " + sdf.format(dateDebut) + " et " + sdf.format(dateFin) + ":");
            for (Tache t : tachesPeriode) {
                System.out.println("  - " + t.getNom() + " (Projet: " + t.getProject().getNom() + ")");
            }

            System.out.println("\n=== TESTS TERMINÉS AVEC SUCCÈS ===");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Fermeture propre du contexte Spring
            ((ClassPathXmlApplicationContext) context).close();
        }
    }
}