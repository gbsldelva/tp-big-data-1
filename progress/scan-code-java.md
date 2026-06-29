# Premier scan du dossier Code Java

## 1. Ce que contient actuellement le workspace

Le dossier transmis contient :

- une archive globale `materials_Hadoop.zip` ;
- un dossier extrait `materials_Hadoop/materials_Hadoop/` ;
- le sous-dossier `miserables/` avec les 5 tomes ;
- l'archive `TPIntroHadoop.zip`.

## 2. Ce que contient TPIntroHadoop.zip

Le projet fourni est un projet Eclipse Java nommé `TPIntroHadoop`.

Eléments confirmés dans l'archive :

- `.project` et `.classpath` ;
- un dossier `lib/` avec les dépendances Hadoop ;
- un dossier `src/` ;
- `src/Question0_0.java` ;
- `src/Country.java` ;
- `src/log4j.properties` ;
- `flickrSample.txt` ;
- `flickrSpecs.txt`.

## 3. Lecture technique du squelette existant

`Question0_0.java` est un template MapReduce minimal :

- `Mapper<LongWritable, Text, Text, IntWritable>` ;
- `Reducer<Text, IntWritable, Text, IntWritable>` ;
- configuration d'un `Job` Hadoop complète mais logique métier vide ;
- signature adaptée à un premier `WordCount`.

Conclusion :

- le bon point d'entrée pour commencer la partie code est `Question0_0.java` ;
- il servira très probablement de base pour la question `WordCount` de la partie 2.1 ;
- la structure du projet est déjà prête pour les exécutions locales.

## 4. Risques et manques identifiés

- le projet n'est pas encore importé/extrait dans le workspace sous forme de vrais fichiers Java modifiables ;
- `flickr.txt` n'a pas encore été localisé dans l'extraction actuelle ;
- le dossier `miserables` contient deux fichiers nommés `les_mesirables_*` avec une faute dans le nom, ce qui peut gêner les scripts si on s'appuie sur des motifs exacts.

## 5. Plan proposé pour la partie code

1. Extraire `TPIntroHadoop.zip` dans un dossier de travail du workspace.
2. Vérifier que le projet compile tel quel.
3. Implémenter `Question0_0.java` comme `WordCount` local.
4. Ajouter un petit fichier texte de test local si nécessaire.
5. Exécuter localement et relever les compteurs demandés par le sujet.
6. Préparer le JAR pour exécution sur HDFS.
7. Copier `miserables` dans `/data` sur HDFS.
8. Exécuter `WordCount` sur le cluster.
9. Dupliquer ensuite la logique pour la version avec combiner puis la version à `3` reducers.
10. Garder `Country.java` et les fichiers Flickr pour la seconde partie du TP.

## 6. Décision pratique

Avant d'écrire du code, la prochaine action utile sera d'extraire le projet `TPIntroHadoop` dans le workspace pour travailler sur de vrais fichiers Java au lieu de l'archive.