# 🚀 Guide de Démarrage Manuel - Pas à Pas

## ✅ État Actuel

- [x] Kafka (port 9092) - Docker
- [x] Zookeeper (port 2181) - Docker  
- [x] **Config Server (port 8888)** - EN COURS (2m49s)
- [ ] Eureka Server (port 8761)
- [ ] API Gateway (port 8080)
- [ ] Capteurs Service (port 8081)
- [ ] Irrigation Service (port 8082)
- [ ] Frontend Angular (port 4200)

---

## 📋 Instructions Pas à Pas

### **Étape 1 : Vérifier Config Server** ✅ DÉJÀ FAIT

Le Config Server tourne déjà. Vérifiez qu'il est prêt en ouvrant :
```
http://localhost:8888/actuator/health
```
Devrait retourner : `{"status":"UP"}`

---

### **Étape 2 : Démarrer Eureka Server**

**Ouvrez un NOUVEAU terminal PowerShell** et exécutez :

```powershell
cd C:\Users\Asus\.gemini\antigravity\scratch\irrigation-system\backend\eureka-server
mvn spring-boot:run
```

**Attendez 30-40 secondes** jusqu'à voir : `Started EurekaServerApplication`

**Vérification** : http://localhost:8761
- Vous devriez voir le dashboard Eureka

---

### **Étape 3 : Démarrer API Gateway**

**Ouvrez un NOUVEAU terminal PowerShell** et exécutez :

```powershell
cd C:\Users\Asus\.gemini\antigravity\scratch\irrigation-system\backend\gateway-service
mvn spring-boot:run
```

**Attendez 20-30 secondes** jusqu'à voir : `Started GatewayServiceApplication`

**Vérification** : http://localhost:8080/actuator/health
- Devrait retourner `{"status":"UP"}`

---

### **Étape 4 : Démarrer Capteurs Service**

**Ouvrez un NOUVEAU terminal PowerShell** et exécutez :

```powershell
cd C:\Users\Asus\.gemini\antigravity\scratch\irrigation-system\backend\capteurs-service
mvn spring-boot:run
```

**Attendez 20-30 secondes** jusqu'à voir : `Started CapteursServiceApplication`

**Vérification** : http://localhost:8081/actuator/health

---

### **Étape 5 : Démarrer Irrigation Service**

**Ouvrez un NOUVEAU terminal PowerShell** et exécutez :

```powershell
cd C:\Users\Asus\.gemini\antigravity\scratch\irrigation-system\backend\irrigation-service
mvn spring-boot:run
```

**Attendez 20-30 secondes** jusqu'à voir : `Started IrrigationServiceApplication`

**Vérification** : http://localhost:8082/actuator/health

---

### **Étape 6 : Vérifier Eureka Dashboard**

Ouvrez : http://localhost:8761

Vous devriez voir **4 services enregistrés** :
- GATEWAY-SERVICE
- CAPTEURS-SERVICE
- IRRIGATION-SERVICE
- (et possiblement CONFIG-SERVER)

---

### **Étape 7 : Démarrer Frontend Angular**

**Ouvrez un NOUVEAU terminal PowerShell** et exécutez :

```powershell
cd C:\Users\Asus\.gemini\antigravity\scratch\irrigation-system\frontend\irrigation-ui
npm install
```

**Attendez** que npm installe toutes les dépendances (1-2 minutes)

Puis :

```powershell
npm start
```

**Attendez** que Angular compile (30-60 secondes)

**Vérification** : http://localhost:4200
- L'application Angular devrait s'afficher !

---

## 🎯 URLs Finales pour Utiliser le Système

| Service | URL | Description |
|---------|-----|-------------|
| **Frontend** | http://localhost:4200 | 🌟 **INTERFACE PRINCIPALE** |
| Eureka Dashboard | http://localhost:8761 | Voir tous les services |
| API Gateway | http://localhost:8080 | Point d'entrée API |
| Config Server | http://localhost:8888 | Configuration |
| Capteurs | http://localhost:8081 | API Capteurs |
| Irrigation | http://localhost:8082 | API Irrigation |

---

## 🌟 Comment Utiliser l'Application

### **1. Accédez au Frontend**
```
http://localhost:4200
```

### **2. Navigation**
- **Dashboard** - Vue d'ensemble avec statistiques
- **Capteurs** - Créer et gérer les capteurs
- **Parcelles** - Créer et gérer les parcelles d'irrigation
- **Historique** - Voir toutes les actions d'irrigation

### **3. Scénario de Test Complet**

**A. Créer un capteur d'humidité**
1. Cliquez sur "Capteurs" dans le menu
2. Remplissez le formulaire :
   - Type : Humidité
   - Localisation : "Parcelle A - Zone Nord"
   - État : Actif
3. Cliquez "Créer"
4. **Notez l'ID du capteur créé** (ex: 1)

**B. Créer une parcelle**
1. Cliquez sur "Parcelles"
2. Remplissez :
   - Nom : "Parcelle A"
   - Superficie : 2.5
   - Seuil minimum : 30
   - Seuil maximum : 70
   - ID Capteur : 1 (l'ID du capteur créé)
3. Cliquez "Créer"

**C. Créer une mesure d'humidité BASSE (pour déclencher l'irrigation)**

Utilisez Postman ou cURL :

```bash
curl -X POST http://localhost:8080/api/mesures \
  -H "Content-Type: application/json" \
  -d "{\"capteurId\": 1, \"valeur\": 25.0, \"unite\": \"%\"}"
```

**D. Observer le résultat**
1. Allez dans "Historique"
2. Vous devriez voir une **nouvelle action d'irrigation** créée automatiquement !
3. L'action affiche :
   - Parcelle ID
   - Durée calculée
   - Volume d'eau calculé
   - Humidité qui a déclenché l'action (25%)

---

## 🔧 Dépannage

### Un service ne démarre pas ?
- Vérifiez que les services précédents sont bien démarrés
- Attendez 30 secondes de plus
- Vérifiez les logs dans le terminal pour les erreurs

### Port déjà utilisé ?
```powershell
netstat -ano | findstr :8080
```
Tuez le processus ou changez le port

### Problème de connexion Kafka ?
Vérifiez que Kafka est actif :
```powershell
docker ps
```
Devrait afficher "kafka" et "zookeeper"

---

## 📊 Ordre de Démarrage Résumé

```
1. Config Server (8888)     ✅ DÉJÀ FAIT
2. Eureka Server (8761)     ⏸️ ATTENDEZ 30s
3. API Gateway (8080)       ⏸️ ATTENDEZ 30s
4. Capteurs Service (8081)  ⏸️ ATTENDEZ 20s
5. Irrigation Service (8082)⏸️ ATTENDEZ 20s
6. Frontend Angular (4200)  
```

**Temps total estimé** : 5-7 minutes pour tout démarrer

---

## ✅ Checklist de Vérification

- [ ] Config Server répond sur port 8888
- [ ] Eureka Dashboard accessible sur 8761
- [ ] Gateway répond sur port 8080
- [ ] Tous les services visibles dans Eureka
- [ ] Frontend Angular accessible sur 4200
- [ ] Création de capteur fonctionne
- [ ] Création de parcelle fonctionne
- [ ] Irrigation automatique se déclenche

**Bonne chance ! 🚀**
