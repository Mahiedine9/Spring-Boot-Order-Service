# language: fr
Fonctionnalité: : Gestion des emplacements des produits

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

  Scénario: Un utilisateur standard tente d'assigner un emplacement à un produit
    Étant donné un employé "user1" existe dans le système
    Et un produit "P002" existe dans le catalogue
    Et que l'emplacement "B05" est libre
    Quand l'utilisateur "user1" assigne l'emplacement "B05" au produit "P002"
    Alors l'assignation de l'emplacement est rejetée
    Et un message d'erreur est affiché indiquant que l'opération nécessite les droits d'administrateur