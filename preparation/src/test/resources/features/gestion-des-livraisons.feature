# language: fr
Fonctionnalité: Préparation des commandes à livrer
  En tant qu'employé
  Je veux préparer les commandes à livrer dans les prochaines 60 minutes
  Afin de ranger les produits correctement dans les casiers et que les commandes soient prêtes à livrer

  Scénario: Consultation des commandes à préparer
    Étant donné des commandes à livrer dans les 60 prochaines minutes
    Quand l'utilisateur "employé1" demande la liste des commandes à préparer
    Alors le système affiche la liste des commandes disponibles pour préparation

  Scénario: Sélection d'une commande à préparer
    Étant donné que la commande "CMD001" est disponible pour préparation
    Quand l'utilisateur "employé1" sélectionne la commande "CMD001"
    Alors le système affiche les produits à préparer pour cette commande par niveau de température

  Scénario: Préparation des produits pour un casier et un niveau de température
    Étant donné la commande "CMD001" sélectionnée
    Et un casier numéro "C01" disponible pour ranger les produits
    Et des produits à préparer pour le niveau de conservation "frais"
    Quand l'utilisateur "employé1" ajoute le produit "P001" quantité 2 au casier "C01"
    Alors le produit "P001" est associé au casier "C01"
    Et la liste des produits à préparer pour ce niveau est mise à jour

  Scénario: Remplissage du casier et poursuite avec les produits suivants
    Étant donné le casier "C01" est presque plein
    Quand l'utilisateur "employé1" ajoute un produit qui remplit le casier
    Alors le système indique que le casier est plein
    Et la liste des produits restants pour ce niveau est affichée
    Quand l'utilisateur "employé1" continue à ajouter les produits suivants
    Alors les produits sont rangés jusqu'à ce que le niveau de température soit complet

  Scénario: Passage au niveau de température suivant
    Étant donné tous les produits du niveau "frais" de la commande "CMD001" ont été rangés
    Quand l'utilisateur "employé1" commence la préparation des produits du niveau "froids"
    Alors le système affiche la liste des produits à préparer pour le niveau "froids"

  Scénario: Commande prête à livrer
    Étant donné tous les produits de la commande "CMD001" ont été rangés dans les casiers
    Quand l'utilisateur "employé1" termine la préparation
    Alors le statut de la commande "CMD001" devient "prête à livrer"