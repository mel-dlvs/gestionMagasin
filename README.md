# Gestion de Magasin — Java

Application console en Java qui simule un petit magasin en ligne : consulter les produits, remplir un panier et passer commande.

Projet réalisé dans le cadre de mon apprentissage du langage Java (programmation orientée objet), avec Apache NetBeans.

## Fonctionnalités

Le menu principal propose :

1. Afficher les produits disponibles
2. Ajouter un produit au panier (recherche par nom, avec contrôle du stock)
3. Afficher le panier et son total
4. Passer la commande (mise à jour du stock et récapitulatif)
5. Quitter

## Structure du code

Toutes les classes sont dans le package `gestionMagasin` (`src/gestionMagasin/`) :

| Classe | Rôle |
|---|---|
| `Produit` | Un produit : id, nom, prix, quantité en stock |
| `Client` | Un client : id, nom, email |
| `Magasin` | La liste des produits du magasin, recherche par nom |
| `Panier` | Les produits choisis par le client, calcul du total |
| `Commande` | Une commande passée par un client à partir de son panier |
| `Main` | Le point d'entrée et le menu interactif |

## Lancer le projet

**Avec Apache NetBeans** : `File > Open Project`, choisir le dossier du projet, puis `Run` (F6).

**En ligne de commande** :

```bash
javac -d out src/gestionMagasin/*.java
java -cp out gestionMagasin.Main
```

## Notions utilisées

Classes et objets, encapsulation (attributs privés, getters/setters), constructeurs, `ArrayList`, attribut `static` (compteur de commandes), `Scanner`, boucle `do…while` et `switch`.
