# Maven Install करने के Instructions (Windows)

## Method 1: Manual Installation (Recommended)

### Step 1: Maven Download करें
1. Browser में जाएं: https://maven.apache.org/download.cgi
2. **Binary zip archive** download करें (जैसे: `apache-maven-3.9.6-bin.zip`)
3. Download folder में save होगा

### Step 2: Extract करें
1. Downloaded zip file को extract करें
2. Extract करने के बाद folder path note करें, जैसे:
   ```
   C:\Program Files\Apache\maven
   ```
   या
   ```
   C:\apache-maven-3.9.6
   ```

### Step 3: Environment Variables Set करें

#### Option A: GUI से (Easy Method)
1. **Windows Key + R** press करें
2. Type करें: `sysdm.cpl` और Enter press करें
3. **Advanced** tab पर click करें
4. **Environment Variables** button click करें
5. **System variables** section में:
   - **New** button click करें
   - Variable name: `MAVEN_HOME`
   - Variable value: Maven folder का path (जैसे: `C:\apache-maven-3.9.6`)
   - **OK** click करें

6. **Path** variable select करें और **Edit** click करें
7. **New** click करें और add करें:
   ```
   %MAVEN_HOME%\bin
   ```
8. सभी windows में **OK** click करें

#### Option B: PowerShell से (Quick Method)
PowerShell को **Run as Administrator** में open करें और run करें:

```powershell
# Maven folder path (अपना path use करें)
$mavenPath = "C:\apache-maven-3.9.6"

# MAVEN_HOME set करें
[System.Environment]::SetEnvironmentVariable("MAVEN_HOME", $mavenPath, [System.EnvironmentVariableTarget]::Machine)

# Path में add करें
$currentPath = [System.Environment]::GetEnvironmentVariable("Path", [System.EnvironmentVariableTarget]::Machine)
$newPath = "$currentPath;$mavenPath\bin"
[System.Environment]::SetEnvironmentVariable("Path", $newPath, [System.EnvironmentVariableTarget]::Machine)
```

### Step 4: Verify करें
**New terminal/command prompt** open करें (पुराना close करके नया open करें) और run करें:
```bash
mvn -version
```

अगर Maven version दिखे तो installation successful है!

---

## Method 2: Chocolatey से (अगर Chocolatey installed है)

```bash
choco install maven
```

---

## Method 3: IDE में Built-in Maven Use करें

अगर आप IntelliJ IDEA या Eclipse use कर रहे हैं, तो IDE में built-in Maven available होता है:

### IntelliJ IDEA:
1. File → Settings → Build, Execution, Deployment → Build Tools → Maven
2. Maven home path check करें
3. IDE के अंदर से project run कर सकते हैं

### Eclipse:
1. Window → Preferences → Maven
2. Maven installation path check करें

---

## Troubleshooting

### Issue: `mvn` command not recognized
**Solutions:**
1. Terminal को close करके नया open करें
2. Environment variables सही set किए हैं या नहीं check करें
3. Path में `%MAVEN_HOME%\bin` correctly added है या नहीं verify करें
4. System restart करें (कभी-कभी जरूरी होता है)

### Issue: JAVA_HOME not set
Maven को Java की जरूरत होती है। अगर error आए:
1. **JAVA_HOME** environment variable set करें:
   - Variable name: `JAVA_HOME`
   - Variable value: Java installation path (जैसे: `C:\Program Files\Java\jdk-21`)

---

## Quick Check Commands

```bash
# Maven version check
mvn -version

# Java version check (Maven के लिए जरूरी)
java -version

# Java home check
echo %JAVA_HOME%
```

---

## Installation Complete होने के बाद

Project run करने के लिए:
```bash
cd D:\Projects\HomeXpert
mvn clean install
mvn spring-boot:run
```

---

**Note:** Environment variables set करने के बाद **नया terminal/command prompt** open करना जरूरी है, नहीं तो changes apply नहीं होंगे।
