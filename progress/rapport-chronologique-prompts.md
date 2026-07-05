# Rapport chronologique détaillé des demandes

## 1. Principe du rapport

Nous avons repris ce rapport afin de restituer l’ordre exact des demandes tel qu’il ressort des deux synthèses fournies. Nous avons conservé la première personne du pluriel afin de refléter la conduite collective du travail.

Nous distinguons deux séquences complémentaires :

- la séquence générale, qui couvre la mise en place du TP, le cluster HDFS, WordCount et le début de la partie Flickr;
- la séquence Flickr détaillée, qui décrit précisément les demandes autour des fichiers, de l’implémentation et de l’exécution des questions 3.1 et 3.2.

## 2. Séquence générale des demandes

### 2.1. Nous avons d’abord demandé à clarifier les attentes du TP

Notre première demande a consisté à obtenir une lecture explicite du sujet et des attentes du travail. Nous voulions déterminer précisément ce qui serait évalué, dans quel ordre nous devions avancer et quels livrables nous devions produire.

Nous avons donc demandé que le plan soit rempli et que les fichiers de suivi nécessaires soient structurés dans `progress/`.

Décision prise: nous avons traité le TP comme un chantier à documenter dès le départ, et non comme un simple exercice de code.

Résultat: nous avons obtenu une vision stable du cadre du TP, avec un plan de travail et des fichiers de suivi prêts à être enrichis.

### 2.2. Nous avons ensuite demandé l’adaptation du sujet à notre environnement

Une fois les attentes clarifiées, nous avons exprimé nos contraintes techniques réelles: nous voulions utiliser Hadoop 3.5.0 et Podman à la place de Docker.

Notre demande portait donc sur l’adaptation du sujet à cet environnement, tout en préservant la logique pédagogique du TP.

Décision prise: nous avons retenu une mise en œuvre compatible Podman, avec une image de conteneur adaptée et les fichiers de configuration Hadoop nécessaires.

Résultat: nous avons pu poursuivre le TP dans un cadre cohérent avec notre machine et nos outils.

### 2.3. Nous avons demandé à construire et démarrer le cluster HDFS

La demande suivante a porté sur la partie la plus structurante : générer le `Containerfile`, préciser l’ordre des commandes, expliquer l’accès à l’interface graphique et documenter les bonnes pratiques de démarrage et d’arrêt.

Nous avons orienté cette étape vers un objectif net : disposer d’un cluster HDFS local fonctionnel avant tout développement applicatif.

Décision prise: nous avons choisi une validation complète, avec NameNode, DataNodes, interface web et vérification du stockage HDFS.

Résultat: le cluster HDFS a été démarré, testé et documenté comme une base de travail stable.

### 2.4. Nous avons demandé la mise à jour du plan au fil de l’eau

Après la validation du cluster, nous avons demandé que le plan reflète l’état réel du projet.

Notre intention était de conserver une trace fidèle de ce qui était déjà validé et de ce qui restait à faire.

Décision prise: nous avons maintenu `plan.md`, `checklist-avancement.md` et les rapports par question comme références vivantes du suivi.

Résultat: le projet a été piloté avec une mémoire documentaire propre et directement exploitable pour le rendu.

### 2.5. Nous avons demandé un premier scan du code Java

Avant d’implémenter, nous avons demandé un repérage du contenu Java afin d’identifier les fichiers déjà présents, les éléments à réutiliser et le point d’entrée le plus pertinent.

Cette étape a permis d’assurer une transition maîtrisée entre la mise en place de l’environnement et la partie implémentation.

Décision prise: nous avons identifié le projet Eclipse `TPIntroHadoop`, les classes de départ et les ressources disponibles.

Résultat: nous avons pu commencer le développement sur des bases connues et vérifiées.

### 2.6. Nous avons demandé l’implémentation du premier programme

Une fois le projet repéré, nous avons souhaité engager l’implémentation du premier programme MapReduce.

Notre demande a couvert à la fois le chargement des données dans HDFS et l’exécution du premier `WordCount`.

