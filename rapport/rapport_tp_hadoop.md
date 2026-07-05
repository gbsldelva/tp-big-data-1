# Rapport TP Hadoop
# MapReduce et HDFS

## Informations générales
- Nom et prénom :
- Binôme :
- Groupe / promotion : M2 MIAGE 2025-2026
- Date : 05/07/2026
- Sujet : TP Hadoop - WordCount, combiner, reducers et analyse Flickr

---

## 1. Introduction

Ce TP avait pour objectif de découvrir les bases de Hadoop et du modèle MapReduce à travers plusieurs manipulations progressives. L’idée générale était de comprendre le rôle de HDFS, d’exécuter un programme WordCount, puis d’observer l’effet d’optimisations classiques comme le combiner et le nombre de reducers.

Les points travaillés au cours du TP sont les suivants :

- mise en place d’un cluster HDFS sous Docker ;
- exécution locale d’un programme MapReduce WordCount ;
- traitement de données stockées dans HDFS ;
- ajout d’un combiner ;
- utilisation de trois reducers ;
- analyse de métadonnées Flickr par pays.

Chaque partie du rapport présente l’objectif, les commandes utilisées, le résultat obtenu et une courte conclusion.

---

## 2. Mise en place du cluster HDFS

### 2.1 Objectif

L’objectif était de construire une image Docker Hadoop, puis de vérifier que le cluster HDFS pouvait être démarré correctement.

### 2.2 Étapes réalisées

1. Construction de l’image Docker.
2. Lancement du conteneur Hadoop.
3. Formatage du NameNode.
4. Démarrage du NameNode et d’un DataNode.
5. Vérification du fonctionnement du cluster.

### 2.3 Commandes utilisées

La construction de l’image a été réalisée depuis la racine du projet avec la commande suivante :

```bash
docker build -f rapport/Dockerfile -t "hadoop-test:0.1" -t "hadoop-test" .
```

Une fois l’image construite, le cluster a été lancé à l’intérieur d’un conteneur avec les commandes suivantes :

```bash
docker run -ti -p 8000:9870 hadoop-test bash
/opt/hadoop/bin/hadoop namenode -format
/opt/hadoop/bin/hadoop namenode
```

Pour ajouter un DataNode, un second conteneur peut être démarré avec :

```bash
docker run -ti hadoop-test bash
/opt/hadoop/bin/hadoop datanode
```

### 2.4 Résultat observé

L’image Docker a bien été construite et le cluster a pu être démarré. La commande `docker images` confirmait la présence de l’image Hadoop en local.

### 2.5 Capture d’écran

La capture attendue peut montrer soit la sortie de la build Docker, soit la liste des images disponibles après la construction.

Exemple d’emplacement :

![Capture 1 - Construction de l’image Hadoop](images/01-cluster-hdfs.png)

### 2.6 Conclusion

Cette première étape a permis de valider l’environnement Hadoop sous Docker et de préparer le reste du TP.

---

## 3. Exécution locale du programme WordCount

### 3.1 Objectif

Le but était de tester localement un programme MapReduce simple chargé de compter les occurrences de chaque mot dans un fichier texte.

### 3.2 Principe du programme

Le programme repose sur deux briques classiques :

- un Mapper qui transforme chaque mot en une paire `(mot, 1)` ;
- un Reducer qui additionne toutes les valeurs associées à une même clé.

### 3.3 Fichier de test utilisé

Un petit fichier texte a été utilisé pour valider le comportement du programme avant l’exécution sur HDFS.

Exemple de contenu :

```text
bonjour hadoop
bonjour mapreduce
hadoop est simple
```

### 3.4 Résultat observé

La sortie attendue est du type :

```text
bonjour 2
hadoop 2
mapreduce 1
est 1
simple 1
```

### 3.5 Capture d’écran

La capture doit montrer la commande exécutée et le résultat obtenu dans le terminal.

Exemple d’emplacement :

![Capture 2 - Exécution locale du WordCount](images/02-wordcount-local.png)

### 3.6 Conclusion

Cette exécution locale a permis de valider le fonctionnement général du programme avant son lancement sur le cluster.

---

## 4. Tests sur HDFS

### 4.1 Objectif

Le but était de vérifier que le programme pouvait traiter des données stockées dans HDFS.

### 4.2 Étapes réalisées

1. Création du répertoire `/data` dans HDFS.
2. Copie des fichiers des Misérables dans ce répertoire.
3. Vérification de la présence des fichiers.

### 4.3 Commandes utilisées

