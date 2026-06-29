# Plan d'avancement du TP Hadoop / MapReduce

## 1. Cadre du TP

- Sujet : TP MapReduce M2 MIAGE 2025-2026.
- Rendu : une archive `.zip` ou `.tar.gz`.
- Date limite : `03/07/2026`.
- Envoi : par mail à `amadou.diarra@univ-grenoble-alpes.fr` avec `[TPHadoop]` au début du sujet et le binôme en copie.

## 2. Livrables attendus

L'archive finale doit contenir :

1. Un fichier PDF de compte rendu avec :
	- les réponses aux questions posées dans le sujet ;
	- la description et l'explication des codes sources produits.
2. Les sources Java du TP.
	- Le sujet demande un fichier par problème.
3. Les éléments utiles à la reproduction si nécessaire :
	- Dockerfile ou Containerfile ;
	- fichiers de configuration Hadoop ;
	- éventuellement scripts de lancement si cela facilite la démonstration.

## 3. Adaptations retenues pour ce dépôt

Le sujet parle de Docker et de Hadoop `3.4.1`, mais pour ce travail on part sur :

- Hadoop `3.5.0` :
  `https://downloads.apache.org/hadoop/core/stable/hadoop-3.5.0.tar.gz`
- Podman à la place de Docker.

Conséquence pratique :

- `Dockerfile` peut être remplacé par un `Containerfile`, ou garder un `Dockerfile` compatible Podman.
- Les commandes `docker build` et `docker run` deviennent `podman build` et `podman run`.
- Il faudra vérifier la publication de port pour l'interface NameNode, par exemple `-p 8000:9870`.

## 3bis. Etat actuel du projet

La partie infrastructure HDFS locale est maintenant fonctionnelle.

Etat validé :

- image `hadoop-test` construite avec succès via Podman ;
- certificat d'entreprise intégré dans l'image pour permettre le téléchargement HTTPS de Hadoop ;
- interface Web du NameNode accessible sur `http://localhost:8000` ;
- cluster HDFS démarré avec `1` NameNode et `3` DataNodes ;
- vérification `hdfs dfsadmin -report` réussie avec `3` DataNodes vivants ;
- capacité HDFS détectée et aucune erreur de réplication à ce stade.
- projet Java extrait dans le workspace ;
- dossier `miserables` chargé dans HDFS sous `/data/miserables` ;
- `Question0_0.java` implémenté comme premier `WordCount` et compilé avec succès.

Preuves déjà obtenues :

- `podman build -t hadoop-test:0.1 -t hadoop-test .` terminé avec succès ;
- `podman port namenode` confirme `9870/tcp -> 0.0.0.0:8000` ;
- `hdfs dfsadmin -report` montre `Live datanodes (3)` avec `datanode1`, `datanode2`, `datanode3`.

## 4. Ce qu'il faut réellement faire

### Partie 0. Mettre en place un cluster HDFS en conteneurs

Attentes minimales :

1. Construire une image Hadoop contenant :
	- un OS de base ;
	- Java 17 ;
	- Hadoop 3.5.0 téléchargé puis extrait dans `/opt` ;
	- un lien symbolique `/opt/hadoop` vers le répertoire versionné ;
	- les fichiers `core-site.xml` et `hdfs-site.xml` ;
	- les variables d'environnement `JAVA_HOME` et `HDFS_HOME`.
2. Démarrer un conteneur NameNode.
3. Formater puis lancer le NameNode.
4. Démarrer au moins deux conteneurs DataNode.
5. Vérifier graphiquement le cluster via l'interface Web du NameNode.
6. Tester HDFS avec quelques commandes vues en cours.

Adaptation Podman proposée :

- Build : `podman build -t hadoop-test:0.1 -t hadoop-test .`
- NameNode : `podman run -ti -p 8000:9870 hadoop-test bash`
- DataNodes : `podman run -ti hadoop-test bash`

Point d'attention : le sujet ne décrit pas toute l'orchestration réseau. Il faudra s'assurer que les conteneurs se voient bien entre eux, probablement via un réseau Podman dédié et des noms de conteneurs stables.

Etat : atteint. Le réseau et l'enregistrement des DataNodes sont maintenant validés.

### Partie 2. Prise en main Hadoop MapReduce

#### 2.1. Exécution locale

Il faut écrire un programme Java `WordCount` et le tester en local sur un petit fichier texte.

Objectifs :

- comprendre la structure minimale d'un job MapReduce ;
- vérifier le bon fonctionnement avant tout test cluster ;
- observer les compteurs Hadoop.

Questions auxquelles répondre dans le compte rendu :

1. Que signifient `Map input records` et `Map output records` ?
2. Quel lien existe entre `Map output records` et `Reduce input records` ?
3. Que signifie `Reduce input groups` ?

#### 2.2. Tests sur HDFS

Deux options sont prévues dans le sujet :

1. utiliser le cluster local en conteneurs ;
2. utiliser le cluster IM2AG.

