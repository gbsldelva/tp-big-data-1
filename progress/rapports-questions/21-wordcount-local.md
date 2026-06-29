# Rapport Question 2.1 - WordCount en local

## Etat

- Statut : fait.
- Code implémenté et validé.

## Fichier de code concerné

- `Code Java/materials_Hadoop/materials_Hadoop/TPIntroHadoop/TPIntroHadoop/src/Question0_0.java`

## Objectif

Écrire un programme `WordCount` MapReduce et le tester localement sur un petit fichier texte avant exécution sur HDFS.

## Explication du code

Le programme repose sur deux composants :

- un `Mapper` qui transforme chaque ligne en une suite de couples `(mot, 1)` ;
- un `Reducer` qui additionne toutes les occurrences d'un même mot.

Le `Mapper` :

- convertit la ligne en minuscules ;
- découpe le texte avec la regex `[^\\p{L}]+` pour garder uniquement les suites de lettres ;
- ignore les tokens vides ;
- émet `(mot, 1)`.

Le `Reducer` :

- parcourt toutes les valeurs `1` associées à un mot ;
- calcule la somme ;
- écrit `(mot, total)`.

Le `main` :

- lit les chemins d'entrée et de sortie depuis la ligne de commande ;
- configure le job Hadoop ;
- déclare les types intermédiaires et finaux ;
- lance l'exécution.

## Fichier d'entrée local utilisé

- `local-input.txt`

Contenu utilisé pour le test :

```text
Bonjour Hadoop bonjour monde.
Monde Hadoop, monde test.
Bonjour test.
```

## Compilation

Sous Windows, la compilation Java a été faite avec les JAR du projet :

```powershell
Set-Location "C:\Users\gabriel.delva\Documents\Alternance\UGA\Big data\TP Hadoop\Code Java\materials_Hadoop\materials_Hadoop\TPIntroHadoop\TPIntroHadoop"
New-Item -ItemType Directory -Force bin | Out-Null
$cp = ((Get-ChildItem .\lib\*.jar | ForEach-Object { $_.FullName }) -join ';')
javac -cp "$cp" -d .\bin .\src\Question0_0.java .\src\Country.java
```

## Lancement local

Le lancement local direct sous Windows a échoué dans les libs Hadoop 2.2 du projet. Le test a donc été validé dans le conteneur Linux `namenode` en forçant le mode local.

Commande utilisée :

```powershell
podman exec namenode sh -lc 'rm -rf /work/local-output; java -cp "/work/bin:/opt/hadoop/etc/hadoop:/opt/hadoop/share/hadoop/common/lib/*:/opt/hadoop/share/hadoop/common/*:/opt/hadoop/share/hadoop/hdfs:/opt/hadoop/share/hadoop/hdfs/lib/*:/opt/hadoop/share/hadoop/hdfs/*:/opt/hadoop/share/hadoop/mapreduce/lib/*:/opt/hadoop/share/hadoop/mapreduce/*:/opt/hadoop/share/hadoop/yarn:/opt/hadoop/share/hadoop/yarn/lib/*:/opt/hadoop/share/hadoop/yarn/*" Question0_0 -Dfs.defaultFS=file:/// -Dmapreduce.framework.name=local /work/local-input.txt /work/local-output'
```

## Résultat obtenu

```text
bonjour 3
hadoop  2
monde   3
test    2
```

## Compteurs observés

- `Map input records = 3`
- `Map output records = 10`
- `Reduce input groups = 4`
- `Reduce input records = 10`
- `Reduce output records = 4`

## Vérification

Vérification de la sortie locale dans le conteneur :

```powershell
podman exec namenode sh -lc 'cat /work/local-output/part-r-00000'
```

Les compteurs sont visibles dans les traces Hadoop à la fin de l'exécution.