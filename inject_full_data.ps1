$baseUrl = "http://localhost:8080/api"

function Invoke-ApiRequest {
    param (
        [string]$Uri,
        [string]$Method,
        [hashtable]$Body
    )
    try {
        $jsonBody = $Body | ConvertTo-Json -Depth 100
        $response = Invoke-RestMethod -Uri $Uri -Method $Method -ContentType "application/json" -Body $jsonBody -ErrorAction Stop
        return $response
    } catch {
        Write-Host "Error calling $Uri ($Method): $($_.Exception.Message)" -ForegroundColor Red
        if ($_.Exception.Response) {
             $stream = $_.Exception.Response.GetResponseStream()
             $reader = New-Object System.IO.StreamReader($stream)
             Write-Host "Server Response: $($reader.ReadToEnd())" -ForegroundColor Red
        }
    }
    return $null
}

Write-Host "--- Starting Data Injection ---" -ForegroundColor Cyan

# 1. Create Capteurs (Sensors)
Write-Host "Creating Sensors..."
$capteur1 = Invoke-ApiRequest -Uri "$baseUrl/capteurs" -Method Post -Body @{
    type = "HUMIDITE"
    localisation = "Serre A - Nord"
    etat = "ACTIF"
}
$capteur2 = Invoke-ApiRequest -Uri "$baseUrl/capteurs" -Method Post -Body @{
    type = "TEMPERATURE"
    localisation = "Serre A - Sud"
    etat = "ACTIF"
}

if ($capteur1) { Write-Host "Created Sensor ID: $($capteur1.id)" -ForegroundColor Green }
if ($capteur2) { Write-Host "Created Sensor ID: $($capteur2.id)" -ForegroundColor Green }

# 2. Create Parcelles (Plots)
Write-Host "`nCreating Plots..."
# Note: capteurId is optional, but linking it is good.
$parcelle1 = Invoke-ApiRequest -Uri "$baseUrl/parcelles" -Method Post -Body @{
    nom = "Parcelle Tomates"
    superficie = 1.5
    seuilHumiditMin = 40
    seuilHumiditMax = 70
    capteurId = $capteur1.id
}

if ($parcelle1) { Write-Host "Created Plot ID: $($parcelle1.id)" -ForegroundColor Green }

# 3. Create Mesures (Measurements)
Write-Host "`nCreating Measurements..."
if ($capteur1) {
    $mesure1 = Invoke-ApiRequest -Uri "$baseUrl/mesures" -Method Post -Body @{
        capteurId = $capteur1.id
        valeur = 45.5
        unite = "%"
    }
    if ($mesure1) { Write-Host "Created Measurement for Sensor $($capteur1.id): $($mesure1.valeur)%" -ForegroundColor Green }

    $mesure2 = Invoke-ApiRequest -Uri "$baseUrl/mesures" -Method Post -Body @{
        capteurId = $capteur1.id
        valeur = 42.0
        unite = "%"
    }
     if ($mesure2) { Write-Host "Created Measurement for Sensor $($capteur1.id): $($mesure2.valeur)%" -ForegroundColor Green }
}

# 4. Create Actions (Irrigation)
Write-Host "`nCreating Irrigation Actions..."
if ($parcelle1) {
    $action1 = Invoke-ApiRequest -Uri "$baseUrl/actions" -Method Post -Body @{
        parcelleId = $parcelle1.id
        duree = 30
        volumeEau = 150
        statut = "TERMINEE"
        humidityValue = 42.0
    }
    if ($action1) { Write-Host "Created Action (Done) for Plot $($parcelle1.id)" -ForegroundColor Green }

    $action2 = Invoke-ApiRequest -Uri "$baseUrl/actions" -Method Post -Body @{
        parcelleId = $parcelle1.id
        duree = 60
        volumeEau = 300
        statut = "EN_COURS"
        humidityValue = 40.0
    }
    if ($action2) { Write-Host "Created Action (In Progress) for Plot $($parcelle1.id)" -ForegroundColor Green }
}

Write-Host "`n--- Data Injection Complete ---" -ForegroundColor Cyan
