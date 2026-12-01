/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Creation du magasin et de ses produits 
        Magasin magasin = new Magasin();
        magasin.ajouterProduit(new Produit(1, "Clavier", 29.99, 10));
        magasin.ajouterProduit(new Produit(2, "Souris", 15.50, 5));
        magasin.ajouterProduit(new Produit(3, "Ecran", 149.90, 3));
        magasin.ajouterProduit(new Produit(4, "Casque", 39.00, 0));   // en rupture de stock

        // Creation du client et de son panier 
        Client client = new Client(1, "Alice", "alice@mail.com");
        Panier panier = new Panier();

        Scanner sc = new Scanner(System.in);
        int choix;

        System.out.println("Bienvenue " + client.getNom() + " !");

        // Menu : on recommence tant que le client ne choisit pas 5 
        do {
            System.out.println();
            System.out.println("--- Menu Magasin ---");
            System.out.println("1. Afficher les produits disponibles");
            System.out.println("2. Ajouter un produit au panier");
            System.out.println("3. Afficher le panier");
            System.out.println("4. Passer la commande");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");

            choix = sc.nextInt();
            sc.nextLine();  

            switch (choix) {
                case 1 -> magasin.afficherProduitsDisponibles();

                case 2 -> {
                    System.out.print("Nom du produit : ");
                    String nom = sc.nextLine();
                    Produit p = magasin.trouverProduitParNom(nom);

                    if (p == null) {
                        System.out.println("Produit introuvable.");
                    } else if (p.getQuantite() == 0) {
                        System.out.println("Desole, " + p.getNom() + " est en rupture de stock.");
                    } else {
                        panier.ajouterProduit(p);
                    }
                }

                case 3 -> panier.afficherPanier();

                case 4 -> {
                    if (panier.getProduits().isEmpty()) {
                        System.out.println("Votre panier est vide, impossible de commander.");
                    } else {
                        for (Produit p : panier.getProduits()) {
                            p.setQuantite(p.getQuantite() - 1);
                        }
                        Commande commande = new Commande(client, panier);
                        commande.afficherDetailsCommande();
                        panier.viderPanier();
                        System.out.println("Merci pour votre commande !");
                    }
                }

                case 5 -> System.out.println("Au revoir !");

                default -> System.out.println("Choix invalide, entrez un nombre entre 1 et 5.");
            }

        } while (choix != 5);

        sc.close();
    }
}
 
