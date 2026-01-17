$baseUrl = "http://localhost:8080/api"
$ErrorActionPreference = "Stop"

function Post-Data($endpoint, $body) {
    try {
        $json = $body | ConvertTo-Json -Depth 10
        $resp = Invoke-RestMethod -Uri "$baseUrl/$endpoint" -Method Post -Body $json -ContentType "application/json"
        return $resp
    } catch {
        Write-Host "Error POSTing to ${endpoint}: $($_.Exception.Message)" -ForegroundColor Red
        return $null
    }
}

Write-Host "--- SYSTEM POPULATION V3: STARTING ---" -ForegroundColor Cyan

# 1. Create Sensors
Write-Host "Creating Sensors..."
$s1 = Post-Data "capteurs" @{ type="HUMIDITE"; localisation="Potager Nord"; etat="ACTIF" }
$s2 = Post-Data "capteurs" @{ type="TEMPERATURE"; localisation="Potager Nord"; etat="ACTIF" }
$s3 = Post-Data "capteurs" @{ type="HUMIDITE"; localisation="Serre Tropicale"; etat="ACTIF" }
$s4 = Post-Data "capteurs" @{ type="HUMIDITE"; localisation="Verger Pommes"; etat="ACTIF" }
$s5 = Post-Data "capteurs" @{ type="TEMPERATURE"; localisation="Serre Tropicale"; etat="ACTIF" }

# 2. Create Plots
Write-Host "Creating Plots..."
$p1 = Post-Data "parcelles" @{ nom="Tomates & Poivrons"; superficie=5.5; seuilHumiditMin=45.0; seuilHumiditMax=75.0; capteurId=$s1.id }
$p2 = Post-Data "parcelles" @{ nom="Orchidées Exotiques"; superficie=1.2; seuilHumiditMin=60.0; seuilHumiditMax=85.0; capteurId=$s3.id }
$p3 = Post-Data "parcelles" @{ nom="Pommiers Jeunes"; superficie=12.0; seuilHumiditMin=30.0; seuilHumiditMax=60.0; capteurId=$s4.id }

# 3. Create Measurements (History)
Write-Host "Injecting Measurement History..."
# For Potager Nord (Sensor 1)
$vals = @(48.2, 47.5, 46.1, 44.8) # Dropping humidity
foreach ($v in $vals) {
    Post-Data "mesures" @{ capteurId=$s1.id; valeur=$v; unite="%" } | Out-Null
}
# Temperature
Post-Data "mesures" @{ capteurId=$s2.id; valeur=24.5; unite="°C" } | Out-Null
Post-Data "mesures" @{ capteurId=$s5.id; valeur=29.8; unite="°C" } | Out-Null

# 4. Create Actions
Write-Host "Creating Irrigation Actions..."
# Finished action for Orchard
Post-Data "actions" @{
    parcelleId = $p3.id
    duree = 45
    volumeEau = 450.0
    statut = "TERMINEE"
    humidityValue = 29.5
} | Out-Null

# Ongoing action for Tomatoes (since humidity was 44.8 < 45.0)
Post-Data "actions" @{
    parcelleId = $p1.id
    duree = 30
    volumeEau = 200.0
    statut = "EN_COURS"
    humidityValue = 44.8
} | Out-Null

Write-Host "`n--- POPULATION COMPLETE ---" -ForegroundColor Green
Write-Host "Summary:"
Write-Host " - 5 Sensors"
Write-Host " - 3 Plots (Tomatoes, Orchids, Apples)"
Write-Host " - 10+ Measurements"
Write-Host " - 2 Irrigation Actions (1 active)"
