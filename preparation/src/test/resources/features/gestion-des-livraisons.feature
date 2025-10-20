# language: fr
Fonctionnalité: Gestions des livraisons

  Scénario: Afficher la liste des commandes à préparer
    Étant donné qu'il y a des commandes à livrer dans les 60 prochaines minutes
    Quand l'employé demande la liste des commandes à préparer
    Alors le système affiche toutes les commandes à préparer
    Et chaque commande affiche son numéro et son statut

  Scénario: Commencer la préparation d'une commande
    Étant donné une commande 001 à préparer
    Et un casier numéro 25
    Quand l'employé commence la préparation de la commande 001 dans le casier 25 pour le niveau de température "ambient"
    Alors le système fournit la liste des produits à préparer pour la commande 001 et ce niveau de température "ambient"

  Scénario: Ajouter un produit dans le casier
    Étant donné une commande 156 à préparer
    Et un casier numéro 25
    Quand l'employé range le produit "P001" dans le casier 25
    Alors le produit "P001" est associé au casier 25 pour la commande 156

  Scénario: Compléter le remplissage d'un casier
    Étant donné le casier 15 en cours de préparation
    Et le casier est plein
    Quand l'employé termine le remplissage du casier 15
    Alors le système enregistre les produits rangés
    Et l'employé peut reprendre la préparation avec les produits restants

  Scénario: Passer au niveau de température suivant
    Étant donné que tous les produits d'un niveau de température sont rangés
    Quand l'employé passe au niveau de température suivant pour la commande 177
    Alors le système fournit la liste des produits restants pour ce nouveau niveau

  Scénario: Finaliser la préparation d'une commande
    Étant donné que tous les produits de la commande 167 ont été rangés dans les casiers
    Quand l'employé termine la préparation de la commande 167
    Alors le statut de la commande 167 devient "Prête à livrer"