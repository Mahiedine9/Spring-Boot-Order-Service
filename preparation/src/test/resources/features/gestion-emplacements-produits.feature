# language: fr
Fonctionnalité: Gestion des emplacements des produits
  En tant qu'administrateur, je peux préciser où se trouvent les produits dans l'entrepôt afin de les retrouver facilement pour constituer les commandes.

  Contexte:
    Modifier le modèle pour permettre de persister les données d'allée et d'emplacement. Une allée est une lettre (A .. Z). Un emplacement est un nombre (00 .. 99).
    Modifier l'administration des produits pour permettre la saisie de localisation des produits.
    Fournir une liste des produits dont l'emplacement n'est pas encore défini.
    Une localisation (allée + emplacement) ne peut être affectée qu'à un seul produit.
    Ajouter aussi cette contrainte et retourner un message d'erreur si l'utilisateur essaie d'utiliser deux fois le même emplacement.
    Votre message d'erreur indiquera quel produit se trouve déjà à cet endroit.

  Règle:
    - Seul un administrateur peut assigner un emplacement à un produit.
    - Un emplacement (allée + emplacement) ne peut être assigné qu'à un seul produit.
    - Si l'emplacement est déjà occupé, l'assignation est rejetée avec un message d'erreur indiquant quel produit occupe déjà cet emplacement.
    - Un utilisateur standard ne peut pas assigner d'emplacement à un produit.

  Scénario: Un administrateur assigne un emplacement libre à un produit
    Étant donné un administrateur "admin1" existe dans le système
    Et un produit "P001" existe dans le catalogue
    Et que l'emplacement "A12" est libre
    Quand l'utilisateur "admin1" assigne l'emplacement "A12" au produit "P001"
    Alors le produit "P001" a pour emplacement "A12"
    Et aucun autre produit n'occupe l'emplacement "A12"

  Scénario: Un administrateur assigne un emplacement déjà occupé à un produit
    Étant donné un administrateur "admin1" existe dans le système
    Et un produit "P001" existe dans le catalogue
    Et que l'emplacement "A12" est occupé par le produit "P783"
    Quand l'utilisateur "admin1" assigne l'emplacement "A12" au produit "P001"
    Alors l'assignation de l'emplacement est rejetée
    Et le message d'erreur indique que l'emplacement "A12" est déjà occupé par le produit "P783"

  Scénario: Un utilisateur standard assigne un emplacement à un produit
    Étant donné un employé "user1" existe dans le système
    Et un produit "P002" existe dans le catalogue
    Et que l'emplacement "B05" est libre
    Quand l'utilisateur "user1" assigne l'emplacement "B05" au produit "P002"
    Alors l'assignation de l'emplacement est rejetée
    Et un message d'erreur est affiché indiquant que l'opération nécessite les droits d'administrateur