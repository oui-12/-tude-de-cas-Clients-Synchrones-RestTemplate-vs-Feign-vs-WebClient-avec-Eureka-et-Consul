# 🚗 Étude de Cas : Clients HTTP Synchrones avec Spring Boot

## 📋 Description du Projet
Ce projet démontre l'implémentation de trois clients HTTP synchrones différents dans un environnement microservices utilisant Spring Cloud :
- **RestTemplate** - Le client HTTP traditionnel de Spring
- **Feign** - Un client HTTP déclaratif
- **WebClient** - Le client réactif non-bloquant de Spring 5+

L'architecture utilise également :
- **Eureka** pour la découverte de services
- **Consul** pour la configuration centralisée et la découverte de services
- **API Gateway** pour le routage des requêtes

## 🏗️ Architecture du Projet
```
client/          # Service client démontrant les trois approches
gateway/         # API Gateway avec Spring Cloud Gateway
server_eureka/   # Serveur Eureka pour la découverte de services
car/             # Microservice de gestion des voitures
```

## 🚀 Vérification du lancement avec Consul
![Consul Dashboard](image-1.png)
*Capture d'écran de l'interface Consul montrant les services enregistrés*

## 🔍 API Exposée

### 🚗 Récupérer les informations d'une voiture
`GET /api/cars/{id}`

#### Paramètres
- `id` : Identifiant unique de la voiture

#### Réponse
```json
{
  "id": 1,
  "brand": "Toyota",
  "model": "Corolla",
  "clientId": 123
}
```

## 🛠️ Configuration Requise
- Java 11+
- Spring Boot 2.7.x
- Spring Cloud 2021.0.x
- Consul (pour la configuration et la découverte)
- Eureka Server (pour la découverte de services)

## 🚀 Comment Démarrer
1. Démarrer le serveur Consul
2. Lancer le serveur Eureka
3. Démarrer le service de voitures (car-service)
4. Lancer le service client
5. Accéder à l'API Gateway

## 📊 Comparaison des Clients HTTP
| Client | Approche | Avantages | Inconvénients |
|--------|----------|-----------|---------------|
| RestTemplate | Synchrone | Simple à utiliser | Bloquant |
| Feign | Déclaratif | Code concis | Moins de contrôle fin |
| WebClient | Réactif | Non-bloquant, Performant | Courbe d'apprentissage plus raide |

## 📝 Notes d'Implémentation
- Le projet suit les meilleures pratiques de développement Spring Boot
- La configuration est externalisée avec Consul
- Les services s'enregistrent automatiquement auprès d'Eureka
- L'API Gateway gère le routage et la sécurité des requêtes