Décision prise: nous avons utilisé `Question0_0.java` comme point d’entrée et nous avons intégré le chargement du dossier `miserables` dans HDFS.

Résultat: nous avons obtenu un premier `WordCount` fonctionnel, compilé et exécutable.

### 2.7. Nous avons demandé un rapport par question

Ensuite, nous avons demandé à structurer le suivi sous forme de rapports séparés par question.

L’objectif était d’éviter la juxtaposition des étapes et de rendre chaque question lisible dans le rendu final.

Décision prise: nous avons organisé un dossier `progress/rapports-questions/` avec des fichiers dédiés par sous-question.

Résultat: nous avons obtenu une structure de documentation claire et réutilisable.

### 2.8. Nous avons demandé des explications sur les problèmes Windows et les dépendances

À ce stade, nous avons aussi demandé des clarifications sur les difficultés rencontrées sous Windows et sur la configuration de l’environnement Java dans VS Code.

Nous voulions comprendre la cause des échecs locaux, la portée des bibliothèques Hadoop présentes et la différence entre compilation locale et exécution Hadoop.

Décision prise: nous avons distingué l’environnement de compilation de l’environnement d’exécution et nous avons accepté de valider certains tests dans le conteneur Linux.

Résultat: nous avons levé l’ambiguïté autour des problèmes techniques de plateforme et nous avons pu continuer le TP sans bloquer sur l’exécution locale Windows.

### 2.9. Nous avons ensuite basculé vers les optimisations WordCount et la partie Flickr

Après le premier bloc fonctionnel, nous avons orienté les demandes vers les optimisations du `WordCount` et vers l’extension du TP avec Flickr.

Nous avons demandé la variante avec combiner, la variante avec trois reducers, puis le programme Flickr top-tags par pays et sa version avec combiner.

Décision prise: nous avons conservé la même logique de suivi par question tout en élargissant le périmètre fonctionnel.

Résultat: le travail a progressé de la validation d’infrastructure vers un traitement MapReduce plus élaboré et plus riche en analyse.

## 3. Séquence détaillée autour de Flickr

### 3.1. Nous avons d’abord demandé un bilan du travail déjà réalisé

Dans la deuxième séquence, nous avons commencé par demander un point d’avancement du TP. Nous voulions savoir ce qui était déjà terminé avant d’attaquer la partie Flickr.

Décision prise: nous avons demandé un état clair et exploitable pour savoir sur quelles fondations nous pouvions construire.

Résultat: nous avons obtenu une synthèse du travail déjà accompli et des étapes restantes.

### 3.2. Nous avons demandé un bilan proprement rédigé

Nous n’avons pas seulement voulu un état brut; nous avons aussi demandé un bilan rédigé proprement afin qu’il puisse être réutilisé dans le compte rendu.

Décision prise: nous avons orienté la réponse vers une formulation propre et directement réutilisable.

Résultat: nous avons obtenu une base documentaire prête à être intégrée au rendu.

### 3.3. Nous avons vérifié les fichiers Flickr disponibles

Ensuite, nous avons demandé à vérifier les fichiers Flickr présents dans le workspace et à identifier ce qui manquait pour lancer l’implémentation.

Nous voulions éviter de développer sur une base incomplète.

Décision prise: nous avons contrôlé la présence des fichiers d’entrée et des classes utiles au traitement.

Résultat: nous avons pu déterminer les ressources déjà disponibles et celles qui restaient à confirmer.

### 3.4. Nous avons demandé si nous pouvions renommer `flickrSample.txt` en `flickr.txt`

Pour avancer, nous avons ensuite posé une question très pragmatique: pouvions-nous renommer `flickrSample.txt` en `flickr.txt` pour débloquer la suite?

Décision prise: nous avons exploré l’option la plus simple pour disposer rapidement d’un fichier conforme au nom attendu.

Résultat: cette question a servi à cadrer précisément la gestion du dataset avant l’implémentation.

### 3.5. Nous avons vérifié l’adéquation d’un fichier téléchargé sur Internet

