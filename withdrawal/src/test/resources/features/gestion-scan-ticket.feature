# language: fr
Fonctionnalité: Scan du ticket de livraison
  En tant qu'employé, je peux scanner un ticket de livraison afin de m'assurer que le bon client est au quai et commencer la procédure de livraison.

  Contexte:
    Réaliser un 2ème service permettant de saisir le numéro de code barre de livraison.
    Le services de saisie du code fournit les informations suivantes : numéro de commande, statut courant, nom du client, numéro du quai.
    Un dernier service permet à l'employé de valider la livraison au client, ce qui change le statut de la commande et libère le quai pour être utilisé pour une autre livraison.

  Règle:
    - Un employé doit être connecté pour scanner un ticket de livraison.
    - Si le code barre scanné n'est pas associé à une commande en cours de livraison, un message d'erreur est affiché.
    - Si le code barre est valide, les informations de la commande (numéro de commande, statut, nom du client, numéro du quai) sont affichées.
    - L'employé peut valider la livraison, ce qui met à jour le statut de la commande à "Livrée" et libère le quai.
    - Si l'employé tente de scanner un ticket sans être connecté, l'accès est refusé avec un message indiquant que la connexion est requise.
    - Si l'employé tente de valider une livraison sans avoir scanné un ticket valide au préalable, un message d'erreur est affiché.
    - Si l'employé tente de valider une livraison sans être connecté, l'accès est refusé avec un message indiquant que la connexion est requise.

  Scénario: L'employé scanne un ticket de livraison valide
    Étant donné une commande "CMD300" est en cours de livraison au quai numéro "4" pour le client "C100"
    Et le ticket de livraison avec le code barre "BARCODE123" est associé à la commande "CMD300"
    Quand l'employé scanne le ticket avec le code barre "BARCODE123"
    Alors les informations suivantes sont affichées :
    | Numéro de commande | CMD300          |
    | Statut            | En cours de livraison |
    | Nom du client     | C100           |
    | Numéro du quai    | 4              |

  Scénario: L'employé scanne un ticket de livraison invalide
    Étant donné aucune commande n'est associée au code barre "INVALIDCODE"
    Quand l'employé scanne le ticket avec le code barre "INVALIDCODE"
    Alors un message indique que le code barre "INVALIDCODE" est invalide
    Et aucune information de commande n'est affichée

  Scénario: L'employé valide la livraison au client
    Étant donné une commande "CMD301" est en cours de livraison au quai numéro "5" pour le client "C101"
    Et le ticket de livraison avec le code barre "BARCODE124" est associé à la commande "CMD301"
    Quand l'employé scanne le ticket avec le code barre "BARCODE124"
    Et l'employé valide la livraison
    Alors le statut de la commande "CMD301" est mis à jour à "Livrée"
    Et le quai numéro "5" est libéré et disponible pour une nouvelle livraison
