# Rapport Question 2.3 - WordCount sur HDFS

## Etat

- Statut : fait.
- Exécution HDFS validée.

## Fichier de code concerné

- `Code Java/materials_Hadoop/materials_Hadoop/TPIntroHadoop/TPIntroHadoop/src/Question0_0.java`

## Objectif

Exécuter le `WordCount` sur les 5 tomes des Misérables déjà chargés dans HDFS.

## Préparation des données HDFS

Entrée utilisée :

- `/data/miserables`

Vérification :

```powershell
podman exec namenode /opt/hadoop/bin/hdfs dfs -ls /data
podman exec namenode /opt/hadoop/bin/hdfs dfs -ls /data/miserables
```

## Génération du JAR

Le JAR a été préparé dans le conteneur Linux :

```powershell
podman exec namenode sh -lc 'jar cf /work/Question0_0.jar -C /work/bin .'
```

## Lancement sur HDFS

Commande utilisée :

```powershell
podman exec namenode sh -lc '/opt/hadoop/bin/hdfs dfs -test -d /data/wordcount-q0 && /opt/hadoop/bin/hdfs dfs -rm -r -skipTrash /data/wordcount-q0; /opt/hadoop/bin/hadoop jar /work/Question0_0.jar Question0_0 /data/miserables /data/wordcount-q0'
```

## Compteurs utiles relevés

- `Total input files to process = 5`
- `number of splits = 5`
- `Map input records = 68606`
- `Map output records = 605338`
- `Reduce input groups = 24948`
- `Reduce input records = 605338`
- `Reduce output records = 24948`
- `Shuffled Maps = 5`

## Vérification dans HDFS

Vérifier que le répertoire de sortie existe :

```powershell
podman exec namenode /opt/hadoop/bin/hdfs dfs -ls /data/wordcount-q0
```

Résultat attendu :

- `_SUCCESS`
- `part-r-00000`

Lire un extrait du résultat :

```powershell
$lines = podman exec namenode /opt/hadoop/bin/hdfs dfs -cat /data/wordcount-q0/part-r-00000
$lines | Select-Object -First 20
```

Extrait observé :

```text
a       3340
aa      2
ab      80
abaiss  3
abaissa 7
```

## Réponse utile pour le compte rendu

Le nombre de splits lus sur HDFS est `5`. Dans cette exécution, il correspond au nombre de fichiers d'entrée traités, puisque chaque tome a été lu comme un split distinct.