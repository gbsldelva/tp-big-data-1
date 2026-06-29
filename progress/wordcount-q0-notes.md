# Notes de validation WordCount Question0_0

## 1. Etat

- `Question0_0.java` a été implémenté comme un `WordCount`.
- La compilation Java a réussi.
- Le test local a été validé dans le conteneur Linux `namenode`.
- Le test cluster HDFS a été validé sur `/data/miserables`.

## 2. Pourquoi le test local n'a pas été gardé sous Windows

L'exécution locale directe sous Windows a échoué dans les bibliothèques Hadoop 2.2 du projet de départ, lors de l'accès au système de fichiers local.

Contournement retenu :

- compilation et exécution locale dans le conteneur Linux `namenode` ;
- forçage des options `-Dfs.defaultFS=file:///` et `-Dmapreduce.framework.name=local`.

## 3. Résultat du petit test local

Fichier de test : `local-input.txt`

Résultat obtenu :

```text
bonjour 3
hadoop  2
monde   3
test    2
```

Compteurs principaux observés :

- `Map input records = 3`
- `Map output records = 10`
- `Reduce input groups = 4`
- `Reduce input records = 10`
- `Reduce output records = 4`

## 4. Exécution sur HDFS

Entrée HDFS :

- `/data/miserables`

Sortie HDFS :

- `/data/wordcount-q0`

Le répertoire de sortie existe avec :

- `_SUCCESS`
- `part-r-00000`

## 5. Compteurs principaux sur les 5 tomes

- `Total input files to process = 5`
- `number of splits = 5`
- `Map input records = 68606`
- `Map output records = 605338`
- `Reduce input groups = 24948`
- `Reduce input records = 605338`
- `Reduce output records = 24948`
- `Shuffled Maps = 5`

## 6. Extrait du résultat HDFS

Premières lignes observées dans `part-r-00000` :

```text
a       3340
aa      2
ab      80
abaiss  3
abaissa 7
abaissaient     2
abaissait       8
abaissant       5
abaisse 1
abaissement     5
```

## 7. Suite logique

Prochaine étape :

1. répondre aux questions 2.1 sur les compteurs ;
2. ajouter le combiner ;
3. comparer les compteurs avant/après combiner ;
4. ensuite passer à la variante avec `3` reducers.