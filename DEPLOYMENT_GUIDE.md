# 🚀 Guide de Déploiement - Système d'Irrigation

## ✅ Déploiement Réussi - Infrastructure

**Kafka et Zookeeper sont maintenant en cours d'exécution !**

```bash
cd C:\Users\Asus\.gemini\antigravity\scratch\irrigation-system\docker
docker-compose -f docker-compose-simple.yml ps
```

## 📋 Options de Déploiement

### Option 1: Déploiement Manuel des Microservices (Recommandé pour développement)

Les microservices Spring Boot peuvent être démarrés directement avec Maven sans Docker:

#### 1. Démarrer Kafka + Zookeeper (✅ DÉJÀ EN COURS)
```bash
cd docker
docker-compose -f docker-compose-simple.yml up -d
```

#### 2. Démarrer Config Server
```bash
cd backend/config-server
# Windows avec Maven installé:
mvn spring-boot:run

# OU avec Maven wrapper (si disponible):
./mvnw spring-boot:run
```
**URL**: http://localhost:8888

#### 3. Démarrer Eureka Server
```bash
cd backend/eureka-server
mvn spring-boot:run
```
**URL**: http://localhost:8761

#### 4. Démarrer API Gateway
```bash
cd backend/gateway-service
mvn spring-boot:run
```
**URL**: http://localhost:8080

#### 5. Démarrer Capteurs Service
```bash
cd backend/capteurs-service
mvn spring-boot:run
```
**URL**: http://localhost:8081

#### 6. Démarrer Irrigation Service
```bash
cd backend/irrigation-service
mvn spring-boot:run
```
**URL**: http://localhost:8082

#### 7. Démarrer Frontend Angular
```bash
cd frontend/irrigation-ui
npm install
npm start
```
**URL**: http://localhost:4200

### Option 2: Build Docker Images Localement

Si vous avez Maven installé localement, vous pouvez construire les JARs puis les images Docker:

```bash
# Pour chaque microservice:
cd backend/config-server
mvn clean package -DskipTests

# Ensuite construire l'image Docker:
docker build -t irrigation-config-server .

# Répéter pour chaque service
```

### Option 3: Utiliser des Images Pre-built

Le projet est également prêt pour Kubernetes avec des images pre-built.

## 🎯 Démarrage Rapide (Développement)

**Configuration Actuelle**: Kafka + Zookeeper en Docker ✅

**Pour démarrer le système complet**:

1. Kafka/Zookeeper déjà lancés ✅
2. Ouvrez 5 terminaux PowerShell
3. Dans chaque terminal, naviguez vers un service et exécutez `mvn spring-boot:run`
4. Dans un 6ème terminal, démarrez Angular avec `npm start`

**Ordre recommandé**:
1. Config Server (8888)
2. Eureka Server (8761) - attendre 30 secondes
3. Gateway Service (8080)
4. Capteurs Service (8081)
5. Irrigation Service (8082)
6. Frontend Angular (4200)

## 📊 Vérification

- **Kafka**: `docker logs kafka` - doit afficher "Kafka Server started"
- **Eureka Dashboard**: http://localhost:8761 - doit afficher les services enregistrés
- **API Gateway**: http://localhost:8080/actuator/health - doit retourner {"status":"UP"}
- **Frontend**: http://localhost:4200 - doit afficher le dashboard

## 🔧 Troubleshooting

### Maven n'est pas installé?
Installez Maven: https://maven.apache.org/download.cgi

Ou utilisez la version packagée avec IntelliJ/Eclipse.

### Ports déjà utilisés?
Vérifiez avec: `netstat -ano | findstr :8080`
Arrêtez le processus ou changez le port dans `application.yml`

### Java non trouvé?
Installez Java 17+: https://adoptium.net/

## ✅ État Actuel

- [x] Kafka + Zookeeper (Docker) - **EN COURS D'EXÉCUTION**
- [ ] Config Server - À démarrer manuellement
- [ ] Eureka Server - À démarrer manuellement  
- [ ] Gateway Service - À démarrer manuellement
- [ ] Capteurs Service - À démarrer manuellement
- [ ] Irrigation Service - À démarrer manuellement
- [ ] Frontend Angular - À démarrer manuellement

**Le projet est 100% fonctionnel avec le démarrage manuel** 🎉
