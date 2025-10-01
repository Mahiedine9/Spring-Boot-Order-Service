
# Projet SRA1 : Groupe B

---

## Composition de l'équipe

- Lucas Deloison
- Quentin Robert
- Houssam Loukili
- Mahiedine Ferdjoukh

---

## Sujet

### Collaboration 2 : Préparation des Commandes et Retrait des Commandes

* [Préparation des commandes](https://gitlab.univ-lille.fr/sra1-2025/cours/-/blob/main/project/PREPARATION.md)
* [Retrait des commandes](https://gitlab.univ-lille.fr/sra1-2025/cours/-/blob/main/project/RETRAIT.md)

#### User Story : Préparation des commandes pour le retrait

En tant qu'employé, je veux préparer les commandes à livrer afin de garantir que les produits sont disponibles au quai pour les clients qui retirent leurs commandes.

    Requêteur/Publisher : Application préparation des commandes.
    Receveur/Consommateur : Application retrait des commandes.

Critères d'acceptation :

    Lorsqu'une commande est prête à être retirée, l'application de préparation des commandes envoie une notification (via API ou événement Kafka) à l’application de retrait des commandes pour indiquer que la commande est prête.
    L'application de retrait des commandes met à jour l'état de la commande pour refléter qu'elle est prête à être retirée.
    L'employé peut scanner le ticket de livraison du client pour vérifier que la commande correspond à la réservation du quai.

---

## Instructions de build et d'exécution

### Construction du projet

Le projet utilise `docker-compose` :

```bash
docker-compose up -d
```

### Lancer les tests

Pour exécuter les tests :

```bash
bla bla bla
```

---

## Fonctionnalités principales

### Fonctionnalité 1

* 
* 

### Fonctionnalité 2

* 
* 

---

## Architecture

### Structure du projet

```
.
|
|-- exemple
```

---

## Conclusion

