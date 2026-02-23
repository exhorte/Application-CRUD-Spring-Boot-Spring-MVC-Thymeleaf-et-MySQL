# Application CRUD Spring Boot, Spring MVC, Thymeleaf et MySQL

### Gestion des produits avec interface web et persistance MySQL

Cette application est un projet de démonstration complet montrant comment réaliser une application web de gestion de produits (Create, Read, Update, Delete) en utilisant Spring Boot, Spring MVC, Spring Data JPA, Thymeleaf et une base de données MySQL.[web:37][web:36][web:33] Elle s’inspire de la structure présentée dans le tutoriel YouTube « CRUD Operations using Spring Boot + Spring MVC + MySQL + Thymeleaf » et l’adapte dans un dépôt prêt à l’emploi.[web:37]  

L’objectif est de fournir un point de départ clair pour des applications d’entreprise classiques : configuration de la datasource MySQL, mapping objet‑relationnel avec JPA/Hibernate, contrôleurs Spring MVC, vues Thymeleaf, gestion des formulaires HTML et validation des données.[web:36][web:33] Le code suit le pattern MVC en séparant la couche présentation (Thymeleaf), la couche métier (services) et la couche persistance (repositories Spring Data JPA), ce qui facilite la maintenance et l’extension du projet.[web:39][web:33]  

---

## Fonctionnalités

- Création, lecture, mise à jour et suppression (CRUD) de produits stockés dans une base MySQL via Spring Data JPA.[web:36][web:39]  
- Interface web Thymeleaf pour lister les produits, afficher le détail, ajouter un nouveau produit et modifier ou supprimer un produit existant.[web:33][web:39]  
- Pattern MVC avec contrôleurs Spring, services métier et couche repository pour une architecture propre et modulaire.[web:39][web:33]  
- Validation des données côté serveur (ex. prix, nom, quantité) avant la persistance en base.[web:37][web:39]  
- Messages de confirmation et redirections après les opérations de création, mise à jour et suppression.[web:37]  

---

## Stack technique

- **Langage** : Java  
- **Framework backend** : Spring Boot, Spring MVC, Spring Data JPA  
- **Template engine** : Thymeleaf  
- **Base de données** : MySQL  
- **Build** : Maven  
- **Architecture** : MVC (Controller / Service / Repository / Entity)[web:33][web:39]  

---

## Prérequis

- Java JDK installé (version 17 ou supérieure recommandée selon ta configuration Spring Boot).  
- Maven installé (ou utilisation de `mvnw` fourni par le projet).[web:36]  
- MySQL installé et en cours d’exécution.  
- Un IDE Java (IntelliJ IDEA, Eclipse, VS Code, etc.).  

---

## Configuration de la base MySQL

1. Créer une base de données, par exemple :

   ```sql
   CREATE DATABASE crud_spring_boot_mvc_thymeleaf;
