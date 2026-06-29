# Rapport Question 3.2 - Variante Flickr avec combiner

## Etat

- Statut : code implémenté, exécution à valider.
- Structure du rapport prête.

## Fichiers de code concernés

- `Code Java/materials_Hadoop/materials_Hadoop/TPIntroHadoop/TPIntroHadoop/src/Question3_2.java` ;
- `Code Java/materials_Hadoop/materials_Hadoop/TPIntroHadoop/TPIntroHadoop/src/StringAndInt.java` implémentant `WritableComparable`.

## Objectif

Ajouter un combiner au traitement Flickr en rendant les données intermédiaires compatibles avec une agrégation partielle.

## Modification de code attendue

Il faudra :

1. définir un type intermédiaire sérialisable ;
2. faire implémenter `Writable` à `StringAndInt` ;
3. écrire une classe `Reducer<K,V,K,V>` dédiée au rôle de combiner ;
4. relancer le job sur `/data/flickr.txt`.

## Explication attendue

Le combiner ne peut pas être ajouté automatiquement comme dans `WordCount` si les types ou la sémantique des valeurs intermédiaires ne sont pas adaptés. Il faut donc concevoir une représentation agrégable localement.

## Lancement attendu

Après compilation et packaging du JAR :

```powershell
podman exec namenode sh -lc '/opt/hadoop/bin/hdfs dfs -test -d /data/flickr-topk-combiner && /opt/hadoop/bin/hdfs dfs -rm -r -skipTrash /data/flickr-topk-combiner; /opt/hadoop/bin/hadoop jar /work/flickr-topk.jar NomClassePrincipale /data/flickr.txt /data/flickr-topk-combiner 5'
```

## Exécution réalisée

Validation effectuée dans le conteneur `namenode` en mode local Hadoop sur le fichier :

- `/work/flickr.txt`

Commande utilisée :

```powershell
podman exec namenode sh -lc 'rm -rf /work/flickr-q32; java -cp "/work/bin:/opt/hadoop/etc/hadoop:/opt/hadoop/share/hadoop/common/lib/*:/opt/hadoop/share/hadoop/common/*:/opt/hadoop/share/hadoop/hdfs:/opt/hadoop/share/hadoop/hdfs/lib/*:/opt/hadoop/share/hadoop/hdfs/*:/opt/hadoop/share/hadoop/mapreduce/lib/*:/opt/hadoop/share/hadoop/mapreduce/*:/opt/hadoop/share/hadoop/yarn:/opt/hadoop/share/hadoop/yarn/lib/*:/opt/hadoop/share/hadoop/yarn/*" Question3_2 -Dfs.defaultFS=file:/// -Dmapreduce.framework.name=local /work/flickr.txt /work/flickr-q32 5'
```

## Compteurs observés

- `Map input records = 101`
- `Map output records = 423`
- `Combine input records = 423`
- `Combine output records = 130`
- `Reduce input groups = 4`
- `Reduce input records = 130`
- `Reduce output records = 20`
- `Reduce shuffle bytes = 2578`

## Comparaison avec la version sans combiner

- `Reduce input records` passe de `423` à `130`.
- `Reduce shuffle bytes` passe de `6205` à `2578`.
- Le résultat final reste identique sur cet échantillon.

## Extrait de sortie observé

```text
AG      تمنراست 3
AG      ثقافة أمازيغية  3
AG      la culture amazighe     2
AG      tamanrasset     2
AG      touareg 1
BN      africa  2
BN      idds    2
BN      navrongo        1
BN      rice    1
BN      single mothers  1
ML      sand    1
ML      transbordador tombuctú  1
ML      tuareg  1
ML      tuaregs 1
ML      áfrica  1
UV      night   1
UV      participation   1
UV      peul    1
UV      zai     1
UV      zodoma  1
```

## Vérification attendue dans HDFS

```powershell
podman exec namenode /opt/hadoop/bin/hdfs dfs -ls /data/flickr-topk-combiner
podman exec namenode /opt/hadoop/bin/hdfs dfs -cat /data/flickr-topk-combiner/part-r-00000
```

## Points à documenter dans le compte rendu

1. le type sémantique des données intermédiaires ;
2. le type Java choisi ;
3. les tags les plus utilisés en France ;
4. la question de la taille mémoire dans le reducer.

## Etat de complétion

L'implémentation et l'exécution locale dans le conteneur sont validées. Les compteurs montrent bien l'effet du combiner sur le volume transféré.