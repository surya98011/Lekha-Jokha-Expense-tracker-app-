$headers = @{
    "Content-Type" = "application/json"
}

$body = @{
    source = "Test Salary"
    amount = 5000
    date = "2023-10-27"
} | ConvertTo-Json

try {
    Write-Host "Creating Income..."
    $response = Invoke-RestMethod -Uri "http://localhost:8080/api/incomes" -Method Post -Headers $headers -Body $body
    Write-Host "Created:"
    $response | Format-List

    Write-Host "Fetching Incomes..."
    $incomes = Invoke-RestMethod -Uri "http://localhost:8080/api/incomes" -Method Get
    Write-Host "Incomes Count: $($incomes.Count)"
    $incomes | Format-Table
} catch {
    Write-Error $_
}
