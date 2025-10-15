# language: fr
Fonctionnalité : Liste des commandes prêtes pour livraison
  En tant qu'employé, je peux obtenir la liste des commandes dont la livraison peut être effectuée afin de remettre les articles à un client.

  Contexte :
    Si ce n'est pas déjà fait, l'employé pourra se connecter (prévoir une table des employés).
    Cette information pourra être conservée en session et l'employé pourra se "déconnecter" quand il le souhaite.
    L'employé choisit l'une des commandes pour laquelle il peut livrer les produits à un client en attente.

  Règle:
    - Un employé doit être connecté pour consulter la liste des commandes prêtes pour livraison.
    - La liste des commandes prêtes pour livraison inclut uniquement les commandes dont le statut est "Prête pour livraison".
    - Si aucune commande n'est prête pour livraison, un message approprié est affiché.
    - L'employé peut se déconnecter à tout moment, ce qui met fin à sa session.
    - Si un employé tente de consulter la liste des commandes sans être connecté, l'accès est refusé avec un message indiquant que la connexion est requise.
    - Si un employé tente de se déconnecter sans être connecté, un message indique qu'aucun employé n'est connecté.

  Scénario: L'employé se connecte avec des identifiants valides
    Étant donné un employé "user1" avec le mot de passe "pass123" existe dans le système
    Quand l'employé "user1" se connecte avec le mot de passe "pass123"
    Alors l'employé "user1" est connecté

  Scénario: L'employé tente de se connecter avec des identifiants invalides
    Étant donné un employé "user1" avec le mot de passe "pass123" existe dans le système
    Quand l'employé "user1" tente de se connecter avec le mot de passe "wrongpass"
    Alors la connexion est refusée
    Et un message indique que les identifiants sont invalides
    Et l'état de connexion reste inchangé

  Scénario: L'employé consulte la liste des commandes prêtes pour livraison
    Étant donné un employé "user1" est connecté
    Et les commandes "CMD200" et "CMD201" sont prêtes pour livraison
    Quand l'employé "user1" consulte la liste des commandes prêtes pour livraison
    Alors la liste contient les commandes "CMD200" et "CMD201"

  Scénario: Aucune commande n'est prête pour livraison
    Étant donné un employé "user1" est connecté
    Et aucune commande n'est prête pour livraison
    Quand l'employé "user1" consulte la liste des commandes prêtes pour livraison
    Alors la liste des commandes est vide
    Et un message indique qu'aucune commande n'est prête pour livraison

  Scénario: L'employé se déconnecte
    Étant donné un employé "user1" est connecté
    Quand l'employé "user1" se déconnecte
    Alors l'employé "user1" n'est plus connecté

  Scénario: L'employé consulte la liste des commandes sans être connecté
    Étant donné aucun employé n'est connecté
    Quand un employé consulte la liste des commandes prêtes pour livraison
    Alors l'accès est refusé et un message indique que la connexion est requise
    Et la liste des commandes n'est pas renvoyée

  Scénario: L'employé tente de se déconnecter sans être connecté
    Étant donné aucun employé n'est connecté
    Quand un employé tente de se déconnecter
    Alors un message indique qu'aucun employé n'est connecté
    Et l'état de connexion reste inchangé