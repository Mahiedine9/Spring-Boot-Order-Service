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

Fonctionnalité: Gestion des zones de stockage par niveau de température
  En tant qu'administrateur, je peux préciser le niveau de température pour la conservation des produits et gérer des zones de stockage liées à un niveau pour la préparation des commandes.

  Contexte:
    Il existe trois niveaux de conservation : "courant", "frais", "surgelés".
    Modifiez le modèle et permettez la saisie et la modification du niveau de conservation température des produits.
    Ajoutez également des zones de préparation liées à un niveau de température.
    Une zone de préparations possèdera un nom, un numéro et une capacité (en nombre de casiers).
    Il sera possible de lister, ajouter, modifier ou supprimer une zone de préparation.

  Règle:
    - Seul un administrateur peut gérer les zones de stockage et les niveaux de température des produits.
    - Chaque zone de stockage doit avoir un nom unique et un numéro unique.
    - Lors de la création d'une zone, le système doit vérifier que le nom et le numéro ne sont pas déjà utilisés.
    - Lors de la modification d'une zone, le système doit vérifier que la zone existe.
    - Lors de la suppression d'une zone, le système doit vérifier que la zone existe.
    - Un employé standard ne peut pas créer, modifier ou supprimer des zones de stockage ni modifier les niveaux de température des produits.
    - Si un utilisateur non autorisé tente d'effectuer une opération de gestion des zones ou des niveaux de température, l'accès est refusé avec un message indiquant que les droits administrateur sont requis.

  Scénario: L'administrateur consulte la liste des zones de stockage
      Étant donné un administrateur "admin1" existe dans le système
      Quand l'utilisateur "admin1" consulte la liste des zones de stockage
      Alors la liste des zones de stockage est renvoyée
      Et chaque zone a un nom et un numéro unique

  Scénario: L'administrateur ajoute une zone de stockage
      Étant donné un administrateur "admin1" existe dans le système
      Et aucune zone de stockage ne porte le nom "ZoneFrais1" ni le numéro "3"
      Quand l'utilisateur "admin1" crée la zone de stockage nommée "ZoneFrais1" avec le numéro "3" et la capacité "50" pour le niveau de température "frais"
      Alors la zone de stockage nommée "ZoneFrais1" avec le numéro "3" et la capacité "50" pour le niveau de température "frais" existe
      Et aucune autre zone n'a le nom "ZoneFrais1" ni le numéro "3"

  Scénario: L'administrateur modifie une zone de stockage existante
      Étant donné un administrateur "admin1" existe dans le système
      Et une zone de stockage nommée "ZoneSurgeles" avec le numéro "2" et la capacité "30" pour le niveau de température "surgelés" existe
      Quand l'utilisateur "admin1" met à jour la zone de stockage nommée "ZoneSurgeles" avec le numéro "2" pour avoir la capacité "40"
      Alors la zone de stockage nommée "ZoneSurgeles" avec le numéro "2" a la capacité "40"
      Et aucune autre zone n'a le nom "ZoneSurgeles" ni le numéro "2"

  Scénario: L'administrateur supprime une zone de stockage
      Étant donné un administrateur "admin1" existe dans le système
      Et une zone de stockage nommée "ZoneCourant" avec le numéro "1" et la capacité "100" pour le niveau de température "courant" existe
      Quand l'utilisateur "admin1" supprime la zone de stockage nommée "ZoneCourant"
      Alors la zone de stockage nommée "ZoneCourant" n'existe plus

  Scénario: L'administrateur modifie le niveau de température d'un produit
      Étant donné un administrateur "admin1" existe dans le système
      Et un produit "P003" avec le niveau de température "courant" existe dans le catalogue
      Quand l'utilisateur "admin1" met à jour le niveau de température du produit "P003" pour "frais"
      Alors le produit "P003" a pour niveau de température "frais"
      Et le produit "P003" n'a plus pour niveau de température "courant"