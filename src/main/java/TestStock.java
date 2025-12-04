package com.s4m.poo.utils;

import com.s4m.poo.basics.Ordinateur;
import com.s4m.poo.test.Stock;

//Classe principale pour tester les fonctionnalités
public class TestStock {
    public static void main(String[] args) {

        // Créer un stock
        Stock stock = new Stock(5);

        // Créer plusieurs d'ordinateurs
        Ordinateur o1 = new Ordinateur("HP", "Pavilion", "Intel i5", 8, 512);
        Ordinateur o2 = new Ordinateur("Dell", "Inspiron", "Intel i7", 16, 1000);
        Ordinateur o3 = new Ordinateur("Asus", "TUF Gaming", "Ryzen 5", 16, 512);

        // Ajout des ordinateurs dans le stock
        stock.ajouterOrdinateur(o1);
        stock.ajouterOrdinateur(o2);
        stock.ajouterOrdinateur(o3);

        // Afficher un stock
        stock.afficherStock();

        // Rechercher un ordinateur
        System.out.println("\n Recherche d’un ordinateur Dell Inspiron :");
        Ordinateur recherche = stock.rechercherOrdinateur("Dell", "Inspiron");
        if (recherche != null) {
            recherche.afficherInfos();
        } else {
            System.out.println("Ordinateur non trouvé !");
        }

        // Supprimer un ordinateur
        System.out.println("\n Suppression d’un ordinateur HP Pavilion :");
        stock.supprimerOrdinateur("HP", "Pavilion");

        // Afficher le stock mis à jour
        System.out.println("\n Stock après suppression :");
        stock.afficherStock();
    }
}
