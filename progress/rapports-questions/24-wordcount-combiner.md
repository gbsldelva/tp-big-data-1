# Rapport Question 2.4 - WordCount avec combiner

## Etat

- Statut : à faire.
- Structure du rapport prête.

## Fichier de code concerné

- `Code Java/materials_Hadoop/materials_Hadoop/TPIntroHadoop/TPIntroHadoop/src/Question0_0.java`

## Objectif

Ajouter un combiner au `WordCount` afin de réduire le volume de données échangées entre la phase map et la phase reduce.

## Modification de code attendue

Pour un `WordCount`, le `Reducer` peut aussi servir de `Combiner`, car l'opération de somme est associative et commutative.

La ligne attendue est :

```java
job.setCombinerClass(MyReducer.class);
```

## Explication attendue

Le combiner effectue une pré-agrégation locale des `(mot, 1)` produits par chaque mappeur. Cela réduit le nombre d'enregistrements à transférer avant le reducer final.

## Commande de lancement attendue

Après recompilation et régénération du JAR :

```powershell
podman exec namenode sh -lc '/opt/hadoop/bin/hdfs dfs -test -d /data/wordcount-q0-combiner && /opt/hadoop/bin/hdfs dfs -rm -r -skipTrash /data/wordcount-q0-combiner; /opt/hadoop/bin/hadoop jar /work/Question0_0.jar Question0_0 /data/miserables /data/wordcount-q0-combiner'
```

## Vérification dans HDFS

```powershell
podman exec namenode /opt/hadoop/bin/hdfs dfs -ls /data/wordcount-q0-combiner
```

## Compteurs à comparer

Comparer avant et après ajout du combiner :

- `Combine input records`
- `Combine output records`
- `Map output records`
- `Reduce input records`
- `Reduce shuffle bytes`

## Réponses attendues dans le compte rendu

1. Les compteurs qui montrent que le combiner a fonctionné.
2. Les compteurs qui montrent le gain effectif.
3. Le mot le plus fréquent dans Les Misérables.

## Etat de complétion

À remplir après implémentation et exécution.