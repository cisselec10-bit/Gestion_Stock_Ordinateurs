package com.s4m.poo.test;

import com.s4m.poo.basics.Ordinateur;

//Classe de stock d'ordinateurs
public class Stock {

    // Les propriétes
    private Ordinateur[] ordinateurs;
    private int nbOrdinateurs;

    // Les Constructeurs
    public Stock(int capacite) {
        ordinateurs = new Ordinateur[capacite];
        nbOrdinateurs = 0;
    }

    // Ajout d'ordinateur
    public void ajouterOrdinateur(Ordinateur o) {
        if (nbOrdinateurs < ordinateurs.length) {
            ordinateurs[nbOrdinateurs] = o;
            nbOrdinateurs++;
            System.out.println(" Ordinateur ajouté avec succès !");
        } else {
            System.out.println(" Stock plein : impossible d’ajouter un nouvel ordinateur.");
        }
    }

    // Afficher le stock
    public void afficherStock() {
        if (nbOrdinateurs == 0) {
            System.out.println(" Le stock est vide.");
        } else {
            System.out.println(" Liste des ordinateurs en stock :");
            for (int i = 0; i < nbOrdinateurs; i++) {
                ordinateurs[i].afficherInfos();
            }
        }
    }

    // Rechercher un ordinateur
    public Ordinateur rechercherOrdinateur(String marque, String modele) {
        for (int i = 0; i < nbOrdinateurs; i++) {
            if (ordinateurs[i].getMarque().equalsIgnoreCase(marque)
                    && ordinateurs[i].getModele().equalsIgnoreCase(modele)) {
                return ordinateurs[i];
            }
        }
        return null;
    }

    // Supprimer un ordinateur
    public void supprimerOrdinateur(String marque, String modele) {
        for (int i = 0; i < nbOrdinateurs; i++) {
            if (ordinateurs[i].getMarque().equalsIgnoreCase(marque)
                    && ordinateurs[i].getModele().equalsIgnoreCase(modele)) {

                // Décaler du reste du tableau vers la gauche
                for (int j = i; j < nbOrdinateurs - 1; j++) {
                    ordinateurs[j] = ordinateurs[j + 1];
                }

                ordinateurs[nbOrdinateurs - 1] = null; // dernière case vide
                nbOrdinateurs--;
                System.out.println(" Ordinateur supprimé avec succès !");
                return;
            }
        }
        System.out.println(" Aucun ordinateur trouvé avec cette marque et ce modèle.");
    }
}
