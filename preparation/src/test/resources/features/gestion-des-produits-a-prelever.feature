# language: fr
Fonctionnalité: Gestion du picking des produits dans les allées
  En tant qu'employé
  Je veux obtenir la liste des produits à prélever dans les allées
  Afin d'optimiser la préparation des prochaines commandes à livrer

  Scénario: Génération de la liste des produits à prélever pour les 4 prochaines heures
    Étant donné des produits répartis dans différentes allées
    Quand l'utilisateur "employé1" demande la liste des produits à prélever
    Alors le système affiche la liste des produits non encore prélevés
    Et pour chaque produit la liste affiche :
      | référence produit | libellé produit | allée | emplacement | quantité à retirer | zone de conservation |

  Scénario: Validation du picking d'une allée complète
    Étant donné une liste de produits à prélever dans l'allée "A"
    Et tous les produits de l'allée "A" ont été prélevés
    Quand l'utilisateur "employé1" valide le picking de l'allée "A"
    Alors le picking de l'allée "A" est marqué comme terminé
    Et les produits de l'allée "A" sont considérés comme transférés dans la zone d'attente de préparation