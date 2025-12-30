# TP 11 - Spring Data REST

## 📋 Description
Ce projet implémente une API REST pour la gestion bancaire en utilisant Spring Data REST. Il permet de gérer des clients et leurs comptes bancaires avec des opérations CRUD automatiquement exposées via des endpoints REST.

## 🏗️ Architecture du Projet

### Entités
- **Client** : Représente un client de la banque
- **Compte** : Représente un compte bancaire associé à un client
- **TypeCompte** : Énumération définissant les types de comptes (COURANT, EPARGNE)

### Technologies Utilisées
- Spring Boot 3.5.7
- Spring Data JPA
- Spring Data REST
- Base de données H2 (en mémoire)
- Lombok
- Maven

## 🚀 Configuration et Démarrage

### Prérequis
- Java 17 ou supérieur
- Maven 3.6+

### Installation
```bash
# Cloner le projet
git clone [URL_DU_PROJET]

# Se placer dans le répertoire
cd "TP 11  Spring Data REST"

# Compiler le projet
./mvnw.cmd compile

# Démarrer l'application
./mvnw.cmd spring-boot:run
```

### Configuration
L'application est configurée pour démarrer sur le port **8082** avec :
- Base de données H2 en mémoire
- Console H2 accessible via `/h2-console`
- API REST disponible sous `/api`

## 📊 Modèle de Données

### Client
```java
@Entity
public class Client {
    @Id @GeneratedValue
    private Long id;
    private String nom;
    private String email;
    
    @OneToMany(mappedBy = "client")
    private List<Compte> comptes;
}
```

### Compte
```java
@Entity
public class Compte {
    @Id @GeneratedValue
    private Long id;
    private double solde;
    private Date dateCreation;
    
    @Enumerated(EnumType.STRING)
    private TypeCompte type;
    
    @ManyToOne
    private Client client;
}
```

## 🌐 Endpoints API

### Endpoints Principaux
- `GET /api/comptes` - Liste tous les comptes
- `GET /api/clients` - Liste tous les clients
- `POST /api/comptes` - Créer un nouveau compte
- `PUT /api/comptes/{id}` - Modifier un compte
- `DELETE /api/comptes/{id}` - Supprimer un compte

### Endpoints de Recherche
- `GET /api/comptes/search/byType?t=EPARGNE` - Recherche par type de compte
- `GET /api/clients/{id}/comptes` - Comptes d'un client
- `GET /api/comptes/{id}/client` - Client d'un compte

## 📸 Démonstrations Visuelles

### 1. Projections - Affichage du Solde Uniquement
![Affiche uniquement le solde du compte](public/Affiche%20uniquement%20le%20solde%20du%20compte.png)
*Utilisation de la projection "solde" : `/api/comptes/1?projection=solde`*

### 2. Projections - Affichage du Solde et Type
![Affiche le solde et le type du compte](public/Affiche%20le%20solde%20et%20le%20type%20du%20compte.png)
*Utilisation de la projection "mobile" : `/api/comptes/1?projection=mobile`*

### 3. Pagination des Résultats
![Affiche les comptes avec une pagination de 2 comptes par page](public/Affiche%20les%20comptes%20avec%20une%20pagination%20de%202%20comptes%20par%20page.png)
*Pagination avec 2 éléments par page : `/api/comptes?page=0&size=2`*

### 4. Tri des Résultats
![Trie les comptes par solde en ordre décroissant](public/Trie%20les%20comptes%20par%20solde%20en%20ordre%20décroissant.png)
*Tri par solde décroissant : `/api/comptes?page=0&size=2&sort=solde,desc`*

### 5. Relations - Comptes d'un Client
![Permet d'obtenir la liste des comptes associés au client ayant l'ID 1](public/Permet%20d'obtenir%20la%20liste%20des%20comptes%20associés%20au%20client%20ayant%20l'ID%201.png)
*Navigation vers les comptes d'un client : `/api/clients/1/comptes`*

### 6. Relations - Client d'un Compte
![Permet d'obtenir les informations du client associé au compte ayant l'ID 1](public/Permet%20d'obtenir%20les%20informations%20du%20client%20associé%20au%20compte%20ayant%20l'ID%201.png)
*Navigation vers le client d'un compte : `/api/comptes/1/client`*

