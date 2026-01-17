# 🔧 DIAGNOSTIC ET SOLUTION DES PROBLÈMES

## ❌ PROBLÈME IDENTIFIÉ

**Le système ne fonctionne pas car les services backend NE SONT PAS TOUS DÉMARRÉS.**

### Erreur Principale
```
ERR_CONNECTION_REFUSED sur http://localhost:8080
```

**Signification** : Le **API Gateway** (port 8080) n'est PAS en cours d'exécution.

Sans le Gateway :
- ❌ Frontend ne peut pas appeler les APIs
- ❌ Impossible de créer des capteurs
- ❌ Impossible de créer des parcelles
- ❌ Aucune donnée ne s'affiche

---

## ✅ SOLUTION : Démarrer TOUS les Services

Vous devez avoir **6 terminaux actifs** au total :

### Services à Démarrer

1. **Config Server** (port 8888) - VÉRIFIER SI ACTIF
2. **Eureka Server** (port 8761) - PROBABLEMENT PAS DÉMARRÉ
3. **API Gateway** (port 8080) - ❌ PAS DÉMARRÉ (c'est le problème!)
4. **Capteurs Service** (port 8081) - PROBABLEMENT PAS DÉMARRÉ
5. **Irrigation Service** (port 8082) - ✅ ACTIF (vous l'avez lancé)
6. **Frontend Angular** (port 4200) - ✅ ACTIF

---

## 🚀 DÉMARRAGE RAPIDE

### Option A : Script Automatique (RECOMMANDÉ)

```powershell
cd C:\Users\Asus\.gemini\antigravity\scratch\irrigation-system
.\start-all-services.bat
```

Ce script ouvrira automatiquement 5 fenêtres et démarrera tous les services.

---

### Option B : Manuel (Si le script ne fonctionne pas)

Ouvrez **5 NOUVEAUX terminaux PowerShell** et exécutez :

**Terminal 1 - Config Server** :
```powershell
cd C:\Users\Asus\.gemini\antigravity\scratch\irrigation-system\backend\config-server
mvn spring-boot:run
```
⏰ **ATTENDEZ 30 secondes** jusqu'à voir "Started ConfigServerApplication"

---

**Terminal 2 - Eureka Server** :
```powershell
cd C:\Users\Asus\.gemini\antigravity\scratch\irrigation-system\backend\eureka-server
mvn spring-boot:run
```
⏰ **ATTENDEZ 40 secondes** jusqu'à voir "Started EurekaServerApplication"

---

**Terminal 3 - API Gateway** ⭐ **LE PLUS IMPORTANT** :
```powershell
cd C:\Users\Asus\.gemini\antigravity\scratch\irrigation-system\backend\gateway-service
mvn spring-boot:run
```
⏰ **ATTENDEZ 30 secondes** jusqu'à voir "Started GatewayServiceApplication"

---

**Terminal 4 - Capteurs Service** :
```powershell
cd C:\Users\Asus\.gemini\antigravity\scratch\irrigation-system\backend\capteurs-service
mvn spring-boot:run
```
⏰ **ATTENDEZ 30 secondes**

---

**Terminal 5 - Irrigation Service** :
```powershell
cd C:\Users\Asus\.gemini\antigravity\scratch\irrigation-system\backend\irrigation-service
mvn spring-boot:run
```
(Si déjà lancé, pas besoin de relancer)

---

## ✅ VÉRIFICATION

Une fois TOUS les services démarrés (attendez 3-5 minutes total) :

### 1. Vérifiez Eureka Dashboard
Ouvrez : http://localhost:8761

Vous DEVEZ voir **4 services enregistrés** :
- GATEWAY-SERVICE ✅
- CAPTEURS-SERVICE ✅
- IRRIGATION-SERVICE ✅
- (possiblement CONFIG-SERVER)

### 2. Testez le Gateway
Ouvrez : http://localhost:8080/actuator/health

Doit retourner :
```json
{"status":"UP"}
```

### 3. Testez la Création de Capteur

Retournez sur http://localhost:4200/sensors

Créez un capteur :
- Type : Humidité
- Localisation : Test
- État : Actif
- Cliquez "Créer"

**Cette fois, le capteur devrait apparaître dans la table !** ✅

---

## 📋 Checklist de Démarrage

- [ ] Config Server démarre (8888)
- [ ] Eureka Server démarre (8761)
- [ ] **API Gateway démarre (8080)** ⭐ CRITIQUE
- [ ] Capteurs Service démarre (8081)
- [ ] Irrigation Service démarre (8082)
- [ ] Attendre 2-3 minutes pour que tout se stabilise
- [ ] Vérifier Eureka Dashboard affiche 4 services
- [ ] Tester http://localhost:8080/actuator/health
- [ ] Tester création capteur sur http://localhost:4200

---

## 🔍 Si ça ne fonctionne toujours pas

### Problème 1 : "Port déjà utilisé"
```
ERROR: Port 8080 is already in use
```

**Solution** :
```powershell
# Trouver le processus
netstat -ano | findstr :8080

# Tuer le processus (remplacer PID par le numéro affiché)
taskkill /PID <PID> /F
```

### Problème 2 : Services ne démarrent pas
Vérifiez les logs dans chaque terminal pour voir les erreurs Maven.

### Problème 3 : "Cannot connect to Eureka"
Le Config Server et Eureka Server doivent démarrer EN PREMIER avant les autres services.

---

## ⚡ ASTUCE RAPIDE

Si vous voulez tout redémarrer proprement :

1. Fermez TOUS les terminaux actifs (Ctrl+C)
2. Exécutez : `.\start-all-services.bat`
3. Attendez 3-4 minutes
4. Testez http://localhost:4200

---

**LE PROBLÈME N'EST PAS DANS LE CODE - C'EST JUSTE QUE LES SERVICES NE SONT PAS TOUS DÉMARRÉS !** 🎯
