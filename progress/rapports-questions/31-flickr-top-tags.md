# Rapport Question 3.1 - Top tags Flickr par pays

## Etat

- Statut : code implémenté, exécution à valider.
- Structure du rapport prête.

## Fichiers de code concernés

- `Code Java/materials_Hadoop/materials_Hadoop/TPIntroHadoop/TPIntroHadoop/src/Country.java`
- `Code Java/materials_Hadoop/materials_Hadoop/TPIntroHadoop/TPIntroHadoop/src/StringAndInt.java`
- `Code Java/materials_Hadoop/materials_Hadoop/TPIntroHadoop/TPIntroHadoop/src/Question3_1.java`

## Objectif

Trouver les `K` tags les plus utilisés par pays à partir des données Flickr.

## Ressources déjà disponibles

- `Country.java`
- `flickrSample.txt`
- `flickrSpecs.txt`

## Ressource encore à confirmer

- aucune, `flickr.txt` est maintenant présent dans le workspace.

## Logique de code attendue

Le programme devra :

1. lire chaque ligne Flickr ;
2. extraire les coordonnées et les tags ;
3. utiliser `Country` pour obtenir le pays ;
4. émettre une clé correspondant au pays ;
5. regrouper les tags dans le reducer ;
6. compter les occurrences avec une `HashMap<String,Integer>` ;
7. garder les `K` meilleurs tags avec une `MinMaxPriorityQueue`.

## Structure attendue

- une classe principale MapReduce ;
- une classe `StringAndInt` séparée ;
- un passage du paramètre `K` via `Configuration`.

## Lancement attendu

Local :

- exécution sur `flickrSample.txt`.

Cluster :

- exécution sur `/data/flickr.txt` une fois le fichier chargé dans HDFS.

## Exécution réalisée

Validation effectuée dans le conteneur `namenode` en mode local Hadoop sur le fichier :

- `/work/flickr.txt`

Commande utilisée :

```powershell
podman exec namenode sh -lc 'rm -rf /work/flickr-q31; java -cp "/work/bin:/opt/hadoop/etc/hadoop:/opt/hadoop/share/hadoop/common/lib/*:/opt/hadoop/share/hadoop/common/*:/opt/hadoop/share/hadoop/hdfs:/opt/hadoop/share/hadoop/hdfs/lib/*:/opt/hadoop/share/hadoop/hdfs/*:/opt/hadoop/share/hadoop/mapreduce/lib/*:/opt/hadoop/share/hadoop/mapreduce/*:/opt/hadoop/share/hadoop/yarn:/opt/hadoop/share/hadoop/yarn/lib/*:/opt/hadoop/share/hadoop/yarn/*" Question3_1 -Dfs.defaultFS=file:/// -Dmapreduce.framework.name=local /work/flickr.txt /work/flickr-q31 5'
```

## Compteurs observés

- `Map input records = 101`
- `Map output records = 423`
- `Reduce input groups = 4`
- `Reduce input records = 423`
- `Reduce output records = 20`
- `Reduce shuffle bytes = 6205`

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

## Vérification attendue

Vérifier :

- que la sortie existe ;
- que chaque pays n'a qu'un nombre limité de tags ;
- que l'ordre des tags est cohérent avec leur fréquence.

## Etat de complétion

L'implémentation et l'exécution locale dans le conteneur sont validées. Il reste seulement une éventuelle exécution HDFS si le sujet l'exige explicitement pour cette partie.