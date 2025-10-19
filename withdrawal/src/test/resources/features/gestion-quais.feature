# language: fr
Fonctionnalité: Gestion des quais de livraison
  En tant qu'administrateur du drive, je peux gérer des quais de livraison pour organiser le retrait des commandes.

  Contexte:
    L'administrateur pourra voir, ajouter, modifier ou supprimer des quais de livraison.
    Un quai de livraison sera simplement identifié par son numéro (1 .. 30).
    Un quai de livraison est associé également à une coordonnée (x, y) et une taille (longueur, largeur).
    Un service permettra d'obtenir les quais.

  Règle:
    - Seul un administrateur peut gérer les quais de livraison.
    - Chaque quai doit avoir un numéro unique compris entre 1 et 30.
    - Lors de la création d'un quai, le système doit vérifier que le numéro n'est pas déjà utilisé.
    - Lors de la modification d'un quai, le système doit vérifier que le quai existe.
    - Lors de la suppression d'un quai, le système doit vérifier que le quai existe.
    - Un employé standard ne peut pas créer, modifier ou supprimer des quais.
    - Si un utilisateur non autorisé tente d'effectuer une opération de gestion des quais, l'accès est refusé avec un message indiquant que les droits administrateur sont requis.

  Contexte:
    Étant donné un administrateur "admin1" existe dans le système
    Et un employé "user1" existe dans le système

  Scénario: L'administrateur consulte la liste des quais
    Quand l'utilisateur "admin1" consulte la liste des quais
    Alors la liste des quais est renvoyée
#    Et chaque quai a un numéro unique compris entre "1" et "30"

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
