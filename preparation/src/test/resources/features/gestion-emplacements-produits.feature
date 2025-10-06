# language: fr
Fonctionnalité: : Gestion des emplacements des produits

  Scénario: Administrateur assigne un emplacement à un produit
    Étant donné un administrateur "admin1" existe dans le système
    Et un produit "P001" existe dans le catalogue
    Et l'emplacement "A12" est libre
    Quand l'administrateur "admin1" assigne l'emplacement "A12" au produit "P001"
    Alors le produit "P001" a pour emplacement "A12"
    Et aucun autre produit n'occupe l'emplacement "A12"

  Scénario: Utilisateur standard tente d'assigner un emplacement
    Étant donné un employé "user1" existe dans le système
    Et un produit "P002" existe dans le catalogue
    Et l'emplacement "B05" est libre
    Quand l'employé "user1" tente d'assigner l'emplacement "B05" au produit "P002"
    Alors un message d'erreur est affiché indiquant que l'opération nécessite les droits d'administrateur