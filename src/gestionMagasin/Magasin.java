/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;

import java.util.ArrayList;

public class Magasin {

    // Attribut
    private ArrayList<Produit> produits;

    // Constructeur 
    public Magasin() {
        produits = new ArrayList<>();
    }

    // Getter 
    public ArrayList<Produit> getProduits() {
        return produits;
    }

    // Ajoute un produit au magasin
    public void ajouterProduit(Produit produit) {
        produits.add(produit);
    }

    // Affiche les produits disponibles 
    public void afficherProduitsDisponibles() {
        System.out.println("--- Produits disponibles ---");
        boolean auMoinsUn = false;
        for (Produit p : produits) {
            if (p.getQuantite() > 0) {
                p.afficherDetails();
                auMoinsUn = true;
            }
        }
        if (!auMoinsUn) {
            System.out.println("Aucun produit disponible.");
        }
    }

    // Cherche un produit par son nom.
    public Produit trouverProduitParNom(String nom) {
        for (Produit p : produits) {
            if (p.getNom().equalsIgnoreCase(nom)) {
                return p;
            }
        }
        return null;
    }
}
