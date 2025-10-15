# language: fr
Fonctionnalité : Gestion Client et Borne de Retrait
  En tant que client, je peux me présenter à une borne pour retirer ma commande.

  Contexte :
    Le client arrive devant une borne qui lui propose de saisir son numéro de client.
    Le système recherche la commande, et, si elle est prête à être livrée, assigne un numéro de quai disponible au client.
    Vous réaliserez les services proposant cet accueil et cette orientation des clients.
    Vous mettrez évidemment à jour les données nécessaires au traitement et à la livraison de la commande et des quais.

    #issue de la fonctionnalité n°4 mais lié à la gestion client/borne
    ~Lorsque le client s'enregistre à la borne il faut lui imprimer un ticket avec le numéro de quai et un code barre unique qui identifie cette livraison.
    Dans le cadre de cette fonction, vous ferez un service qui fournit le numéro de quai et génère un code barre.
    On considèrera qu'il sera ensuite facile d'imprimer cette page avec une imprimante intégrée à la borne.

  Règle:
    - Si le numéro de client est invalide, un message d'erreur est affiché.
    - Si la commande n'est pas prête à être livrée, un message d'erreur est affiché.
    - Si aucun quai n'est disponible, un message d'erreur est affiché.
    - Si tout est en ordre, la commande est assignée à un quai disponible, le quai devient indisponible, et un ticket est émis pour le client.
    - Le ticket contient le numéro de quai et un code-barres unique non vide.
    - Le code-barres doit être unique pour chaque ticket émis.

  Scénario: Le client arrive à la borne et saisit son numéro de client
    Étant donné une commande "CMD123" est prête à être livrée pour le client "C001"
    Et un quai numéro "2" est disponible
    Quand le client "C001" arrive à la borne et saisit son numéro de client
    Alors la commande "CMD123" est assignée au quai numéro "2"
    Et le quai numéro "2" n'est plus disponible
    Et un ticket est émis pour le client "C001" pour la commande "CMD123"
    Et le ticket contient le numéro de quai "2"
    Et le ticket contient un code-barres unique non vide

  Scénario: Le client arrive à la borne avec une commande non prête
    Étant donné une commande "CMD124" n'est pas prête à être livrée pour le client "C002"
    Quand le client "C002" arrive à la borne et saisit son numéro de client
    Alors un message indique que la commande "CMD124" n'est pas prête pour le retrait
    Et le quai n'est pas assigné
    Et aucun ticket n'est émis

  Scénario: Le client arrive à la borne mais aucun quai n'est disponible
    Étant donné une commande "CMD125" est prête à être livrée pour le client "C003"
    Et aucun quai n'est disponible
    Quand le client "C003" arrive à la borne et saisit son numéro de client
    Alors un message indique qu'aucun quai n'est disponible pour le retrait
    Et le quai n'est pas assigné
    Et aucun ticket n'est émis

  Scénario: Le client saisit un numéro de client invalide
    Quand le client "C999" arrive à la borne et saisit son numéro de client
    Alors un message indique que le numéro de client "C999" est invalide
    Et le quai n'est pas assigné
    Et aucun ticket n'est émis

  Scénario: Le client arrive à la borne sans numéro de client
    Quand un client arrive à la borne sans saisir de numéro de client
    Alors un message indique que le numéro de client est requis
    Et le quai n'est pas assigné
    Et aucun ticket n'est émis

  Scénario: Unicité des codes-barres émis
    Étant donné une commande "CMD201" est prête à être livrée pour le client "C010"
    Et une commande "CMD202" est prête à être livrée pour le client "C011"
    Et des quais numéros "3" et "4" sont disponibles
    Quand le client "C010" arrive à la borne et saisit son numéro de client
    Et le client "C011" arrive à la borne et saisit son numéro de client
    Alors deux tickets sont émis pour "C010" et "C011"
    Et les codes-barres des deux tickets sont distincts