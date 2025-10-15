# language: fr
Fonctionnalité: Gestion des quais de livraison
  En tant qu'administrateur du drive, je peux gérer des quais de livraison
  afin d'organiser le retrait des commandes.

  Contexte:
    Étant donné un administrateur "admin1" existe dans le système
    Et un employé "user1" existe dans le système

  Scénario: L'administrateur consulte la liste des quais
    Quand l'utilisateur "admin1" consulte la liste des quais
    Alors la liste des quais est renvoyée
    #Et chaque quai a un numéro unique compris entre "1" et "30"

  Scénario: L'administrateur ajoute un quai
    Étant donné aucun quai ne porte le numéro "7"
    Quand l'utilisateur "admin1" crée le quai numéro "7" aux coordonnées (10, 20) avec la taille (longueur=2, largeur=5)
    Alors le quai numéro "7" existe avec les coordonnées (10, 20) et la taille (2, 5)

  Scénario: L'administrateur modifie un quai existant
    Étant donné un quai numéro "5" existe aux coordonnées (1, 2) avec la taille (2, 3)
    Quand l'utilisateur "admin1" met à jour le quai numéro "5" avec les coordonnées (7, 8) et la taille (4, 6)
    Alors le quai numéro "5" a les coordonnées (7, 8) et la taille (4, 6)

  Scénario: L'administrateur supprime un quai
    Étant donné un quai numéro "9" existe
    Quand l'utilisateur "admin1" supprime le quai numéro "9"
    Alors le quai numéro "9" n'existe plus

  Scénario: Un utilisateur standard ne peut pas créer un quai
    Étant donné aucun quai ne porte le numéro "11"
    Quand l'utilisateur "user1" crée le quai numéro "11" aux coordonnées (3, 4) avec la taille (longueur=2, largeur=2)
    Alors l'opération est rejetée pour absence de droits administrateur

  Scénario: Impossible de créer un quai avec un numéro déjà utilisé
    Étant donné qu'un quai numéro "3" existe
    Quand l'utilisateur "admin1" crée le quai numéro "3" aux coordonnées (0, 0) avec la taille (longueur=1, largeur=1)
    Alors l'opération est rejetée car le quai "3" existe déjà
