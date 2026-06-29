# Rapport Question 2.5 - WordCount avec 3 reducers

## Etat

- Statut : à faire.
- Structure du rapport prête.

## Fichier de code concerné

- `Code Java/materials_Hadoop/materials_Hadoop/TPIntroHadoop/TPIntroHadoop/src/Question0_0.java`

## Objectif

Remplacer le reducer unique par `3` reducers afin d'observer la différence sur l'organisation de la sortie.

## Modification de code attendue

La ligne attendue est :

```java
job.setNumReduceTasks(3);
```

## Explication attendue

Avec `3` reducers, Hadoop répartit les clés entre trois tâches de réduction. La sortie n'est donc plus produite dans un seul fichier `part-r-00000`, mais dans plusieurs fichiers `part-r-xxxxx`.

## Commande de lancement attendue

Après recompilation et régénération du JAR :

```powershell
podman exec namenode sh -lc '/opt/hadoop/bin/hdfs dfs -test -d /data/wordcount-q0-r3 && /opt/hadoop/bin/hdfs dfs -rm -r -skipTrash /data/wordcount-q0-r3; /opt/hadoop/bin/hadoop jar /work/Question0_0.jar Question0_0 /data/miserables /data/wordcount-q0-r3'
```

## Vérification dans HDFS

```powershell
podman exec namenode /opt/hadoop/bin/hdfs dfs -ls /data/wordcount-q0-r3
```

## Résultat attendu

Le répertoire de sortie doit contenir plusieurs fichiers de résultat, typiquement :

- `part-r-00000`
- `part-r-00001`
- `part-r-00002`

## Réponse attendue dans le compte rendu

Expliquer pourquoi la sortie est répartie sur plusieurs fichiers au lieu d'un seul.

## Etat de complétion

À remplir après implémentation et exécution.