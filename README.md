# ClientTCP

Partie client du TP Socket TCP et JDBC. Une fenêtre Swing affiche les étudiants envoyés par le serveur et permet d'en chercher un par son ID. Le serveur est dans [Projet_Java_Bouabid](https://github.com/SALVATOR69/Projet_Java_Bouabid).

![Recherche de l'étudiant 2](docs/capture-ihmclient.png)

## Lancer le client

1. Démarrer d'abord `ServeurTCP` (port 5000).
2. Ouvrir ce projet dans NetBeans avec un JDK 17 ou plus.
3. Lancer `view/IHMClient`. Le tableau se remplit à l'ouverture.

`tests/TestClientTCP` fait la même demande en console, sans la fenêtre.

## Paquetages

- `entite` : les mêmes classes que sur le serveur. Si vous en modifiez une, copiez-la aussi dans l'autre projet.
- `couchetcp` : `Client` envoie une commande et retourne l'objet reçu
- `tests` : le test en console
- `view` : la fenêtre `IHMClient`
