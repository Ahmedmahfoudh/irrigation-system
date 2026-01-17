$ErrorActionPreference = "Stop"
$baseUrl = "http://localhost:8080/api"

Write-Host "--- FORCE INJECTION V2 ---" -ForegroundColor Cyan

try {
    # 1. Get Sensors to find a valid ID
    Write-Host "Fetching Sensors..."
    $capteurs = Invoke-RestMethod -Uri "$baseUrl/capteurs" -Method Get
    
    if ($capteurs.Count -eq 0) {
        Write-Host "No sensors found! Creating one..."
        $newSensor = @{
            type = "HUMIDITE"
            localisation = "Zone Test Script"
            etat = "ACTIF"
        } | ConvertTo-Json
        
        $capteur = Invoke-RestMethod -Uri "$baseUrl/capteurs" -Method Post -Body $newSensor -ContentType "application/json"
        $capteurId = $capteur.id
        Write-Host "Created new Sensor ID: $capteurId" -ForegroundColor Green
    } else {
        $capteurId = $capteurs[0].id
        Write-Host "Using existing Sensor ID: $capteurId" -ForegroundColor Yellow
    }

    # 2. Inject Measurement
    Write-Host "Injecting Measurement for Sensor $capteurId..."
    $mesureData = @{
        capteurId = $capteurId
        valeur = 65.5
        unite = "%"
    } | ConvertTo-Json

    $response = Invoke-RestMethod -Uri "$baseUrl/mesures" -Method Post -Body $mesureData -ContentType "application/json"
    Write-Host "SUCCESS: Created Measurement ID $($response.id) with value $($response.valeur)%" -ForegroundColor Green

    # 3. Verify
    Write-Host "Verifying list..."
    $list = Invoke-RestMethod -Uri "$baseUrl/mesures" -Method Get
    Write-Host "Total Measurements in DB: $($list.Count)" -ForegroundColor Cyan
    
} catch {
    Write-Host "ERROR: $($_.Exception.Message)" -ForegroundColor Red
    if ($_.Exception.Response) {
        $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
        Write-Host "Details: $($reader.ReadToEnd())" -ForegroundColor Red
    }
}
