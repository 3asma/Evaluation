package ma.projet.service;

import ma.projet.classes.*;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ProduitService implements IDao<Produit> {

    @Override
    public boolean create(Produit o) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Produit o) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Produit o) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.remove(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Produit getById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Produit.class, id);
        }
    }

    @Override
    public List<Produit> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Produit", Produit.class).list();
        }
    }

    // 🔹 Produits par catégorie
    public List<Produit> getProduitsByCategorie(Categorie c) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Produit> query = session.createQuery("from Produit where categorie = :cat", Produit.class);
            query.setParameter("cat", c);
            return query.list();
        }
    }

    // 🔹 Produits commandés entre deux dates
    public List<Produit> getProduitsCommandesEntre(Date d1, Date d2) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Produit> query = session.createQuery(
                    "select distinct l.produit from LigneCommandeProduit l where l.commande.date between :d1 and :d2",
                    Produit.class
            );
            query.setParameter("d1", d1);
            query.setParameter("d2", d2);
            return query.list();
        }
    }

    // 🔹 Produits d'une commande donnée
    public List<Object[]> getProduitsByCommande(Commande c) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                    "select p.reference, p.prix, l.quantite from LigneCommandeProduit l join l.produit p where l.commande = :cmd",
                    Object[].class
            );
            query.setParameter("cmd", c);
            return query.list();
        }
    }

    // 🔹 Produits dont le prix > 100 (requête nommée)
    public List<Produit> getProduitsPrixSup100() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Produit> query = session.createNamedQuery("Produit.findByPrixSup100", Produit.class);
            return query.list();
        }
    }
}
