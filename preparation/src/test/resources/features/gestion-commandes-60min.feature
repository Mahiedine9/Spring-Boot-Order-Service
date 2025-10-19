# language: fr
Fonctionnalité: Préparation des commandes à livrer dans les 60 minutes
  En tant qu'employé, je peux préparer les commandes à livrer dans les prochaines 60 minutes.

  Contexte:
  Si ce n'est pas déjà fait, l'employé pourra se connecter (prévoir une table des employés).
  Cette information pourra être conservée en session et l'employé pourra se "déconnecter" quand il le souhaite.
  Fournir la liste des commandes à préparer, permettez d'en sélectionner une.

  - Une seconde étape permettra de commencer la préparation de la commande.
  - A partir d'un numéro de casier, fournir une liste des produits à préparer pour une commande et un niveau de température.
  Cette liste contiendra : la référence, le libellé, la quantité.
  - Permettre d'ajouter les produits au fur et à mesure que je les range dans le casier.

  A chaque fois que j'ajoute un produit, je dois mettre à jour les informations en associant ce produit commandé avec le casier dans lequel je l'ai rangé.
  L'employé ajoute les produits jusqu'à ce que le casier soit plein, dans ce cas il aura un moyen de reprendre à l'étape 2 avec les produits suivants.
  Il effectue ces actions jusqu'à ce qu'il n'y ait plus de produit à ranger dans le casier pour ce niveau de conservation.

  Passer au niveau de température suivant pour cette commande et reprendre à l'étape 2 jusqu'à avoir traité tous les produits.

  Une fois tous les produits rangés dans les casiers, la commande change de statut et devient "prête à livrer".

  Règle:
  - Un employé doit être connecté pour préparer les commandes.
  - La liste des commandes à préparer inclut uniquement les commandes dont le statut est "Prête pour préparation" et dont la livraison est prévue dans les 60 prochaines minutes.
  - Si aucune commande n'est prête pour préparation, un message approprié est affiché.
  - L'employé peut se déconnecter à tout moment, ce qui met fin à sa session.
  - Si un employé tente de consulter la liste des commandes sans être connecté, l'accès est refusé avec un message indiquant que la connexion est requise.
  - Si un employé tente de se déconnecter sans être connecté, un message indique qu'aucun employé n'est connecté.
  - Lors de la sélection d'une commande, le système doit vérifier que la commande existe et est prête pour préparation.
  - Lors de l'ajout d'un produit dans un casier, le système doit vérifier que le produit fait partie de la commande en cours de préparation et que le casier a la capacité suffisante.
  - Une fois tous les produits d'une commande rangés dans les casiers, le statut de la commande doit être mis à jour en "Prête à livrer".

  Scénario: L'employé se connecte avec des identifiants valides
    Étant donné un employé "user1" avec le mot de passe "pass123" existe dans le système
    Quand l'employé "user1" se connecte avec le mot de passe "pass123"
    Alors l'employé "user1" est connecté


  Scénario: L'employé consulte la liste des commandes prêtes pour préparation
    Étant donné un employé "user1" est connecté
    Et les commandes "CMD400" et "CMD401" sont prêtes pour préparation avec une livraison prévue dans les 60 prochaines minutes
    Quand l'employé "user1" consulte la liste des commandes prêtes pour préparation
    Alors la liste contient les commandes "CMD400" et "CMD401"

  Scénario: L' employé prépare une commande en rangeant les produits dans les casiers
    Étant donné un employé "user1" est connecté
    Et la commande "CMD402" est prête pour préparation avec une livraison prévue dans les 60 prochaines minutes
    Quand l'employé "user1" sélectionne la commande "CMD402"
    Et l'employé "user1" commence la préparation de la commande "CMD402"
    Et l'employé "user1" ajoute le produit "P100" (quantité 2) dans le casier numéro "C1" pour le niveau de température "frais"
    Et l'employé "user1" ajoute le produit "P101" (quantité 1) dans le casier numéro "C1" pour le niveau de température "frais"
    Et l'employé "user1" ajoute le produit "P102" (quantité 3) dans le casier numéro "C2" pour le niveau de température "surgelés"
    Alors le produit "P100" (quantité 2) est associé au casier numéro "C1" pour la commande "CMD402"
    Et le produit "P101" (quantité 1) est associé au casier numéro "C1" pour la commande "CMD402"
    Et le produit "P102" (quantité 3) est associé au casier numéro "C2" pour la commande "CMD402"
    Et le statut de la commande "CMD402" est mis à jour à "Prête à livrer"

  Scénario: L'employé se déconnecte
    Étant donné un employé "user1" est connecté
    Quand l'employé "user1" se déconnecte
    Alors l'employé "user1" n'est plus connecté