Les commandes suivantes ont été exécutées depuis le conteneur Hadoop :

```bash
docker exec -it 08c7de93ddf9 /bin/sh -lc 'export PATH=/opt/hadoop/bin:/opt/hadoop/sbin:$PATH; hdfs --daemon start datanode'
docker exec -it 08c7de93ddf9 /bin/sh -lc 'export PATH=/opt/hadoop/bin:/opt/hadoop/sbin:$PATH; hdfs dfs -mkdir -p /data'
docker exec -it 08c7de93ddf9 /bin/sh -lc 'export PATH=/opt/hadoop/bin:/opt/hadoop/sbin:$PATH; hdfs dfs -put /tmp/miserables /data/'
docker exec -it 08c7de93ddf9 /bin/sh -lc 'export PATH=/opt/hadoop/bin:/opt/hadoop/sbin:$PATH; hdfs dfs -ls /data'
```

### 4.4 Résultat observé

Les fichiers ont bien été copiés dans HDFS et étaient prêts à être traités par le programme MapReduce.

### 4.5 Capture d’écran

La capture doit montrer la présence des fichiers dans le répertoire `/data`.

Exemple d’emplacement :

![Capture 3 - Données stockées dans HDFS](images/03-hdfs-data.png)

### 4.6 Conclusion

Cette étape a confirmé que Hadoop lit bien les données depuis HDFS et non depuis le système local.

---

## 5. Exécution du WordCount sur le cluster

### 5.1 Objectif

Le but était de lancer le programme WordCount sur l’ensemble des fichiers des Misérables stockés dans HDFS.

### 5.2 Commande exécutée

La commande réellement exécutée dans le conteneur Hadoop a été la suivante :

```bash
docker exec -it 08c7de93ddf9 /bin/sh -lc 'export PATH=/opt/hadoop/bin:/opt/hadoop/sbin:$PATH; hdfs dfs -rm -r /output; hadoop jar /tmp/wordcount-jar/wordcount.jar Question0_0 /data/miserables /output; hdfs dfs -ls /output; hdfs dfs -cat /output/part-r-00000 | head -20'
```

### 5.3 Résultat observé

Le job a bien fonctionné sur la machine de la fac via YARN. Hadoop a traité les cinq fichiers d'entrée puis a produit un fichier de sortie.

Compteurs observés :

- `Map input records = 52711`
- `Map output records = 443310`
- `Combine input records = 443310`
- `Combine output records = 50899`
- `Reduce input groups = 25896`
- `Reduce input records = 50899`
- `Reduce output records = 25896`

Extrait du résultat :

```text
abaissait       7
abaisse 1
abaissent       2
abandon 1
abandonner      1
```

Note : lors de la première exécution en local (Docker), un répertoire en double `/data/miserables/miserables` était présent dans HDFS et avait bloqué le job. Il a été supprimé avant de relancer.

### 5.4 Questions liées aux compteurs

#### Question 1 : Que signifie Map input records ?

C’est le nombre d’enregistrements lus par le Mapper.

#### Question 2 : Que signifie Map output records ?

C’est le nombre de paires produites par le Mapper.

#### Question 3 : Quel est le lien entre Map output records et Reduce input records ?

Les sorties du Mapper deviennent les entrées du Reducer après le shuffle et le tri.

#### Question 4 : Que signifie Reduce input groups ?

C’est le nombre de groupes distincts de clés traités par le Reducer.

### 5.5 Capture d’écran

La capture attendue doit montrer les logs d’exécution du job Hadoop ou les compteurs affichés à la fin du traitement.

Exemple d’emplacement :

![Capture 4 - Logs et compteurs du job Hadoop](images/04-job-wordcount.png)

### 5.6 Conclusion

Cette exécution a confirmé que le programme fonctionne correctement sur un vrai environnement Hadoop.

---

## 6. Ajout d’un combiner

### 6.1 Objectif

Le but était de réduire la quantité de données envoyées au Reducer en effectuant une agrégation locale dans les Mappers.

### 6.2 Modification apportée

Le programme a été modifié avec la ligne suivante :

```java
job.setCombinerClass(MyReducer.class);
```

### 6.3 Commande exécutée

Le job a été recompilé puis exécuté dans le conteneur Hadoop avec le combiner activé.

### 6.4 Résultats observés

Le programme a continué de fonctionner normalement, et les compteurs ont montré que le combiner a bien participé au traitement.

Extraits des compteurs observés :

