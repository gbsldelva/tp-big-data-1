# Checklist d'avancement

## Bloc 1. Environnement

- [x] Télécharger ou référencer Hadoop 3.5.0.
- [x] Préparer un `Containerfile` ou `Dockerfile` compatible Podman.
- [x] Ajouter Java 17 dans l'image.
- [x] Ajouter `core-site.xml` et `hdfs-site.xml`.
- [x] Vérifier `JAVA_HOME` et `HDFS_HOME`.

## Bloc 2. Cluster HDFS

- [x] Construire l'image `hadoop-test`.
- [x] Lancer le NameNode.
- [x] Formater HDFS.
- [x] Lancer le NameNode.
- [x] Lancer au moins deux DataNodes.
- [x] Vérifier l'interface Web sur le port `9870` via le port local `8000`.
- [x] Tester quelques commandes HDFS.
- [x] Vérifier que `3` DataNodes sont bien enregistrés avec `hdfs dfsadmin -report`.

## Bloc 3. WordCount

- [x] Implémenter le programme local.
- [x] Tester sur un petit fichier.
- [x] Relever les compteurs.
- [ ] Répondre aux 3 questions de la partie 2.1.
- [x] Générer un JAR.
- [x] Exécuter sur `miserables` dans HDFS.
- [x] Conserver le répertoire de sortie.
- [ ] Conserver les traces d'exécution dans un fichier dédié.

## Bloc 4. Optimisations WordCount

- [ ] Ajouter un combiner.
- [ ] Comparer les compteurs avant/après.
- [ ] Identifier le mot le plus fréquent.
- [ ] Passer à `3` reducers.
- [ ] Expliquer la différence dans le répertoire de sortie.

## Bloc 5. Flickr

- [x] Récupérer `flickrSample.txt`, `flickrSpecs.txt`, `flickr.txt` et `Country`.
- [x] Implémenter le traitement top-tags par pays.
- [x] Créer `StringAndInt` avec `Comparable`.
- [x] Gérer le paramètre `K` via `Configuration`.
- [ ] Tester localement.
- [x] Adapter `StringAndInt` en `Writable`.
- [x] Implémenter un combiner dédié.
- [ ] Exécuter avec `K = 5` sur `/data/flickr.txt`.
- [ ] Répondre aux questions de la partie 3.2.

## Bloc 6. Rendu

- [ ] Rédiger le PDF final.
- [ ] Décrire chaque code source produit.
- [ ] Vérifier que toutes les questions ont une réponse.
- [ ] Regrouper sources + PDF dans une archive.
- [ ] Préparer le mail de rendu.