### 7. Projections avec Relations
![Affiche uniquement le nom et l'email du client associé au compte](public/Affiche%20uniquement%20le%20nom%20et%20l'email%20du%20client%20associé%20au%20compte.png)
*Projection client avec relation : `/api/comptes/1/client?projection=clientDetails`*

### 8. Recherche par Type - Comptes Épargne
![Requête pour obtenir tous les comptes de type EPARGNE](public/Requête%20pour%20obtenir%20tous%20les%20comptes%20de%20type%20EPARGNE.png)
*Recherche des comptes épargne : `/api/comptes/search/byType?t=EPARGNE`*

### 9. Recherche par Type - Comptes Courants
![Requête pour obtenir tous les comptes de type COURANT](public/Requête%20pour%20obtenir%20tous%20les%20comptes%20de%20type%20COURANT.png)
*Recherche des comptes courants : `/api/comptes/search/byType?t=COURANT`*

## 🔧 Fonctionnalités Avancées

### Projections
Le projet implémente trois projections :
- **CompteProjection1** (`solde`) : Affiche uniquement le solde
- **CompteProjection2** (`mobile`) : Affiche le solde et le type
- **ClientProjection** (`clientDetails`) : Affiche nom et email du client

### Pagination et Tri
- Support de la pagination avec les paramètres `page` et `size`
- Tri possible sur tous les champs avec le paramètre `sort`
- Exemple : `?page=0&size=5&sort=solde,desc`

### Recherches Personnalisées
- Recherche de comptes par type via `findByType`
- Endpoints de recherche exposés automatiquement sous `/search`

### Relations HATEOAS
- Navigation automatique entre les entités liées
- Liens hypermédia inclus dans les réponses JSON
- Support des projections dans les relations

## 🗄️ Base de Données

### Configuration H2
- URL : `jdbc:h2:mem:banque`
- Console accessible : `http://localhost:8082/h2-console`
- Utilisateur : `sa`
- Mot de passe : (vide)

### Données d'Initialisation
L'application initialise automatiquement :
- 2 clients (Amal et Ali)
- 3 comptes bancaires avec des soldes aléatoires
- Association entre clients et comptes

## 📝 Tests et Validation

### Endpoints à Tester
1. **Liste des comptes** : `GET http://localhost:8082/api/comptes`
2. **Compte spécifique** : `GET http://localhost:8082/api/comptes/1`
3. **Avec projection** : `GET http://localhost:8082/api/comptes/1?projection=solde`
4. **Pagination** : `GET http://localhost:8082/api/comptes?page=0&size=2`
5. **Recherche** : `GET http://localhost:8082/api/comptes/search/byType?t=EPARGNE`

### Outils Recommandés
- **Postman** ou **Insomnia** pour tester les APIs
- **Console H2** pour visualiser les données
- **Navigateur web** pour les requêtes GET simples

## 🏷️ Structure des Packages

```
org.example.tp_11_spring_data_rest/
├── entities/
│   ├── Client.java
│   ├── Compte.java
│   ├── TypeCompte.java
│   ├── CompteProjection1.java
│   ├── CompteProjection2.java
│   └── ClientProjection.java
├── repositories/
│   ├── ClientRepository.java
│   └── CompteRepository.java
└── Tp11SpringDataRestApplication.java
```

## 🔗 Liens Utiles

- **Application** : http://localhost:8082
- **API Base** : http://localhost:8082/api
- **Console H2** : http://localhost:8082/h2-console
- **Comptes** : http://localhost:8082/api/comptes
- **Clients** : http://localhost:8082/api/clients

## 📚 Documentation Spring Data REST

Ce projet démontre les concepts clés de Spring Data REST :
- Exposition automatique des repositories
- Personnalisation avec `@RepositoryRestResource`
- Projections pour contrôler les données retournées
- Pagination et tri intégrés
- Recherches personnalisées avec `@RestResource`
- Relations HATEOAS entre entités

---

**Auteur** : Sohaib Laarichi  
**Date** : Novembre 2025  
**Version** : 1.0.0