- `Map input records = 68601`
- `Map output records = 573870`
- `Combine input records = 573870`
- `Combine output records = 64420`
- `Reduce input groups = 29366`
- `Reduce input records = 64420`

Le mot le plus fréquent dans Les Misérables obtenu dans cette exécution est `a`, avec `2762` occurrences.

### 6.5 Questions à traiter

#### Question 1 : Quels compteurs permettent de vérifier que le combiner a fonctionné ?

Les compteurs les plus utiles sont `Combine input records` et `Combine output records`. Une baisse nette entre ces deux valeurs montre que le combiner a réduit le volume de données intermédiaires.

#### Question 2 : Quel gain apporte le combiner ?

Le combiner diminue le nombre de paires clé-valeur envoyées au shuffle, ce qui réduit le trafic réseau et la charge du Reducer.

#### Question 3 : Quel est le mot le plus utilisé dans Les Misérables ?

Le mot le plus fréquent observé est `a`.

### 6.6 Capture d’écran

La capture doit montrer la sortie obtenue avec le combiner ou les compteurs associés à l’exécution.

Exemple d’emplacement :

![Capture 5 - Résultat avec combiner](images/05-combiner.png)

### 6.7 Conclusion

Le combiner améliore l’efficacité du traitement en réduisant la quantité de données transférées entre les tâches Map et Reduce.

---

## 7. Utilisation de 3 reducers

### 7.1 Objectif

Le but était d’observer la différence de comportement lorsque plusieurs reducers sont utilisés au lieu d’un seul.

### 7.2 Modification apportée

Le programme a été modifié avec :

```java
job.setNumReduceTasks(3);
```

### 7.3 Résultat observé

La commande suivante a été exécutée sur la machine de la fac :

```bash
cd ~/tp-hadoop
export PATH=/usr/local/hadoop/bin:/usr/local/hadoop/sbin:$PATH
hdfs dfs -rm -r /output_3reducers || true
hadoop jar Question0_0.jar Question0_0 /data/miserables /output_3reducers
hdfs dfs -ls /output_3reducers
```

Le job s’est exécuté avec succès sur YARN. Le répertoire de sortie contenait bien trois fichiers correspondant aux trois reducers :

```text
Found 4 items
-rw-r--r--   3 abdramaa supergroup          0 2026-07-05 17:15 /output_3reducers/_SUCCESS
-rw-r--r--   3 abdramaa supergroup      97574 2026-07-05 17:15 /output_3reducers/part-r-00000
-rw-r--r--   3 abdramaa supergroup      98694 2026-07-05 17:15 /output_3reducers/part-r-00001
-rw-r--r--   3 abdramaa supergroup      98642 2026-07-05 17:15 /output_3reducers/part-r-00002
```

### 7.4 Explication

Cette différence s'explique par le fonctionnement du **partitioner** de Hadoop. Par défaut, chaque clé est assignée à un reducer selon la formule `hash(clé) % numReduceTasks`. Chaque reducer traite donc un sous-ensemble des clés et écrit son propre fichier de sortie (`part-r-00000`, `part-r-00001`, `part-r-00002`). Les fichiers de sortie ne sont pas triés entre eux, mais chaque fichier est trié en interne.

### 7.5 Capture d’écran

La capture doit montrer le listing HDFS du répertoire `/output_3reducers` après l’exécution avec trois reducers, avec les trois fichiers `part-r-00000`, `part-r-00001` et `part-r-00002` visibles.

Exemple d’emplacement :

![Capture 6 - Résultats avec 3 reducers](images/06-3-reducers.png)

### 7.6 Conclusion

L’utilisation de plusieurs reducers permet de paralléliser davantage la phase de réduction et de produire plusieurs fichiers de sortie, un par reducer.

---

## 8. Analyse des tags Flickr par pays

### 8.1 Objectif

Le but était d’analyser des métadonnées Flickr afin d’identifier les tags les plus utilisés par pays.

### 8.2 Méthode utilisée

Le programme :

- lit chaque ligne du fichier Flickr ;
- retrouve le pays à partir des coordonnées ;
- utilise le pays comme clé ;
- conserve les tags les plus fréquents grâce à une structure en mémoire.

### 8.3 Structure logicielle

Les classes principales sont :

- `Question3_1.java` pour la version de base ;
- `Question3_2.java` pour la version avec combiner ;
- `Country.java` pour retrouver le pays ;
- `StringAndInt.java` pour stocker un tag et son nombre d’occurrences.

### 8.4 Résultat observé

Le job a été exécuté avec succès sur la machine de la fac avec `K = 10`. Extrait du fichier de sortie :

