package ma.projet;

import ma.projet.classes.*;
import ma.projet.service.*;

import java.text.SimpleDateFormat;

public class Test {
    public static void main(String[] args) throws Exception {
        // Initialisation des services
        CategorieService cs = new CategorieService();
        ProduitService ps = new ProduitService();
        CommandeService cms = new CommandeService();
        LigneCommandeService lcs = new LigneCommandeService();

        // Création d'une catégorie
        Categorie c1 = new Categorie("C01", "Ordinateurs");
        cs.create(c1);

        // Création de produits
        Produit p1 = new Produit("ES12", 120, c1);
        Produit p2 = new Produit("ZR85", 100, c1);
        Produit p3 = new Produit("EE85", 200, c1);
        ps.create(p1);
        ps.create(p2);
        ps.create(p3);

        // Création d'une commande
        Commande cmd = new Commande(new SimpleDateFormat("dd/MM/yyyy").parse("14/03/2013"));
        cms.create(cmd);

        // Création des lignes de commande (avec constructeur Commande, Produit, Quantité)
        lcs.create(new LigneCommandeProduit(7, p1, cmd));
        lcs.create(new LigneCommandeProduit(14, p2, cmd));
        lcs.create(new LigneCommandeProduit(5, p3, cmd));

        // Affichage des produits d'une commande
        System.out.println("Commande : " + cmd.getId() + " | Date : " + cmd.getDate());
        System.out.println("Référence\tPrix\tQuantité");

        for (Object[] obj : ps.getProduitsByCommande(cmd)) {
            System.out.println(obj[0] + "\t" + obj[1] + " DH\t" + obj[2]);
        }
    }
}
