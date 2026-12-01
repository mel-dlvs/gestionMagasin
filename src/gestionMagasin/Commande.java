/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;

import java.util.ArrayList;

public class Commande {

    // Attributs 
    private int idCommande;
    private Client client;
    private ArrayList<Produit> produitsCommandes;
    private double total;

    private static int compteurCommandes = 0;

    // Constructeur 
    public Commande(Client client, Panier panier) {
        compteurCommandes++;
        this.idCommande = compteurCommandes;
        this.client = client;
        this.produitsCommandes = new ArrayList<>(panier.getProduits());
        this.total = panier.calculerTotal();
    }

    // Getters 
    public int getIdCommande() {
        return idCommande;
    }

    public Client getClient() {
        return client;
    }

    public ArrayList<Produit> getProduitsCommandes() {
        return produitsCommandes;
    }

    public double getTotal() {
        return total;
    }

    // Affichage 
    public void afficherDetailsCommande() {
        System.out.println("===== Commande n°" + idCommande + " =====");
        client.afficherDetails();
        System.out.println("Produits commandes :");
        for (Produit p : produitsCommandes) {
            System.out.println("- " + p.getNom() + " : " + p.getPrix() + " €");
        }
        System.out.println("Total : " + total + " €");
    }
}
