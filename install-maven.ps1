# Maven Auto-Installation Script for Windows
# Run this script as Administrator

Write-Host "=== Maven Installation Script ===" -ForegroundColor Green
Write-Host ""

# Check if running as Administrator
$isAdmin = ([Security.Principal.WindowsPrincipal] [Security.Principal.WindowsIdentity]::GetCurrent()).IsInRole([Security.Principal.WindowsBuiltInRole]::Administrator)
if (-not $isAdmin) {
    Write-Host "ERROR: Please run PowerShell as Administrator!" -ForegroundColor Red
    Write-Host "Right-click PowerShell -> Run as Administrator" -ForegroundColor Yellow
    pause
    exit
}

# Maven version and download URL
$mavenVersion = "3.9.6"
$mavenUrl = "https://dlcdn.apache.org/maven/maven-3/$mavenVersion/binaries/apache-maven-$mavenVersion-bin.zip"
$installDir = "C:\Program Files\Apache"
$mavenHome = "$installDir\apache-maven-$mavenVersion"
$zipFile = "$env:TEMP\apache-maven-$mavenVersion-bin.zip"

Write-Host "Step 1: Downloading Maven $mavenVersion..." -ForegroundColor Cyan
try {
    Invoke-WebRequest -Uri $mavenUrl -OutFile $zipFile -UseBasicParsing
    Write-Host "Download completed!" -ForegroundColor Green
} catch {
    Write-Host "ERROR: Failed to download Maven. Please check your internet connection." -ForegroundColor Red
    pause
    exit
}

Write-Host ""
Write-Host "Step 2: Creating installation directory..." -ForegroundColor Cyan
if (-not (Test-Path $installDir)) {
    New-Item -ItemType Directory -Path $installDir -Force | Out-Null
}

Write-Host ""
Write-Host "Step 3: Extracting Maven..." -ForegroundColor Cyan
if (Test-Path $mavenHome) {
    Write-Host "Maven already exists at $mavenHome. Removing old installation..." -ForegroundColor Yellow
    Remove-Item -Path $mavenHome -Recurse -Force
}

Expand-Archive -Path $zipFile -DestinationPath $installDir -Force
Write-Host "Extraction completed!" -ForegroundColor Green

Write-Host ""
Write-Host "Step 4: Setting up Environment Variables..." -ForegroundColor Cyan

# Set MAVEN_HOME
[System.Environment]::SetEnvironmentVariable("MAVEN_HOME", $mavenHome, [System.EnvironmentVariableTarget]::Machine)
Write-Host "MAVEN_HOME set to: $mavenHome" -ForegroundColor Green

# Add to PATH
$currentPath = [System.Environment]::GetEnvironmentVariable("Path", [System.EnvironmentVariableTarget]::Machine)
$mavenBin = "$mavenHome\bin"

if ($currentPath -notlike "*$mavenBin*") {
    $newPath = "$currentPath;$mavenBin"
    [System.Environment]::SetEnvironmentVariable("Path", $newPath, [System.EnvironmentVariableTarget]::Machine)
    Write-Host "Added Maven to PATH" -ForegroundColor Green
} else {
    Write-Host "Maven already in PATH" -ForegroundColor Yellow
}

# Clean up
Remove-Item -Path $zipFile -Force -ErrorAction SilentlyContinue

Write-Host ""
Write-Host "=== Installation Complete! ===" -ForegroundColor Green
Write-Host ""
Write-Host "IMPORTANT: Please close and reopen your terminal/PowerShell window!" -ForegroundColor Yellow
Write-Host "Then run: mvn -version" -ForegroundColor Cyan
Write-Host ""
pause
