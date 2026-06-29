# Bonnes pratiques pour le cluster Hadoop sous Podman

## 1. Accès à l'interface graphique

L'interface Web du NameNode est accessible ici :

- `http://localhost:8000`

Pourquoi :

- dans le conteneur, le NameNode écoute sur le port `9870` ;
- ce port est publié sur la machine hôte via `8000:9870`.

Commande utile pour vérifier le mapping :

```powershell
podman port namenode
```

Résultat attendu :

```text
9870/tcp -> 0.0.0.0:8000
```

## 2. Ordre recommandé de démarrage

Toujours démarrer dans cet ordre :

1. Démarrer la machine Podman.
2. Vérifier ou créer le réseau Podman.
3. Lancer le conteneur `namenode`.
4. Formater HDFS uniquement au premier démarrage ou après une remise à zéro complète.
5. Démarrer le processus NameNode.
6. Lancer ensuite les conteneurs `datanode1`, `datanode2`, `datanode3`.
7. Vérifier l'état du cluster via l'UI et les commandes HDFS.

Exemple de séquence :

```powershell
podman machine start
podman network create --subnet 172.17.0.0/24 hadoop-net
podman run -dit --name namenode --hostname namenode --network hadoop-net --ip 172.17.0.2 -p 8000:9870 hadoop-test bash
podman exec -it namenode /opt/hadoop/bin/hdfs namenode -format
podman exec -d namenode /opt/hadoop/bin/hdfs namenode
podman run -dit --name datanode1 --hostname datanode1 --network hadoop-net hadoop-test /opt/hadoop/bin/hdfs datanode
podman run -dit --name datanode2 --hostname datanode2 --network hadoop-net hadoop-test /opt/hadoop/bin/hdfs datanode
podman run -dit --name datanode3 --hostname datanode3 --network hadoop-net hadoop-test /opt/hadoop/bin/hdfs datanode
```

## 3. Ordre recommandé d'arrêt

Toujours arrêter dans l'ordre inverse :

1. arrêter les DataNodes ;
2. arrêter le NameNode ;
3. supprimer les conteneurs seulement si on veut repartir proprement ;
4. arrêter la machine Podman en dernier si besoin.

Exemple :

```powershell
podman stop datanode1 datanode2 datanode3
podman stop namenode
```

Si remise à zéro complète :

```powershell
podman rm datanode1 datanode2 datanode3 namenode
```

## 4. Quand faut-il reformater HDFS ?

Ne pas reformater à chaque lancement.

Le formatage avec :

```powershell
podman exec -it namenode /opt/hadoop/bin/hdfs namenode -format
```

doit être utilisé seulement dans ces cas :

- premier démarrage du cluster ;
- changement volontaire d'état ;
- nettoyage complet pour recommencer de zéro.

Si on reformate, on perd le namespace HDFS précédent.

## 5. Vérifications utiles après démarrage

Vérifier les conteneurs :

```powershell
podman ps
```

Vérifier le port de l'UI :

```powershell
podman port namenode
```

Lister la racine HDFS :

```powershell
podman exec -it namenode /opt/hadoop/bin/hdfs dfs -ls /
```

Obtenir l'état détaillé du cluster :

```powershell
podman exec -it namenode /opt/hadoop/bin/hdfs dfsadmin -report
```

Voir les logs d'un conteneur :

```powershell
podman logs namenode
podman logs datanode1
```

## 6. Bonnes pratiques pratiques

- Garder une IP fixe ou une résolution stable pour le NameNode si `core-site.xml` pointe vers `172.17.0.2`.
- Démarrer le NameNode avant les DataNodes.
- Vérifier l'UI après chaque redémarrage important.
- Ne pas reformater HDFS si on veut conserver les données déjà chargées.
- Utiliser `hdfs dfsadmin -report` pour vérifier que les trois DataNodes sont bien enregistrés.
- Conserver les commandes et captures utiles pour le compte rendu.

## 7. Accès UI à retenir

Adresse à ouvrir dans le navigateur :

- `http://localhost:8000`

Page attendue :

- l'interface du NameNode avec l'état HDFS, le nombre de DataNodes et la vue d'ensemble du stockage.