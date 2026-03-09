# 📘 README --- Gestion des Notes des Étudiants

## 📌 Contexte

Ce projet a été réalisé dans le cadre du cours **INF463 : Programmation
 Java .

L'objectif est de concevoir une application en **Programmation Orientée
Objet (POO)** permettant de **gérer les notes des étudiants d'une
classe**.

L'application permet : - d'enregistrer les étudiants - d'enregistrer les
matières - de saisir les notes - de calculer les moyennes - d'afficher
les résultats de la classe

Le projet a été développé avec **Spring Boot** et **Thymeleaf** pour
l'interface web.

------------------------------------------------------------------------

# 🛠 Technologies utilisées

-   Java
-   Spring Boot
-   Spring MVC
-   Thymeleaf
-   Spring Data JPA
-   Base de données H2
-   Maven
-   Spring Initializr

------------------------------------------------------------------------

# 🏗 Architecture du projet

Le projet suit une architecture **MVC (Model - View - Controller)**.

## 1️⃣ Model

Les entités principales du système sont :

### Etudiant

Attributs : - matricule - nom - prenom - age

### Matiere

Attributs : - code - nom - coef (coefficient)

### Note

Attributs : - etudiant - matiere - valeur

Une **note associe un étudiant à une matière avec une valeur
numérique**.

------------------------------------------------------------------------

## 2️⃣ Repository

Les repositories utilisent **Spring Data JPA** pour accéder à la base de
données.

Exemples : - EtudiantRepository - MatiereRepository - NoteRepository

------------------------------------------------------------------------

## 3️⃣ Service

La couche service contient la **logique métier** :

-   calcul des moyennes
-   classement des étudiants
-   étudiants admis
-   calcul de la moyenne de la classe

------------------------------------------------------------------------

## 4️⃣ Controller

Les contrôleurs gèrent les requêtes HTTP et les vues Thymeleaf.

Exemples : - EtudiantController - NoteController - ResultatController

------------------------------------------------------------------------

## 5️⃣ View (Thymeleaf)

Les vues permettent d'afficher : - les étudiants - les notes - les
résultats - les classements

------------------------------------------------------------------------

# 🗄 Base de données

Le projet utilise **H2 Database**, une base de données **en mémoire**.

Deux fichiers sont utilisés pour initialiser la base.

## schema.sql

Ce fichier contient **la création des tables** : - table etudiant -
table matiere - table note

## data.sql

Ce fichier contient **les données initiales** : - insertion des
étudiants - insertion des matières - insertion des notes

Cela permet de **tester l'application directement au lancement**.

------------------------------------------------------------------------

# 🚀 Comment exécuter le projet

## 1️⃣ Prérequis

Installer :

-   Java 17 ou plus
-   Maven
-   IntelliJ IDEA / Eclipse / VS Code

------------------------------------------------------------------------

## 2️⃣ Cloner le projet

``` bash
git clone <url_du_projet> ou dezziper le projet 
```

------------------------------------------------------------------------

## 3️⃣ Ouvrir le projet

Ouvrir le projet dans **IntelliJ IDEA** ou **Eclipse**.

Le projet est un **projet Maven**.

------------------------------------------------------------------------

## 4️⃣ Installer les dépendances

Si Maven est installé :

``` bash
./mvnw clean install
 Pas besoin si le projet est zipper
```

------------------------------------------------------------------------

## 5️⃣ Lancer l'application

Exécuter la classe principale :

``` bash
./mvnw spring-boot:run
```

------------------------------------------------------------------------

## 6️⃣ Accéder à l'application

Dans le navigateur :

http://localhost:8080

------------------------------------------------------------------------

# 🗄 Accès à la base H2

H2 propose une console web.

URL :

http://localhost:8080/h2-console

Paramètres :

JDBC URL : jdbc:h2:mem:gestionNotesDB
User : java
Password : java

------------------------------------------------------------------------

# 📊 Fonctionnalités du programme

## 1️⃣ Afficher les résultats par ordre de mérite

Affiche : - Nom - Matricule - Moyenne

Les étudiants sont triés par **moyenne décroissante**.

------------------------------------------------------------------------

## 2️⃣ Afficher le premier et le dernier de la classe

Affiche : - le meilleur étudiant - le dernier étudiant

avec leur **moyenne générale**.

------------------------------------------------------------------------

## 3️⃣ Afficher les étudiants admis

Un étudiant est **admis si sa moyenne ≥ 10**.

Le système : - compte les admis - affiche leur liste

------------------------------------------------------------------------

## 4️⃣ Calculer la moyenne de la classe

moyenneClasse = somme des moyennes / nombre d'étudiants

------------------------------------------------------------------------

## 5️⃣ Afficher les étudiants ayant une moyenne ≥ moyenne de classe

Affiche les étudiants **au-dessus ou égaux à la moyenne générale**.


