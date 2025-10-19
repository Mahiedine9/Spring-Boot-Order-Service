# language: fr
Fonctionnalité : Statistiques des commandes retirées
  En tant qu'administrateur, je peux avoir des statistiques sur les commandes retirées.

  Contexte:
    L'administrateur doit pouvoir obtenir le nombre de commandes livrées par heure, pour une journée choisie.
    Un compteur reprendra aussi le nombre total de commandes livrées et le chiffre d'affaire de la journée (toutes les commande livrées).
    Un autre service fournira le nombre de commandes livrées par employé et par heure (par tranche d'une heure).

  Règle:
    - Seul un administrateur peut consulter les statistiques des commandes retirées.
    - Les statistiques des commandes retirées incluent le nombre de commandes livrées par heure, le total des commandes livrées et le chiffre d'affaire pour une journée donnée.
    - Les statistiques des commandes par employé incluent le nombre de commandes livrées par chaque employé, ventilées par heure, pour une journée donnée.
    - Si aucune commande n'a été livrée pour la journée choisie, un message approprié est affiché.
    - Si un utilisateur non autorisé tente de consulter les statistiques, l'accès est refusé avec un message indiquant que les droits administrateur sont requis.

  Scénario: L'administrateur consulte les statistiques des commandes retirées pour une journée donnée
    Étant donné un administrateur "admin1" est connecté
    Et des commandes ont été livrées le "2024-06-15"
    Quand l'administrateur "admin1" consulte les statistiques des commandes retirées pour la journée "2024-06-15"
    Alors les statistiques suivantes sont affichées :
    | Heure | Nombre de commandes | Chiffre d'affaire |
    | 09:00 | 5                   | 150.00            |
    | 10:00 | 8                   | 240.00            |
    | 11:00 | 3                   | 90.00             |
    Et le total des commandes livrées est "16"
    Et le chiffre d'affaire total est "480.00"

  Scénario: L'administrateur consulte les statistiques des commandes par employé pour une journée donnée
    Étant donné un administrateur "admin1" est connecté
    Et des commandes ont été livrées par des employés le "2024-06-15"
    Quand l'administrateur "admin1" consulte les statistiques des commandes par employé pour la journée "2024-06-15"
    Alors les statistiques suivantes sont affichées :
    | Employé | Heure | Nombre de commandes |
    | user1   | 09:00 | 3                   |
    | user1   | 10:00 | 4                   |
    | user2   | 09:00 | 2                   |
    | user2   | 11:00 | 1                   |
    Et le total des commandes livrées par "user1" est "7"
    Et le total des commandes livrées par "user2" est "3"