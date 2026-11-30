# SEG2505 – Laboratoire 10 : CI/CD avec CircleCI

Application Android minimaliste (Java, modèle « Bottom Navigation Views Activity ») utilisée pour mettre en place un pipeline CI/CD CircleCI.

- `app/src/test` : tests unitaires JUnit (exécutés par CircleCI à chaque push)
- `app/src/androidTest` : tests instrumentés Espresso (exécutés sur l'émulateur)
- `.circleci/config.yml` : définition du pipeline
