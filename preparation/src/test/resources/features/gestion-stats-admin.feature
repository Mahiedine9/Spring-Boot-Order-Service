# language: fr
Fonctionnalité: Statistiques des préparations de commandes
  En tant qu'administrateur du drive, je peux avoir des statistiques sur les préparations de commandes.

  Contexte:
  L'administrateur commencera par choisir une période pour ses statistiques (date début, date de fin).
  Pour cette période, vous fournirez le nombre de commandes préparées par employé.
  Vous fournirez également, pour chaque jour, le nombre de commandes et le chiffre d'affaire réalisé.

  Règle:
    - Seul un administrateur peut consulter les statistiques des préparations de commandes.
    - Les statistiques des préparations de commandes incluent le nombre de commandes préparées par employé pour une période donnée.
    - Les statistiques journalières incluent le nombre de commandes préparées et le chiffre d'affaire réalisé pour chaque jour de la période choisie.
    - Si aucune commande n'a été préparée pendant la période choisie, un message approprié est affiché.
    - Si un utilisateur non autorisé tente de consulter les statistiques, l'accès est refusé avec un message indiquant que les droits administrateur sont requis.

  Scénario: L'administrateur consulte les statistiques des préparations de commandes par employé pour une période donnée
    Étant donné un administrateur "admin1" est connecté
    Et des commandes ont été préparées par des employés entre le "2024-06-10" et le "2024-06-15"
    Quand l'administrateur "admin1" consulte les statistiques des préparations de commandes par employé pour la période du "2024-06-10" au "2024-06-15"
    Alors les statistiques suivantes sont affichées :
    | Employé | Nombre de commandes |
    | prep1   | 12                  |
    | prep2   | 15                  |
    | prep3   | 8                   |
    Et le total des commandes préparées par "prep1" est "12"
    Et le total des commandes préparées par "prep2" est "15"
    Et le total des commandes préparées par "prep3" est "8"

  Scénario: L'administrateur consulte les statistiques journalières des préparations de commandes pour une période donnée
    Étant donné un administrateur "admin1" est connecté
    Et des commandes ont été préparées entre le "2024-06-10" et le "2024-06-15"
    Quand l'administrateur "admin1" consulte les statistiques journalières des préparations de commandes pour la période du "2024-06-10" au "2024-06-15"
    Alors les statistiques suivantes sont affichées :
    | Date       | Nombre de commandes | Chiffre d'affaire |
    | 2024-06-10 | 10                  | 300.00            |
    | 2024-06-11 | 15                  | 450.00            |
    | 2024-06-12 | 8                   | 240.00            |
    | 2024-06-13 | 12                  | 360.00            |
    | 2024-06-14 | 9                   | 270.00            |
    | 2024-06-15 | 11                  | 330.00            |
    Et le chiffre d'affaire total pour la période est "1950.00"

  Scénario: Un utilisateur non administrateur tente de consulter les statistiques des préparations de commandes
    Étant donné un employé "user1" est connecté
    Quand l'utilisateur "user1" consulte les statistiques des préparations de commandes pour la période du "2024-06-10" au "2024-06-15"
    Alors l'accès est refusé et un message indique que les droits administrateur sont requis
    Et les statistiques ne sont pas renvoyées