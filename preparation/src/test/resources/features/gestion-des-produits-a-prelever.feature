# language: fr
Fonctionnalité: Gestion du picking des produits dans les allées

  Scénario: Génération de la liste des produits à prélever pour les 4 prochaines heures
    Étant donné des commandes à livrer dans les 4 prochaines heures
    Et des produits associés à ces commandes répartis dans différentes allées
    Et certains produits ont déjà été prélevés
    Quand l'employé demande la liste des produits à prélever
    Alors le système affiche la liste des produits non encore prélevés

  Scénario: Validation du picking d'une allée complète
    Étant donné une liste de produits à prélever dans l'allée "A"
    Et tous les produits de l'allée "A" ont été prélevés
    Quand l'employé valide le picking de l'allée "A"
    Alors le picking de l'allée "A" est marqué comme terminé

  Scénario: Identification des allées dont la préparation n'est pas terminée
    Étant donné plusieurs allées en cours de picking
    Et certaines allées ont déjà été complètement prélevées
    Quand l'employé consulte l'état d'avancement du picking
    Alors le système affiche les allées dont la préparation n'est pas encore terminée

  Scénario: Aucun produit à prélever
    Étant donné qu'aucune commande n'est prévue pour les 4 prochaines heures
    Quand l'employé demande la liste des produits à prélever
    Alors la liste est vide

  Scénario: Récupération des produits prêts à préparer dans la zone d'attente
    Étant donné que les produits ont été prélevés dans les allées
    Quand l'employé demande la liste des produits à préparer pour le niveau de conservation "frais"
    Alors le système retourne tous les produits prélevés pour le niveau "frais"