```text
AG      amazigh culture 3
AG      hoggar  3
AG      الجزائر 3
AG      الطوارق 3
AG      الهقار  3
BN      ghana   7
BN      lab     5
BN      africa  2
BN      idds    2
ML      mercado tombuctú        1
ML      mezquita        1
ML      nomad   1
```

Chaque ligne indique le code pays, le tag associé et son nombre d'occurrences. Les résultats confirment que le programme identifie bien les tags les plus fréquents par pays.

### 8.5 Capture d’écran

La capture finale doit montrer un extrait du résultat obtenu lors de l’analyse des métadonnées Flickr par pays.

Exemple d’emplacement :

![Capture 7 - Résultat du programme Flickr](images/07-flickr-result.png)

### 8.6 Conclusion

Cette partie montre comment appliquer MapReduce à un cas plus réaliste de traitement de données textuelles et de métadonnées.

---

## 9. Description des classes Java développées

### 9.1 Question0_0.java

Classe principale du WordCount. Elle contient deux classes internes :

- `MyMapper` : découpe chaque ligne en mots (en minuscules, en ignorant la ponctuation) et émet la paire `(mot, 1)` pour chaque mot.
- `MyReducer` : additionne toutes les valeurs associées à un même mot et écrit le résultat final.

Deux modifications ont été apportées au cours du TP :

```java
// Ajout du combiner (section 6)
job.setCombinerClass(MyReducer.class);

// Passage à 3 reducers (section 7)
job.setNumReduceTasks(3);
```

### 9.2 Question3_1.java

Programme MapReduce pour l'analyse des tags Flickr, version de base. Elle contient :

- `MyMapper` : lit chaque ligne du fichier Flickr, extrait les tags (colonne 8) et les coordonnées GPS (colonnes 10 et 11), utilise `Country.getCountryAt()` pour retrouver le pays, puis émet la paire `(pays, tag)`.
- `MyReducer` : regroupe les tags par pays, compte les occurrences de chaque tag et conserve les `K` tags les plus fréquents à l'aide d'une `MinMaxPriorityQueue`. Le paramètre `K` est passé en argument (`flickr.topk`).

### 9.3 Question3_2.java

Version améliorée de `Question3_1` avec un combiner. Elle contient :

- `MyMapper` : même logique que dans `Question3_1`, mais émet des paires `(pays, StringAndInt)` au lieu de `(pays, Text)`, ce qui permet au combiner de travailler sur des objets déjà agrégables.
- `MyCombiner` : agrège localement les tags par pays avant l'envoi au Reducer, ce qui réduit le volume de données shufflées.
- `MyReducer` : même logique que dans `Question3_1` mais travaille sur des `StringAndInt` déjà partiellement agrégés.

### 9.4 Country.java (fournie)

Classe utilitaire fournie dans le TP. Elle expose la méthode statique `Country.getCountryAt(latitude, longitude)` qui retourne le pays correspondant à des coordonnées GPS, ou `null` si aucun pays n'est trouvé.

### 9.5 StringAndInt.java (fournie)

Classe utilitaire fournie dans le TP. Elle implémente `Writable` et associe une chaîne de caractères (le tag) à un entier (le compteur). Elle est utilisée comme type de valeur intermédiaire dans `Question3_2` pour permettre l'agrégation dans le combiner.

---

## 10. Conclusion générale

Ce TP a permis de mettre en pratique les concepts fondamentaux de Hadoop et de MapReduce.

Les points principaux retenus sont :

- l’utilisation de HDFS pour stocker des données distribuées ;
- l’écriture d’un programme MapReduce simple ;
- l’intérêt du combiner pour réduire le volume de données intermédiaires ;
- l’influence du nombre de reducers sur la sortie ;
- l’application de ces principes à un problème concret d’analyse de données.

Ce travail a donc permis de mieux comprendre la logique du traitement distribué et l’intérêt de l’architecture Hadoop.

---

## 10. Récapitulatif des captures à insérer

- `images/01-cluster-hdfs.png` : construction de l’image Hadoop ;
- `images/02-wordcount-local.png` : exécution locale du WordCount ;
- `images/03-hdfs-data.png` : données stockées dans HDFS ;
- `images/04-job-wordcount.png` : logs et compteurs du job Hadoop ;
- `images/05-combiner.png` : exécution avec combiner ;
- `images/06-3-reducers.png` : exécution avec trois reducers ;
- `images/07-flickr-result.png` : résultat du programme Flickr.
