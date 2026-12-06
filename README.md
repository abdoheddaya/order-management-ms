# order-management-ms

Gestion de commandes en microservices avec CQRS, Axon, Eureka et MySQL.

Dépôt : [abdoheddaya/order-management-ms](https://github.com/abdoheddaya/order-management-ms).

Ce dépôt reprend un projet existant avec autorisation. Les nouveaux commits décrivent l'import de cette version et sa documentation ; ils ne revendiquent pas la création du code d'origine. Les anciens commits et leurs auteurs sont conservés dans [la branche d'archive](https://github.com/abdoheddaya/order-management-ms/tree/archive/history-before-import-20261206215103). Voir [PROVENANCE.md](PROVENANCE.md).

## Prérequis et exécution

- JDK 21 recommandé ; les versions Java déclarées dans chaque pom.xml restent inchangées.
- Maven Wrapper fourni dans chaque service (pas besoin de Maven global).
- Docker Compose pour les dépendances lorsque le dépôt fournit un fichier compose.

Démarrer les services de compose.yml avec `docker compose up -d`, puis Eureka et les services métier. Java 21 est nécessaire pour les services métier.

Exécuter chaque service dans un terminal distinct, depuis son propre dossier :

```sh
# discovery-service
cd discovery-service
# Windows : .\mvnw.cmd test
./mvnw test
./mvnw spring-boot:run
# Après arrêt du service, revenir à la racine avant de choisir un autre service.

# customer-service
cd customer-service
# Windows : .\mvnw.cmd test
./mvnw test
./mvnw spring-boot:run
# Après arrêt du service, revenir à la racine avant de choisir un autre service.

# inventory-service
cd inventory-service
# Windows : .\mvnw.cmd test
./mvnw test
./mvnw spring-boot:run
# Après arrêt du service, revenir à la racine avant de choisir un autre service.

# Order-Service
cd Order-Service
# Windows : .\mvnw.cmd test
./mvnw test
./mvnw spring-boot:run
# Après arrêt du service, revenir à la racine avant de choisir un autre service.

# common-api
cd common-api
# Windows : .\mvnw.cmd test
./mvnw test
./mvnw spring-boot:run
# Après arrêt du service, revenir à la racine avant de choisir un autre service.
```

## Tests automatisés sans infrastructure

Dans chaque service, lancer `.\mvnw.cmd test` sous Windows ou `./mvnw test`
sous Linux/macOS. Les tests des trois services métier activent le profil `test` :
H2 en mémoire, découverte et connexion Axon Server désactivées. Cela ne modifie
pas la configuration de développement MySQL/Axon. Les fichiers de configuration
de l'inventaire et des commandes sont désormais encodés en UTF-8.

Les tests avec H2 ne remplacent pas les vérifications d'intégration avec MySQL,
Eureka et Axon Server.

Les réponses de listes internes aux requêtes Axon utilisent des enveloppes typées
afin de conserver le type de leurs éléments après sérialisation JSON. Les API HTTP
continuent de retourner les mêmes tableaux JSON.

## Droits et limites

Aucune licence de projet n'est fournie dans le dépôt source inspecté. Cette adaptation est publiée sur la base de l'autorisation de reprise, modification et publication déclarée par le responsable de ce dépôt. Elle n'ajoute aucune licence ni autorisation générale de réutilisation. Les avis de tiers restent applicables.

Les captures historiques ont été retirées de cette version pour ne pas republier de données personnelles ni de secrets de démonstration. Elles restent présentes dans l'historique archivé ; tout identifiant réel qui y aurait figuré doit être révoqué ou renouvelé.

Les identifiants et mots de passe de démonstration ne conviennent pas à la production. Le changement des espaces de noms Java peut rendre incompatibles d'anciens événements Axon sérialisés : utiliser un environnement de démonstration neuf ou prévoir une migration explicite, sans effacer les données existantes.
