# language: fr
Fonctionnalité: Gestion des niveaux de conservation

  Scénario: Un administrateur assigne un niveau de conservation à un produit
    Étant donné un administrateur "admin1" existe dans le système
    Et un produit "P001" existe dans le catalogue
    Quand l'utilisateur "admin1" assigne le niveau de conservation "frais" au produit "P001"
    Alors le produit "P001" a pour niveau de conservation "frais"

  Scénario: Un administrateur modifie le niveau de conservation d'un produit
    Étant donné un administrateur "admin1" existe dans le système
    Et un produit "P001" existe avec le niveau de conservation "courant"
    Quand l'utilisateur "admin1" assigne le niveau de conservation "surgelés" au produit "P001"
    Alors le produit "P001" a pour niveau de conservation "surgelés"

  Scénario: Un utilisateur standard tente de modifier le niveau de conservation d'un produit
    Étant donné un employé "user1" existe dans le système
    Et un produit "P002" existe avec le niveau de conservation "frais"
    Quand l'utilisateur "user1" assigne le niveau de conservation "surgelés" au produit "P002"
    Alors l'assignation du niveau de conservation est rejetée
    Et le message d'erreur indique que l'opération nécessite les droits d'administrateur