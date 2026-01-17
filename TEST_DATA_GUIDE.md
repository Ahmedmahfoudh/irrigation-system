# 🎯 Guide de Test Complet - Données et Scénarios

## 📊 Données de Test à Ajouter

### **Méthode 1 : Via l'Interface Angular** (RECOMMANDÉ)

#### 1️⃣ Créer des Capteurs

Allez sur **http://localhost:4200/sensors**

**Capteur 1 - Humidité Parcelle A**
- Type : `HUMIDITE`
- Localisation : `Parcelle A - Zone Nord`
- État : `ACTIF`
- Cliquez sur **Créer**
- **Notez l'ID** (exemple: 1)

**Capteur 2 - Humidité Parcelle B**
- Type : `HUMIDITE`
- Localisation : `Parcelle B - Zone Sud`
- État : `ACTIF`
- Cliquez sur **Créer**
- **Notez l'ID** (exemple: 2)

**Capteur 3 - Température**
- Type : `TEMPERATURE`
- Localisation : `Parcelle A - Zone Nord`
- État : `ACTIF`
- Cliquez sur **Créer**

---

#### 2️⃣ Créer des Parcelles

Allez sur **http://localhost:4200/plots**

**Parcelle A**
- Nom : `Parcelle A - Tomates`
- Superficie : `2.5` (hectares)
- Seuil minimum : `30` (%)
- Seuil maximum : `70` (%)
- ID Capteur : `1` (le premier capteur d'humidité créé)
- Cliquez sur **Créer**

**Parcelle B**
- Nom : `Parcelle B - Maïs`
- Superficie : `5.0`
- Seuil minimum : `25`
- Seuil maximum : `65`
- ID Capteur : `2`
- Cliquez sur **Créer**

---

### **Méthode 2 : Via API (cURL/Postman)**

#### 1️⃣ Créer des Capteurs via API

**Capteur 1 - Humidité**
```bash
curl -X POST http://localhost:8080/api/capteurs \
  -H "Content-Type: application/json" \
  -d "{
    \"type\": \"HUMIDITE\",
    \"localisation\": \"Parcelle A - Zone Nord\",
    \"etat\": \"ACTIF\"
  }"
```

**Capteur 2 - Humidité**
```bash
curl -X POST http://localhost:8080/api/capteurs \
  -H "Content-Type: application/json" \
  -d "{
    \"type\": \"HUMIDITE\",
    \"localisation\": \"Parcelle B - Zone Sud\",
    \"etat\": \"ACTIF\"
  }"
```

**Capteur 3 - Température**
```bash
curl -X POST http://localhost:8080/api/capteurs \
  -H "Content-Type: application/json" \
  -d "{
    \"type\": \"TEMPERATURE\",
    \"localisation\": \"Parcelle A - Zone Nord\",
    \"etat\": \"ACTIF\"
  }"
```

---

#### 2️⃣ Créer des Parcelles via API

**Parcelle A**
```bash
curl -X POST http://localhost:8080/api/parcelles \
  -H "Content-Type: application/json" \
  -d "{
    \"nom\": \"Parcelle A - Tomates\",
    \"superficie\": 2.5,
    \"seuilHumiditMin\": 30.0,
    \"seuilHumiditMax\": 70.0,
    \"capteurId\": 1
  }"
```

**Parcelle B**
```bash
curl -X POST http://localhost:8080/api/parcelles \
  -H "Content-Type: application/json" \
  -d "{
    \"nom\": \"Parcelle B - Maïs\",
    \"superficie\": 5.0,
    \"seuilHumiditMin\": 25.0,
    \"seuilHumiditMax\": 65.0,
    \"capteurId\": 2
  }"
```

---

## 🚀 Scénarios de Test Complets

### **Scénario 1 : Irrigation Automatique Déclenchée**

**Objectif** : Envoyer une mesure d'humidité BASSE pour déclencher l'irrigation automatique

**1. Vérifier les données de base**
- Dashboard : http://localhost:4200
- Vérifiez que vous avez au moins 1 capteur et 1 parcelle

**2. Envoyer une mesure d'humidité BASSE (< 30%)**

```bash
curl -X POST http://localhost:8080/api/mesures \
  -H "Content-Type: application/json" \
  -d "{
    \"capteurId\": 1,
    \"valeur\": 22.0,
    \"unite\": \"%\"
  }"
```

**3. Observer le résultat**
- Allez dans **Historique** : http://localhost:4200/history
- Vous devriez voir une **nouvelle action d'irrigation** créée automatiquement !
- Détails affichés :
  - Parcelle : Parcelle A - Tomates
  - Humidité : 22%
  - Durée calculée : ~37 minutes
  - Volume d'eau : ~2,700 litres
  - Statut : EN_COURS

**Comment ça marche ?**
1. Capteurs Service enregistre la mesure
2. Publie l'événement sur Kafka (topic "mesures")
3. Irrigation Service consomme l'événement via Kafka
4. Compare 22% < 30% (seuil min de la parcelle)
5. Crée automatiquement une action d'irrigation

---

### **Scénario 2 : Humidité Normale (PAS d'irrigation)**

```bash
curl -X POST http://localhost:8080/api/mesures \
  -H "Content-Type: application/json" \
  -d "{
    \"capteurId\": 1,
    \"valeur\": 45.0,
    \"unite\": \"%\"
  }"
```

**Résultat** : Aucune action d'irrigation créée (45% est dans la plage acceptable 30-70%)

---

### **Scénario 3 : Plusieurs Mesures pour Observer l'Évolution**

**Mesure 1 - Humidité OK**
```bash
curl -X POST http://localhost:8080/api/mesures \
  -H "Content-Type: application/json" \
  -d "{\"capteurId\": 1, \"valeur\": 50.0, \"unite\": \"%\"}"
```

**Mesure 2 - Humidité commence à baisser**
```bash
curl -X POST http://localhost:8080/api/mesures \
  -H "Content-Type: application/json" \
  -d "{\"capteurId\": 1, \"valeur\": 35.0, \"unite\": \"%\"}"
```

**Mesure 3 - Humidité trop basse → IRRIGATION**
```bash
curl -X POST http://localhost:8080/api/mesures \
  -H "Content-Type: application/json" \
  -d "{\"capteurId\": 1, \"valeur\": 18.0, \"unite\": \"%\"}"
```

---

### **Scénario 4 : Tester Parcelle B**

```bash
curl -X POST http://localhost:8080/api/mesures \
  -H "Content-Type: application/json" \
  -d "{
    \"capteurId\": 2,
    \"valeur\": 20.0,
    \"unite\": \"%\"
  }"
```

**Résultat** : Action d'irrigation pour Parcelle B avec plus d'eau (superficie 5.0 ha)

---

### **Scénario 5 : Mesures de Température (pas d'irrigation)**

```bash
curl -X POST http://localhost:8080/api/mesures \
  -H "Content-Type: application/json" \
  -d "{
    \"capteurId\": 3,
    \"valeur\": 28.5,
    \"unite\": \"°C\"
  }"
```

**Résultat** : Mesure enregistrée mais aucune irrigation (seules les mesures d'HUMIDITE déclenchent l'irrigation)

---

## 📊 Vérifications dans l'Interface

### **Dashboard** (http://localhost:4200/dashboard)
Devrait afficher :
- ✅ Nombre de capteurs : 3
- ✅ Capteurs actifs : 3
- ✅ Actions d'irrigation : nombre croissant
- ✅ Actions en cours : selon les tests
- ✅ Liste des actions récentes

### **Sensors** (http://localhost:4200/sensors)
- ✅ Table avec 3 capteurs
- ✅ Modifier/Supprimer fonctionnels
- ✅ Statuts en couleur (ACTIF en vert)

### **Plots** (http://localhost:4200/plots)
- ✅ Table avec 2 parcelles
- ✅ Seuils d'humidité affichés
- ✅ Superficie affichée

### **History** (http://localhost:4200/history)
- ✅ Toutes les actions d'irrigation listées
- ✅ Statistiques :
  - Total actions
  - Eau totale utilisée
  - Durée totale
- ✅ Filtrage par statut

---

## 🔍 Vérifier les Logs (Kafka en action)

### **Logs Capteurs Service**
Dans le terminal du Capteurs Service, cherchez :
```
Publishing measurement to Kafka: capteurId=1, value=22.0, type=HUMIDITE
Successfully published measurement to partition 0 with offset 0
```

### **Logs Irrigation Service**
Dans le terminal de l'Irrigation Service, cherchez :
```
Received measurement event from Kafka: capteurId=1, type=HUMIDITE, value=22.0
Evaluating irrigation need for capteur ID: 1
Parcelle 'Parcelle A - Tomates': humidity=22.0, threshold min=30.0
Humidity below threshold! Triggering irrigation for parcelle: Parcelle A - Tomates
Irrigation triggered - Parcelle: Parcelle A - Tomates, Duration: 37 min, Volume: 2700 L
```

---

## 🎯 Données de Test Complètes (Script)

### **PowerShell Script pour Tout Créer**

Sauvegardez ce fichier comme `add-test-data.ps1` :

```powershell
# Créer 3 capteurs
$capteur1 = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/capteurs" -ContentType "application/json" -Body '{"type":"HUMIDITE","localisation":"Parcelle A - Zone Nord","etat":"ACTIF"}'
$capteur2 = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/capteurs" -ContentType "application/json" -Body '{"type":"HUMIDITE","localisation":"Parcelle B - Zone Sud","etat":"ACTIF"}'
$capteur3 = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/capteurs" -ContentType "application/json" -Body '{"type":"TEMPERATURE","localisation":"Parcelle A - Zone Nord","etat":"ACTIF"}'

Write-Host "Capteurs créés: IDs $($capteur1.id), $($capteur2.id), $($capteur3.id)"

# Créer 2 parcelles
$parcelle1 = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/parcelles" -ContentType "application/json" -Body "{`"nom`":`"Parcelle A - Tomates`",`"superficie`":2.5,`"seuilHumiditMin`":30.0,`"seuilHumiditMax`":70.0,`"capteurId`":$($capteur1.id)}"
$parcelle2 = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/parcelles" -ContentType "application/json" -Body "{`"nom`":`"Parcelle B - Maïs`",`"superficie`":5.0,`"seuilHumiditMin`":25.0,`"seuilHumiditMax`":65.0,`"capteurId`":$($capteur2.id)}"

Write-Host "Parcelles créées: IDs $($parcelle1.id), $($parcelle2.id)"

# Créer quelques mesures
Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/mesures" -ContentType "application/json" -Body "{`"capteurId`":$($capteur1.id),`"valeur`":50.0,`"unite`":`"%`"}"
Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/mesures" -ContentType "application/json" -Body "{`"capteurId`":$($capteur1.id),`"valeur`":22.0,`"unite`":`"%`"}"
Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/mesures" -ContentType "application/json" -Body "{`"capteurId`":$($capteur2.id),`"valeur`":20.0,`"unite`":`"%`"}"
Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/mesures" -ContentType "application/json" -Body "{`"capteurId`":$($capteur3.id),`"valeur`":28.5,`"unite`":`"°C`"}"

Write-Host "Mesures créées et irrigation automatique déclenchée!"
Write-Host "Allez sur http://localhost:4200/history pour voir les actions d'irrigation"
```

**Exécution** :
```powershell
cd C:\Users\Asus\.gemini\antigravity\scratch\irrigation-system
.\add-test-data.ps1
```

---

## ✅ Checklist de Test Complet

- [ ] Créer 3 capteurs (2 humidité, 1 température)
- [ ] Créer 2 parcelles avec seuils différents
- [ ] Envoyer mesure humidité normale → Pas d'irrigation
- [ ] Envoyer mesure humidité basse → Irrigation déclenchée
- [ ] Vérifier Dashboard : statistiques mises à jour
- [ ] Vérifier Historique : action d'irrigation visible
- [ ] Vérifier logs Kafka dans les terminaux
- [ ] Tester modification d'un capteur
- [ ] Tester modification d'une parcelle
- [ ] Tester suppression

---

## 🎉 Résultat Attendu

Après avoir ajouté les données et envoyé des mesures :

✅ **Dashboard** affiche les statistiques  
✅ **Sensors** liste tous les capteurs  
✅ **Plots** liste toutes les parcelles  
✅ **History** affiche les actions d'irrigation automatiques  
✅ **Logs** montrent la communication Kafka  
✅ **Eureka** affiche tous les services enregistrés  

**Le système complet fonctionne de bout en bout !** 🚀