Dans ce dépôt, la trajectoire prioritaire sera le cluster local Podman.

Actions attendues :

- créer `/data` dans HDFS ;
- y copier le dossier `miserables` ;
- vérifier la présence des données sur HDFS.

#### 2.3. Exécution sur cluster

Il faut :

1. exporter le projet Java en JAR ;
2. lancer le `WordCount` sur les 5 tomes des Misérables ;
3. conserver :
	- les traces d'exécution ;
	- le répertoire de sortie produit.

Question à traiter :

- retrouver le nombre de splits lus sur HDFS et identifier le compteur associé.

#### 2.4. Ajouter un combiner

Il faut modifier `WordCount` pour activer un combiner, relancer les tests et comparer avec l'exécution sans combiner.

Questions à traiter :

1. Quels compteurs montrent que le combiner a été utilisé ?
2. Quels compteurs permettent d'estimer le gain réel ?
3. Quel est le mot le plus utilisé dans Les Misérables ?

#### 2.5. Passer à 3 reducers

Il faut fixer `job.setNumReduceTasks(3)` puis comparer le répertoire de sortie avec celui de la partie 2.3.

Question à traiter :

- quelle différence observe-t-on dans les fichiers de sortie, et pourquoi ?

### Partie 3. Flickr top-tags par pays

#### 3.1. Mapper + Reducer

Il faut écrire un second programme MapReduce qui calcule les `K` tags les plus utilisés par pays à partir des données Flickr.

Attendus techniques :

- utiliser `Country` pour convertir des coordonnées en pays ;
- utiliser le code pays comme clé intermédiaire ;
- compter les occurrences de tags dans le reducer avec une `HashMap<String,Integer>` ;
- créer une classe `StringAndInt` séparée ;
- implémenter `Comparable<StringAndInt>` ;
- utiliser `MinMaxPriorityQueue<StringAndInt>` pour ne garder que les `K` meilleurs tags ;
- passer `K` en argument et le transmettre via `Configuration`.

#### 3.2. Variante avec combiner

Il faut ensuite :

1. adapter `StringAndInt` pour implémenter aussi `Writable` ;
2. écrire une variante du programme avec un combiner dédié ;
3. exécuter cette variante avec `K = 5` sur `/data/flickr.txt`.

Questions à traiter :

1. Quel devrait être le type des données intermédiaires pour permettre le combiner, au niveau sémantique et Java ?
2. Quels sont les tags les plus utilisés en France ?
3. La structure mémoire du reducer pose-t-elle un problème de passage à l'échelle ?

## 5. Ordre de travail conseillé

1. Valider l'environnement conteneur Hadoop 3.5.0 avec Podman.
2. Valider un cluster HDFS fonctionnel avec `1` NameNode + `3` DataNodes.
3. Charger les données du TP dans HDFS, en priorité `miserables` puis `flickr.txt`.
4. Implémenter et tester `WordCount` en local.
5. Générer le JAR et exécuter `WordCount` sur le cluster sans combiner.
6. Exécuter `WordCount` avec combiner.
7. Exécuter `WordCount` avec `3` reducers.
8. Implémenter le programme Flickr localement.
9. Ajouter la variante Flickr avec combiner.
10. Constituer le compte rendu final avec réponses, captures, résultats et explications de code.

## 6. Stratégie de production du rendu

Pour éviter un rendu incomplet, il faut conserver au fil du TP :

- les commandes exécutées ;
- les fichiers de configuration ;
- les sorties utiles ;
- les réponses aux questions au fur et à mesure ;
- les résultats comparatifs avant/après combiner et avant/après plusieurs reducers.

## 7. Fichiers à produire dans ce dossier progress

Fichiers recommandés :

- `plan.md` : vue d'ensemble du TP et ordre de travail.
- `attentes-claires.md` : synthèse très directe de ce qui sera évalué.
- `checklist-avancement.md` : suivi des tâches et des preuves à conserver.

## 8. Hypothèses et zones à confirmer

- L'archive Eclipse `TPIntroHadoop.zip` est maintenant présente dans `Code Java/materials_Hadoop/materials_Hadoop/`.
- Le projet fourni contient au minimum `Question0_0.java`, `Country.java`, `flickrSample.txt`, `flickrSpecs.txt` et les bibliothèques Hadoop nécessaires.
- Le fichier `flickr.txt` n'a pas encore été vu dans le workspace extrait actuel et devra être confirmé.
- Si Podman rootless pose des contraintes réseau ou de résolution de noms entre conteneurs, il faudra adapter le mode de lancement.

## 9. Prochaine étape concrète

La partie conteneur de base est validée. La prochaine étape est :

1. exécuter `WordCount` localement sur un petit fichier de test ;
2. relever les compteurs Hadoop demandés dans le sujet ;
3. préparer le JAR du projet ;
4. exécuter `WordCount` sur `/data/miserables` dans HDFS ;
5. conserver les traces et le répertoire de sortie avant d'ajouter le combiner.