Nous avons aussi demandé si un fichier externe, `Flickr8k.token.txt`, pouvait remplacer le dataset attendu.

Notre objectif était d’éviter un faux départ sur un jeu de données mal adapté.

Décision prise: nous avons vérifié la compatibilité réelle du fichier plutôt que de supposer qu’il convenait.

Résultat: nous avons écarté l’idée d’un remplacement inapproprié et nous avons gardé le cap sur un vrai `flickr.txt`.

### 3.6. Nous avons demandé l’implémentation de la question Flickr après ajout du bon fichier

Une fois le bon fichier ajouté, nous avons demandé à lancer l’implémentation de la partie Flickr.

Décision prise: nous avons concentré l’effort sur la question 3.1 du sujet, avec les classes Java nécessaires.

Résultat: le code correspondant a pu être écrit et compilé.

### 3.7. Nous avons demandé de corriger le flux de copie vers le conteneur

Lors de la phase d’intégration, nous avons rencontré un problème pratique sur le transfert des fichiers vers le conteneur `namenode`.

Nous avons alors demandé une correction du flux de copie pour fiabiliser le passage des fichiers depuis Windows vers l’environnement Hadoop.

Décision prise: nous avons remplacé le mécanisme de copie problématique par un flux plus robuste via `stdin`.

Résultat: le transfert a pu être sécurisé et la suite des tests a pu s’exécuter correctement.

### 3.8. Nous avons demandé l’exécution de `Question3_1` puis `Question3_2`

Une fois le code et le transfert stabilisés, nous avons demandé l’exécution effective des deux variantes sur `flickr.txt`.

Nous ne voulions pas seulement vérifier la compilation; nous voulions valider le comportement réel des jobs MapReduce.

Décision prise: nous avons fait tourner `Question3_1` puis `Question3_2` dans le conteneur Hadoop en mode local.

Résultat: les compteurs ont été relevés et les rapports ont été mis à jour avec les exécutions réelles.

### 3.9. Nous avons demandé la rédaction du résumé global dans un fichier Markdown

Enfin, nous avons demandé à produire un résumé global, directement dans un fichier `.md`.

Décision prise: nous avons demandé une synthèse exploitable pour garder une trace stable de toute la séquence Flickr.

Résultat: le suivi a été consolidé sous une forme directement réutilisable.

## 4. Ce que cette chronologie montre sur notre manière de travailler

### 4.1. Nous avons toujours commencé par le diagnostic

Nous avons d’abord demandé à comprendre l’état du projet avant de modifier quoi que ce soit. C’est vrai pour le TP dans son ensemble, et c’est encore plus visible dans la séquence Flickr.

### 4.2. Nous avons avancé par questions fermées mais utiles

Nous avons souvent posé des demandes courtes et ciblées: vérifier un fichier, comparer une version, confirmer une hypothèse, lancer une exécution, relever des compteurs.

Cette méthode nous a permis d’éviter les approximations et de progresser étape par étape.

### 4.3. Nous avons veillé à ne pas confondre préparation et validation

Nous avons explicitement distingué la compilation, la présence des fichiers et l’exécution effective des jobs. Cela a été important, surtout pour la partie Flickr et pour les tests dans le conteneur.

### 4.4. Nous avons gardé la rédaction finale en vue

Chaque demande a aussi servi à alimenter le compte rendu final: plan, rapports par question, synthèses et preuve d’exécution.

## 5. Conclusion

En suivant l’ordre précis de nos demandes, nous voyons que nous avons travaillé de manière progressive, mais aussi très contrôlée. Nous avons commencé par la clarté du cadre, nous avons sécurisé l’environnement, nous avons développé le premier traitement, puis nous avons étendu le projet vers Flickr avec une exigence constante de validation.

La version finale de cette chronologie montre un enchaînement logique: diagnostic, préparation, implémentation, vérification, optimisation, puis documentation. C’est exactement cette progression qui nous a permis d’avancer jusqu’à un état exploitable pour le rendu.
