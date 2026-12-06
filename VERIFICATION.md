# Vérifications après corrections

Vérifications exécutées le 6 décembre 2026 avec Java 21, Node.js 22 et Docker Desktop démarré.

## Corrections

Profils de test H2 isolés pour les trois services métier ; fichiers de configuration inventaire/commandes convertis de Windows-1252 en UTF-8. Configuration MySQL/Axon de développement conservée. Réponses internes Axon de listes encapsulées dans des types explicites pour conserver le type des éléments après sérialisation JSON ; format des API HTTP inchangé. Test de régression du round-trip JSON des catégories ajouté.

## Tests Maven

Commande : `mvnw.cmd -B -ntp test`, exécutée dans chaque module.

| Module | Résultat | Tests |
|---|---|---|
| common-api | Succès | 1, Failures: 0, Errors: 0, Skipped: 0 |
| customer-service | Succès | 1, Failures: 0, Errors: 0, Skipped: 0 |
| discovery-service | Succès | 1, Failures: 0, Errors: 0, Skipped: 0 |
| inventory-service | Succès | 2, Failures: 0, Errors: 0, Skipped: 0 |
| Order-Service | Succès | 1, Failures: 0, Errors: 0, Skipped: 0 |
| root | Succès | 1, Failures: 0, Errors: 0, Skipped: 0 |

## Vérifications avec services réels

- MySQL + Axon Server + Eureka: customer/category/product/order creation and query projections verified

Les conteneurs de vérification sont isolés des projets existants. Ports utilisés : PostgreSQL 15432, MySQL 13306, Axon 18124/18024, Kafka 19092, Keycloak 18080. Les applications sont lancées avec des surcharges locales de ports et de connexions ; les bases existantes ne sont pas modifiées.

## Portée et limites

Les tests autonomes ne remplacent pas les scénarios avec services réels. Les scénarios ci-dessus sont des tests de bon fonctionnement ciblés, pas une validation exhaustive de tous les cas métier, de la charge ni du déploiement en production. Aucun test navigateur de bout en bout n’a été exécuté.

Historique d’origine conservé sur la branche d’archive ; avis tiers conservés. Aucune licence nouvelle ajoutée. Les identifiants du realm Keycloak importé sont des données publiques de démonstration locale, jamais à réutiliser en production. Les anciennes captures restent dans l’historique ; révoquer tout secret réel qui y aurait figuré.

## Nouvel import de main

La branche principale utilise désormais deux nouveaux commits d'import et de documentation. L'ancien historique est intégralement conservé sur [archive/history-before-import-20261206215103](https://github.com/abdoheddaya/order-management-ms/tree/archive/history-before-import-20261206215103), au commit `d201875a05f9c0dde978e6d9aa5b6bdc453312fb`. Ce changement ne modifie pas le code validé ci-dessus et ne réattribue aucun ancien commit.
