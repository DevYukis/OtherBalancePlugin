# Script de Build com Gradle para OtherBalances
Write-Host "================================================" -ForegroundColor Cyan
Write-Host "   OtherBalances - Build com Gradle" -ForegroundColor Yellow
Write-Host "================================================" -ForegroundColor Cyan
Write-Host ""

# Verificar se Gradle esta instalado
$gradleCommand = Get-Command gradle -ErrorAction SilentlyContinue

if ($null -eq $gradleCommand) {
    Write-Host "Gradle nao encontrado no PATH!" -ForegroundColor Red
    Write-Host ""
    Write-Host "Reabra o PowerShell para atualizar o PATH ou execute:" -ForegroundColor Yellow
    Write-Host "  refreshenv" -ForegroundColor Cyan
    Write-Host ""
    Write-Host "Se ainda nao funcionar, adicione manualmente ao PATH:" -ForegroundColor Yellow
    Write-Host "  C:\Gradle\gradle-X.X\bin" -ForegroundColor Cyan
    exit 1
}

Write-Host "Gradle encontrado!" -ForegroundColor Green
gradle --version
Write-Host ""

Write-Host "Gerando Gradle Wrapper..." -ForegroundColor Yellow
gradle wrapper --gradle-version 7.6

Write-Host ""
Write-Host "Executando build..." -ForegroundColor Yellow
.\gradlew clean build

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "================================================" -ForegroundColor Green
    Write-Host "   BUILD COM SUCESSO!" -ForegroundColor Green
    Write-Host "================================================" -ForegroundColor Green
    Write-Host ""
    Write-Host "Plugin gerado em:" -ForegroundColor Cyan
    Write-Host "  build\libs\OtherBalances-1.0.0.jar" -ForegroundColor White
    Write-Host ""
} else {
    Write-Host ""
    Write-Host "Erro no build!" -ForegroundColor Red
}
