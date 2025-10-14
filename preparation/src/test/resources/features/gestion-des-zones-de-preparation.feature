# language: fr
Fonctionnalité: Gestion des zones de préparation

  Scénario: Un administrateur ajoute une zone de préparation
    Étant donné un administrateur "admin1" existe dans le système
    Quand l'utilisateur "admin1" crée la zone "Zone F1" avec le numéro 101, la capacité 20 et le niveau de conservation "frais"
    Alors la zone de préparation "Zone F1" est enregistrée avec le niveau de conservation "frais", le numéro "101" et la capacité 20

  Scénario: Un administrateur modifie une zone de préparation
    Étant donné un administrateur "admin1" existe dans le système
    Et une zone de préparation "Zone F1" existe avec le numéro "101" et la capacité "20"
    Quand l'utilisateur "admin1" modifie la zone "Zone F1" pour changer le numéro en "102" et la capacité en "25"
    Alors la zone de préparation "Zone F1" a pour numéro "102" et pour capacité "25"

  Scénario: Un administrateur supprime une zone de préparation
    Étant donné un administrateur "admin1" existe dans le système
    Et une zone de préparation "Zone F1" existe
    Quand l'utilisateur "admin1" supprime la zone "Zone F1"
    Alors la zone "Zone F1" n'existe plus dans le système

  Scénario: Un utilisateur standard tente de créer une zone de préparation
    Étant donné un employé "user1" existe dans le système
    Quand l'utilisateur "user1" crée une zone de préparation avec le nom "Zone C1", le numéro "201" et la capacité "15"
    Alors l'opération est rejetée
    Et un message d'erreur indique que l'action nécessite les droits d'administrateur

  Scénario: Liste des zones de préparation par niveau de conservation
    Étant donné plusieurs zones de préparation existent dans le système
    Quand un utilisateur "admin1" demande la liste des zones de préparation pour le niveau de conservation "surgelés"
    Alors seules les zones de préparation ayant le niveau "surgelés" sont affichées