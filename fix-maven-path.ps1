# Fix Maven PATH - Run as Administrator

Write-Host "=== Maven PATH Fix Script ===" -ForegroundColor Green
Write-Host ""

# Check if running as Administrator
$isAdmin = ([Security.Principal.WindowsPrincipal] [Security.Principal.WindowsIdentity]::GetCurrent()).IsInRole([Security.Principal.WindowsBuiltInRole]::Administrator)
if (-not $isAdmin) {
    Write-Host "ERROR: Please run PowerShell as Administrator!" -ForegroundColor Red
    Write-Host "Right-click PowerShell -> Run as Administrator" -ForegroundColor Yellow
    pause
    exit
}

# Common Maven installation paths
$possiblePaths = @(
    "C:\Program Files\Apache\maven",
    "C:\Program Files\Apache\apache-maven-*",
    "C:\apache-maven-*",
    "$env:ProgramFiles\Apache\maven",
    "$env:ProgramFiles\Apache\apache-maven-*"
)

$mavenPath = $null

Write-Host "Searching for Maven installation..." -ForegroundColor Cyan

# Search for Maven
foreach ($basePath in $possiblePaths) {
    $paths = Get-ChildItem -Path (Split-Path $basePath) -Directory -ErrorAction SilentlyContinue | 
             Where-Object { $_.Name -like "apache-maven-*" -or $_.Name -eq "maven" }
    
    foreach ($path in $paths) {
        $mavenBin = Join-Path $path.FullName "bin"
        $mvnCmd = Join-Path $mavenBin "mvn.cmd"
        
        if (Test-Path $mvnCmd) {
            $mavenPath = $path.FullName
            Write-Host "Found Maven at: $mavenPath" -ForegroundColor Green
            break
        }
    }
    
    if ($mavenPath) { break }
}

if (-not $mavenPath) {
    Write-Host ""
    Write-Host "Maven not found in common locations." -ForegroundColor Yellow
    Write-Host "Please enter Maven installation path manually:" -ForegroundColor Cyan
    $mavenPath = Read-Host "Maven path (e.g., C:\apache-maven-3.9.6)"
    
    if (-not (Test-Path $mavenPath)) {
        Write-Host "ERROR: Path does not exist!" -ForegroundColor Red
        pause
        exit
    }
}

$mavenBin = Join-Path $mavenPath "bin"
$mvnCmd = Join-Path $mavenBin "mvn.cmd"

if (-not (Test-Path $mvnCmd)) {
    Write-Host "ERROR: mvn.cmd not found at $mvnCmd" -ForegroundColor Red
    pause
    exit
}

Write-Host ""
Write-Host "Setting up Environment Variables..." -ForegroundColor Cyan

# Set MAVEN_HOME
[System.Environment]::SetEnvironmentVariable("MAVEN_HOME", $mavenPath, [System.EnvironmentVariableTarget]::Machine)
Write-Host "MAVEN_HOME = $mavenPath" -ForegroundColor Green

# Add to PATH
$currentPath = [System.Environment]::GetEnvironmentVariable("Path", [System.EnvironmentVariableTarget]::Machine)

if ($currentPath -notlike "*$mavenBin*") {
    $newPath = "$currentPath;$mavenBin"
    [System.Environment]::SetEnvironmentVariable("Path", $newPath, [System.EnvironmentVariableTarget]::Machine)
    Write-Host "Added Maven to PATH: $mavenBin" -ForegroundColor Green
} else {
    Write-Host "Maven already in PATH" -ForegroundColor Yellow
}

Write-Host ""
Write-Host "=== Setup Complete! ===" -ForegroundColor Green
Write-Host ""
Write-Host "IMPORTANT: Close this terminal and open a NEW PowerShell window!" -ForegroundColor Yellow
Write-Host "Then run: mvn -version" -ForegroundColor Cyan
Write-Host ""
pause
