# Vérifications de cette adaptation

Vérifications exécutées le 6 décembre 2026 avec Java 21. Commande Maven : `mvnw.cmd -B -ntp test` dans chaque module (le wrapper fourni par un autre projet est utilisé pour le POM racine sans wrapper de ecom-ms-app).

## Résultats Maven

### common-api

- Résultat : succès.
- Tests run: 1, Failures: 0, Errors: 0, Skipped: 0

### customer-service

- Résultat : échec / vérification bloquée.
- Cause identifiée : MySQL local indisponible ; Hibernate ne peut pas déterminer le dialecte sans métadonnées JDBC.
- Tests run: 1, Failures: 0, Errors: 1, Skipped: 0

```text
[ERROR] Tests run: 1, Failures: 0, Errors: 1, Skipped: 0, Time elapsed: 13.91 s <<< FAILURE! -- in io.github.abdoheddaya.customerservice.CustomerServiceApplicationTests
[ERROR] io.github.abdoheddaya.customerservice.CustomerServiceApplicationTests.contextLoads -- Time elapsed: 0.018 s <<< ERROR!
[ERROR] Errors:
[ERROR]   CustomerServiceApplicationTests.contextLoads ╗ IllegalState Failed to load ApplicationContext for [WebMergedContextConfiguration@7ea8224b testClass = io.github.abdoheddaya.customerservice.CustomerServiceApplicationTests, locations = [], classes = [io.github.abdoheddaya.customerservice.CustomerServiceApplication], contextInitializerClasses = [], activeProfiles = [], propertySourceDescriptors = [], propertySourceProperties = ["org.springframework.boot.test.context.SpringBootTestContextBootstrapper=true"], contextCustomizers = [org.springframework.boot.test.context.filter.ExcludeFilterContextCustomizer@6f3187b0, org.springframework.boot.test.json.DuplicateJsonObjectContextCustomizerFactory$DuplicateJsonObjectContextCustomizer@42e25b0b, org.springframework.boot.test.mock.mockito.MockitoContextCustomizer@0, org.springframework.boot.test.web.client.TestRestTemplateContextCustomizer@5f0fd5a0, org.springframework.boot.test.web.reactor.netty.DisableReactorResourceFactoryGlobalResourcesContextCustomizerFactory$DisableReactorResourceFactoryGlobalResourcesContextCustomizerCustomizer@bb9e6dc, org.springframework.boot.test.autoconfigure.OnFailureConditionReportContextCustomizerFactory$OnFailureConditionReportContextCustomizer@1cd629b3, org.springframework.boot.test.autoconfigure.actuate.observability.ObservabilityContextCustomizerFactory$DisableObservabilityContextCustomizer@1f, org.springframework.boot.test.autoconfigure.properties.PropertyMappingContextCustomizer@0, org.springframework.boot.test.autoconfigure.web.servlet.WebDriverContextCustomizer@6b6776cb, org.springframework.test.context.support.DynamicPropertiesContextCustomizer@0, org.springframework.boot.test.context.SpringBootTestAnnotation@482ef6a9], resourceBasePath = "src/main/webapp", contextLoader = org.springframework.boot.test.context.SpringBootContextLoader, parent = null]
```

### discovery-service

- Résultat : succès.
- Tests run: 1, Failures: 0, Errors: 0, Skipped: 0

### inventory-service

- Résultat : échec / vérification bloquée.
- Cause identifiée : MalformedInputException lors de la copie filtrée de application.properties : encodage source incompatible avec celui attendu par Maven. Le fichier de ressources est inchangé par cette adaptation.

```text
[ERROR] BUILD FAILURE
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-resources-plugin:3.3.1:resources (default-resources) on project inventory-service: filtering <dépôt>\inventory-service\src\main\resources\application.properties to <dépôt>\inventory-service\target\classes\application.properties failed with MalformedInputException: Input length = 1 -> [Help 1]
[ERROR]
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
```

### Order-Service

- Résultat : échec / vérification bloquée.
- Cause identifiée : MalformedInputException lors de la copie filtrée de application.properties : encodage source incompatible avec celui attendu par Maven. Le fichier de ressources est inchangé par cette adaptation.

```text
[ERROR] BUILD FAILURE
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-resources-plugin:3.3.1:resources (default-resources) on project order-service: filtering <dépôt>\Order-Service\src\main\resources\application.properties to <dépôt>\Order-Service\target\classes\application.properties failed with MalformedInputException: Input length = 1 -> [Help 1]
[ERROR]
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
```

### root

- Résultat : succès.
- Tests run: 1, Failures: 0, Errors: 0, Skipped: 0

## Contrôles statiques et limites

- Cohérence des chemins et des espaces de noms Java, XML des POM, liens locaux Markdown et `git diff --check` : succès.
- Maven Wrapper et ses avis de tiers : inchangés.
- Historique d’origine conservé ; seules les modifications de cette adaptation sont attribuées au responsable du dépôt.
- Les dépendances externes, les versions de frameworks et la logique métier n’ont pas été mises à niveau dans le cadre de cette adaptation.
- `docker compose config --quiet` : succès ; avertissement de clé `version` obsolète pour Kafka.
- Le moteur Docker local est arrêté : aucun scénario fonctionnel complet avec conteneurs n’a été validé.
- Les captures historiques sont retirées de la version courante pour éviter la republication de données personnelles et de secrets de démonstration. Elles restent dans l’historique conservé ; révoquer tout identifiant réel qui y aurait figuré.
- Aucune licence de projet trouvée ni licence ajoutée : publication sur la base de l’autorisation déclarée.
- Le dépôt de destination ne présentait aucune référence Git avant l’import.

Le fichier `OrderQueryHandler.java` a aussi été déplacé de `query/queries` vers `query/handlers` pour correspondre à son package déclaré.
