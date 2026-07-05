# Résumé global des demandes et de l'accompagnement IA

## Métadonnées

- Date de synthèse : 2026-07-05
- Workspace principal : `C:\Users\gabriel.delva\Documents\Alternance\UGA\Big data\TP Hadoop`
- Contexte : TP Hadoop / MapReduce avec cluster HDFS local sous Podman et développement Java local

## Objectif général exprimé

L'objectif a été de construire progressivement un environnement de travail complet pour le TP Hadoop, puis de documenter et amorcer la partie code de manière exploitable pour le rendu final.

## Principales demandes formulées

### 1. Clarifier les attentes du TP

Demande :

- décrire clairement les attentes du TP ;
- remplir `progress/plan.md` ;
- ajouter au besoin d'autres fichiers dans `progress` pour structurer l'avancement.

Réponse apportée :

- lecture du sujet PDF ;
- synthèse des livrables, des questions à traiter et de l'ordre de travail ;
- création de fichiers de suivi dans `progress`.

### 2. Adapter le sujet à l'environnement personnel

Contraintes exprimées :

- utilisation de Hadoop `3.5.0` au lieu de la version mentionnée dans le sujet ;
- utilisation de Podman à la place de Docker.

Réponse apportée :

- construction d'un `Containerfile` compatible Podman ;
- adaptation des fichiers `core-site.xml` et `hdfs-site.xml` ;
- prise en compte d'un certificat d'entreprise pour le téléchargement sécurisé de Hadoop.

### 3. Construire et démarrer le cluster HDFS

Demande :

- générer le `Containerfile` Podman ;
- fournir les commandes à exécuter dans l'ordre ;
- expliquer l'accès à l'interface graphique ;
- documenter les bonnes pratiques de démarrage et d'arrêt.

Réponse apportée :

- création du `Containerfile` ;
- correction des problèmes TLS liés au certificat Zscaler ;
- construction réussie de l'image `hadoop-test` ;
- démarrage validé de `1` NameNode et `3` DataNodes ;
- validation de l'interface du NameNode sur `http://localhost:8000` ;
- documentation des commandes et des bonnes pratiques dans `progress`.

### 4. Mettre à jour le plan au fur et à mesure

Demande :

- mettre à jour le plan après validation du cluster ;
- refléter l'état réel du projet.

Réponse apportée :

- mise à jour de `plan.md` ;
- mise à jour de `checklist-avancement.md` ;
- ajout d'un état courant du projet et des preuves déjà obtenues.

### 5. Scanner la partie code Java

Demande :

- faire un premier scan du dossier Java ;
- établir un plan de travail avant d'implémenter.

Réponse apportée :

- identification du projet Eclipse `TPIntroHadoop` ;
- repérage des fichiers `Question0_0.java`, `Country.java`, `flickrSample.txt`, `flickrSpecs.txt` ;
- vérification de la présence des tomes des Misérables ;
- production d'un fichier de synthèse dédié au scan du code.

### 6. Passer à l'implémentation du premier programme

Demande implicite :

- poursuivre les prochaines étapes après extraction du projet ;
- charger les données dans HDFS ;
- commencer la partie code.

Réponse apportée :

- import du dossier `miserables` dans HDFS sous `/data/miserables` ;
- implémentation d'un `WordCount` dans `Question0_0.java` ;
- compilation réussie du code ;
- validation locale dans le conteneur Linux ;
- exécution réussie sur HDFS avec sortie dans `/data/wordcount-q0`.

### 7. Produire un rapport par question

Demande :

- créer un fichier séparé pour chaque question ;
- expliquer le code, le lancement et la vérification dans HDFS.

Réponse apportée :

- création d'un dossier `progress/rapports-questions/` ;
- rédaction des rapports `00`, `21`, `23` ;
- préparation de gabarits pour les questions `24`, `25`, `31`, `32`.

### 8. Comprendre les problèmes Windows / VS Code / dépendances Java

Demande :

- expliquer pourquoi les tests locaux Windows ont échoué ;
- expliquer comment configurer VS Code pour résoudre les imports `org.apache` ;
- discuter du passage à des bibliothèques Hadoop plus récentes.

Réponse apportée :

- explication que le problème d'exécution locale venait du runtime Hadoop ancien et de son comportement sous Windows ;
- distinction entre compilation locale et exécution locale Hadoop ;
- ajout d'une configuration `.vscode/settings.json` pour pointer vers les sources, la sortie et les bibliothèques ;
- clarification que les libs du projet fourni sont en Hadoop `2.2.0`, alors que le cluster tourne en `3.5.0`.

## Décisions techniques prises pendant l'accompagnement

- conserver Podman comme environnement cluster local ;
- utiliser Hadoop `3.5.0` pour la partie cluster ;
- garder le projet Java fourni comme point de départ pédagogique ;
- développer localement le code Java, mais valider l'exécution Hadoop dans un environnement Linux ;
- produire un suivi écrit dans `progress` à chaque étape importante.

## Fichiers de suivi produits ou enrichis

- `progress/plan.md`
- `progress/attentes-claires.md`
- `progress/checklist-avancement.md`
- `progress/bonnes-pratiques-cluster.md`
- `progress/scan-code-java.md`
- `progress/wordcount-q0-notes.md`
- `progress/rapports-questions/index.md`
- `progress/rapports-questions/00-cluster-hdfs.md`
- `progress/rapports-questions/21-wordcount-local.md`
- `progress/rapports-questions/23-wordcount-hdfs.md`
- `progress/rapports-questions/24-wordcount-combiner.md`
- `progress/rapports-questions/25-wordcount-3-reducers.md`
- `progress/rapports-questions/31-flickr-top-tags.md`
- `progress/rapports-questions/32-flickr-combiner.md`

## Etat courant du projet au moment de cette synthèse

- le cluster HDFS local est fonctionnel ;
- l'interface Web du NameNode est accessible ;
- `3` DataNodes sont enregistrés ;
- les données `miserables` sont présentes dans HDFS ;
- `Question0_0.java` implémente un premier `WordCount` ;
- le test local a été validé dans le conteneur Linux ;
- le job HDFS a été exécuté avec succès ;
- les rapports de rendu sont amorcés.

## Prochaines étapes naturelles

1. répondre explicitement aux questions d'analyse des compteurs de la partie 2.1 ;
2. implémenter la variante avec combiner ;
3. comparer les compteurs avant / après combiner ;
4. implémenter la variante avec `3` reducers ;
5. localiser ou ajouter `flickr.txt` ;
6. traiter les questions 3.1 et 3.2.

## Observation générale sur l'usage de l'IA

L'usage de l'IA a servi principalement à :

- lire et reformuler les consignes ;
- organiser le travail ;
- produire la documentation technique ;
- aider à la configuration du cluster ;
- amorcer et valider le premier programme Java ;
- structurer les rapports destinés au rendu.
