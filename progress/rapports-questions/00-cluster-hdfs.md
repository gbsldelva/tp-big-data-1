# Rapport Question 0 - Mise en place du cluster HDFS

## Etat

- Statut : fait.
- Infrastructure validée avec Podman.

## Objectif

Mettre en place un cluster HDFS local avec :

- `1` NameNode ;
- `3` DataNodes ;
- une interface Web accessible ;
- un stockage HDFS exploitable pour les jobs MapReduce.

## Fichiers utilisés

- `Containerfile`
- `core-site.xml`
- `hdfs-site.xml`
- `zscaller.crt`

## Explication de la configuration

Le `Containerfile` :

- installe Java 17 ;
- télécharge Hadoop 3.5.0 ;
- configure `JAVA_HOME`, `HADOOP_HOME`, `HDFS_HOME` ;
- copie `core-site.xml` et `hdfs-site.xml` dans l'image ;
- intègre le certificat d'entreprise pour permettre le téléchargement HTTPS.

`core-site.xml` :

- définit `fs.defaultFS` vers le NameNode ;
- définit le répertoire temporaire Hadoop.

`hdfs-site.xml` :

- fixe `dfs.replication=3` ;
- définit les répertoires du NameNode et des DataNodes ;
- désactive les permissions HDFS pour simplifier le TP.

## Commandes de build et de lancement

```powershell
Set-Location "C:\Users\gabriel.delva\Documents\Alternance\UGA\Big data\TP Hadoop"
podman machine start
podman build -t hadoop-test:0.1 -t hadoop-test .
podman network create --subnet 172.17.0.0/24 hadoop-net
podman run -dit --name namenode --hostname namenode --network hadoop-net --ip 172.17.0.2 -p 8000:9870 hadoop-test bash
podman exec -it namenode /opt/hadoop/bin/hdfs namenode -format
podman exec -d namenode /opt/hadoop/bin/hdfs namenode
podman run -dit --name datanode1 --hostname datanode1 --network hadoop-net hadoop-test /opt/hadoop/bin/hdfs datanode
podman run -dit --name datanode2 --hostname datanode2 --network hadoop-net hadoop-test /opt/hadoop/bin/hdfs datanode
podman run -dit --name datanode3 --hostname datanode3 --network hadoop-net hadoop-test /opt/hadoop/bin/hdfs datanode
```

## Vérification

Vérification UI :

```text
http://localhost:8000
```

Vérification du mapping :

```powershell
podman port namenode
```

Vérification HDFS :

```powershell
podman exec namenode /opt/hadoop/bin/hdfs dfs -ls /
podman exec namenode /opt/hadoop/bin/hdfs dfsadmin -report
```

## Résultat validé

- UI NameNode accessible sur `http://localhost:8000` ;
- `3` DataNodes vivants vus par `hdfs dfsadmin -report` ;
- HDFS prêt pour accueillir les données du TP.