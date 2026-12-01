/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;

import java.util.ArrayList;

/**
 *
 * @author mell
 */
public class Panier {
    
    // Attribut 
    private ArrayList<Produit> produits;
 
    // Constructeur 
    public Panier() {
        produits = new ArrayList<>();
    }
 
    // Getter 
    public ArrayList<Produit> getProduits() {
        return produits;
    }
 
    // Ajoute un produit au panier
    public void ajouterProduit(Produit produit) {
        produits.add(produit);
        System.out.println(produit.getNom() + " ajoute au panier.");
    }
 
    // Supprime un produit du panier
    public void supprimerProduit(Produit produit) {
        if (produits.remove(produit)) {
            System.out.println(produit.getNom() + " retire du panier.");
        } else {
            System.out.println("Ce produit n'est pas dans le panier.");
        }
    }
 
    // Affiche les produits du panier
    public void afficherPanier() {
        if (produits.isEmpty()) {
            System.out.println("Le panier est vide.");
        } else {
            System.out.println("--- Contenu du panier ---");
            for (Produit p : produits) {
                System.out.println("- " + p.getNom() + " : " + p.getPrix() + " €");
            }
            System.out.println("Total : " + calculerTotal() + " €");
        }
    }
 
    // Calcule le montant total du panier
    public double calculerTotal() {
        double total = 0;
        for (Produit p : produits) {
            total = total + p.getPrix();
        }
        return total;
    }
 
    // Vide le panier
    public void viderPanier() {
        produits.clear();
    }
}
