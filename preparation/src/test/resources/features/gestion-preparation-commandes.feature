#language: fr
Fonctionnalité: Préparation optimisée des commandes
  En tant qu'employé, je peux obtenir la liste des produits à prélever dans les allées afin d'optimiser la préparation des prochaines commandes.

  Contexte:
    Sur la base de la liste des produits à livrer dans les 4 prochaines heures (qui n'auraient pas déjà été prélevés), produisez une liste de tous les produits à retirer des allées en indiquant : la référence produit, le libellé, l'allée, l'emplacement, la quantité totale à retirer, la zone de conservation.
    Définissez un service qui permet de valider le picking d'une allée complète.
    Il devra être facile d'identifier les allées pour lesquelles la préparation n'est pas terminée.
    Une fois le picking effectué, on considère que les produits se trouvent dans la zone d'attente de préparation, dans un compartiment adapté à leur conservation selon le niveau de température.
    Ces zones d'attente ne sont pas à gérer par le système, il n'y en a qu'une par niveau de température et les employés retrouveront facilement les produits concernés pour la préparation des commandes.

  Règle:
    - Seul un employé peut consulter la liste des produits à prélever.
    - La liste des produits à prélever doit être groupée par allée et triée par emplacement dans chaque allée.
    - Un employé peut valider le picking d'une allée complète.
    - Une fois le picking validé pour une allée, les produits de cette allée ne doivent plus apparaître dans la liste des produits à prélever.
    - Un administrateur ne peut pas consulter la liste des produits à prélever ni valider le picking d'une allée.

  Scénario: L'employé consulte la liste des produits à prélever
    Étant donné un employé "user1" existe dans le système
    Et plusieurs commandes à livrer dans les 4 prochaines heures contiennent des produits avec des emplacements définis
    Quand l'utilisateur "user1" consulte la liste des produits à prélever
    Alors la liste des produits à prélever est renvoyée
    Et la liste est groupée par allée et triée par emplacement dans chaque allée

  Scénario: L'employé valide le picking d'une allée complète
    Étant donné un employé "user1" existe dans le système
    Et plusieurs commandes à livrer dans les 4 prochaines heures contiennent des produits avec des emplacements définis
    Et l'allée "A" contient des produits à prélever
    Quand l'utilisateur "user1" valide le picking de l'allée "A"
    Alors les produits de l'allée "A" n'apparaissent plus dans la liste des produits à prélever
    Et les produits de l'allée "A" sont considérés comme étant dans la zone d'attente de préparation
    Et les produits de l'allée "A" sont toujours présents dans le catalogue

  Scénario: Un administrateur tente de consulter la liste des produits à prélever
    Étant donné un administrateur "admin1" existe dans le système
    Quand l'utilisateur "admin1" consulte la liste des produits à prélever
    Alors l'accès est refusé
    Et un message d'erreur est affiché indiquant que l'opération nécessite les droits d'employé

  Scénario: Un administrateur tente de valider le picking d'une allée
    Étant donné un administrateur "admin1" existe dans le système
    Quand l'utilisateur "admin1" valide le picking de l'allée "B"
    Alors l'accès est refusé
    Et un message d'erreur est affiché indiquant que l'opération nécessite les droits d'employé