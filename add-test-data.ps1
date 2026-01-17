# Script PowerShell pour ajouter des données de test
# Exécutez: .\add-test-data.ps1

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Ajout de données de test" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Créer 3 capteurs
Write-Host "[1/5] Création des capteurs..." -ForegroundColor Yellow

$capteur1 = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/capteurs" `
  -ContentType "application/json" `
  -Body '{"type":"HUMIDITE","localisation":"Parcelle A - Zone Nord","etat":"ACTIF"}'

$capteur2 = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/capteurs" `
  -ContentType "application/json" `
  -Body '{"type":"HUMIDITE","localisation":"Parcelle B - Zone Sud","etat":"ACTIF"}'

$capteur3 = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/capteurs" `
  -ContentType "application/json" `
  -Body '{"type":"TEMPERATURE","localisation":"Parcelle A - Zone Nord","etat":"ACTIF"}'

Write-Host "  ✓ Capteur 1 (Humidité) créé avec ID: $($capteur1.id)" -ForegroundColor Green
Write-Host "  ✓ Capteur 2 (Humidité) créé avec ID: $($capteur2.id)" -ForegroundColor Green
Write-Host "  ✓ Capteur 3 (Température) créé avec ID: $($capteur3.id)" -ForegroundColor Green
Write-Host ""

# Créer 2 parcelles
Write-Host "[2/5] Création des parcelles..." -ForegroundColor Yellow

$parcelleBody1 = @{
    nom = "Parcelle A - Tomates"
    superficie = 2.5
    seuilHumiditMin = 30.0
    seuilHumiditMax = 70.0
    capteurId = $capteur1.id
} | ConvertTo-Json

$parcelleBody2 = @{
    nom = "Parcelle B - Maïs"
    superficie = 5.0
    seuilHumiditMin = 25.0
    seuilHumiditMax = 65.0
    capteurId = $capteur2.id
} | ConvertTo-Json

$parcelle1 = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/parcelles" `
  -ContentType "application/json" -Body $parcelleBody1

$parcelle2 = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/parcelles" `
  -ContentType "application/json" -Body $parcelleBody2

Write-Host "  ✓ Parcelle A (2.5 ha) créée avec ID: $($parcelle1.id)" -ForegroundColor Green
Write-Host "  ✓ Parcelle B (5.0 ha) créée avec ID: $($parcelle2.id)" -ForegroundColor Green
Write-Host ""

# Créer mesures normales
Write-Host "[3/5] Ajout de mesures normales..." -ForegroundColor Yellow

$mesure1Body = @{
    capteurId = $capteur1.id
    valeur = 50.0
    unite = "%"
} | ConvertTo-Json

Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/mesures" `
  -ContentType "application/json" -Body $mesure1Body | Out-Null

Write-Host "  ✓ Mesure 1: Humidité 50% (normal)" -ForegroundColor Green

$mesure2Body = @{
    capteurId = $capteur3.id
    valeur = 28.5
    unite = "°C"
} | ConvertTo-Json

Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/mesures" `
  -ContentType "application/json" -Body $mesure2Body | Out-Null

Write-Host "  ✓ Mesure 2: Température 28.5°C" -ForegroundColor Green
Write-Host ""

# Créer mesures qui déclenchent l'irrigation
Write-Host "[4/5] Ajout de mesures BASSES (déclenchement irrigation)..." -ForegroundColor Yellow

$mesure3Body = @{
    capteurId = $capteur1.id
    valeur = 22.0
    unite = "%"
} | ConvertTo-Json

Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/mesures" `
  -ContentType "application/json" -Body $mesure3Body | Out-Null

Write-Host "  ✓ Mesure 3: Humidité 22% → IRRIGATION DÉCLENCHÉE (Parcelle A)" -ForegroundColor Red

Start-Sleep -Seconds 1

$mesure4Body = @{
    capteurId = $capteur2.id
    valeur = 20.0
    unite = "%"
} | ConvertTo-Json

Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/mesures" `
  -ContentType "application/json" -Body $mesure4Body | Out-Null

Write-Host "  ✓ Mesure 4: Humidité 20% → IRRIGATION DÉCLENCHÉE (Parcelle B)" -ForegroundColor Red
Write-Host ""

# Vérifier les actions d'irrigation
Write-Host "[5/5] Vérification des actions d'irrigation..." -ForegroundColor Yellow

Start-Sleep -Seconds 2

$actions = Invoke-RestMethod -Method Get -Uri "http://localhost:8080/api/actions"

Write-Host "  ✓ Nombre d'actions créées: $($actions.Count)" -ForegroundColor Green

foreach ($action in $actions) {
    Write-Host "    → Action ID $($action.id): Parcelle $($action.parcelleId), Durée: $($action.duree) min, Volume: $([math]::Round($action.volumeEau, 0)) L, Statut: $($action.statut)" -ForegroundColor Cyan
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "✓ DONNÉES DE TEST AJOUTÉES AVEC SUCCÈS!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Résumé:" -ForegroundColor White
Write-Host "  • Capteurs créés: 3 (2 humidité, 1 température)" -ForegroundColor White
Write-Host "  • Parcelles créées: 2 (2.5 ha et 5.0 ha)" -ForegroundColor White
Write-Host "  • Mesures ajoutées: 4" -ForegroundColor White
Write-Host "  • Actions irrigation: $($actions.Count)" -ForegroundColor White
Write-Host ""
Write-Host "URLs à visiter:" -ForegroundColor Yellow
Write-Host "  → Dashboard:   http://localhost:4200" -ForegroundColor Cyan
Write-Host "  → Capteurs:    http://localhost:4200/sensors" -ForegroundColor Cyan
Write-Host "  → Parcelles:   http://localhost:4200/plots" -ForegroundColor Cyan
Write-Host "  → Historique:  http://localhost:4200/history" -ForegroundColor Cyan
Write-Host "  → Eureka:      http://localhost:8761" -ForegroundColor Cyan
Write-Host ""
