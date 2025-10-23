package ma.projet.classes;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "taches")
@NamedQueries({
        @NamedQuery(name = "Tache.findByPrixGreaterThan",
                query = "SELECT t FROM Tache t WHERE t.prix > :prix"),
        @NamedQuery(name = "Tache.findByProject",
                query = "SELECT t FROM Tache t WHERE t.project.id = :projectId")
})
public class Tache {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nom", length = 100, nullable = false)
    private String nom;

    @Temporal(TemporalType.DATE)
    @Column(name = "date_debut")
    private Date dateDebut;

    @Temporal(TemporalType.DATE)
    @Column(name = "date_fin")
    private Date dateFin;

    @Column(name = "prix")
    private double prix;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id")
    private Project project;

    @OneToMany(mappedBy = "tache", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<EmployeeTache> employeeTaches;

    // Constructeurs
    public Tache() {}

    public Tache(String nom, Date dateDebut, Date dateFin, double prix, Project project) {
        this.nom = nom;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.prix = prix;
        this.project = project;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public Date getDateDebut() { return dateDebut; }
    public void setDateDebut(Date dateDebut) { this.dateDebut = dateDebut; }

    public Date getDateFin() { return dateFin; }
    public void setDateFin(Date dateFin) { this.dateFin = dateFin; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    public Project getProject() { return project; }
    public void setProject(Project project) { this.project = project; }

    public List<EmployeeTache> getEmployeeTaches() { return employeeTaches; }
    public void setEmployeeTaches(List<EmployeeTache> employeeTaches) { this.employeeTaches = employeeTaches; }

    @Override
    public String toString() {
        return "Tache [id=" + id + ", nom=" + nom + ", dateDebut=" + dateDebut + ", dateFin=" + dateFin + ", prix=" + prix + "]";
    }
}