# Quick Start - Maven के बिना Project Run करें

## 🚀 सबसे तेज़ तरीका: IDE Use करें

### Option 1: IntelliJ IDEA (Recommended)
1. IntelliJ IDEA download करें: https://www.jetbrains.com/idea/download/
2. Project folder open करें: `D:\Projects\HomeXpert`
3. IntelliJ automatically Maven project detect करेगा
4. `HomeXpertApplication.java` file पर right-click → Run
5. **Done!** IDE में built-in Maven होता है

### Option 2: VS Code
1. VS Code install करें: https://code.visualstudio.com/
2. Extensions install करें:
   - Extension Pack for Java
   - Spring Boot Extension Pack
3. Project folder open करें
4. `HomeXpertApplication.java` file खोलें
5. Run button click करें

### Option 3: Eclipse
1. Eclipse IDE for Enterprise Java download करें
2. File → Import → Existing Maven Projects
3. Project folder select करें
4. `HomeXpertApplication.java` → Run As → Java Application

---

## 🔧 Maven Install करने के लिए

### Method 1: Auto-Install Script (Easiest)
1. PowerShell को **Run as Administrator** में open करें
2. Project folder में जाएं:
   ```powershell
   cd D:\Projects\HomeXpert
   ```
3. Script run करें:
   ```powershell
   .\install-maven.ps1
   ```
4. Script automatically Maven download और install करेगी
5. Terminal close करके नया open करें
6. `mvn -version` check करें

### Method 2: Manual Installation
1. https://maven.apache.org/download.cgi से download करें
2. Extract करें (जैसे: `C:\apache-maven-3.9.6`)
3. Environment Variables set करें:
   - `MAVEN_HOME` = `C:\apache-maven-3.9.6`
   - `Path` में add करें: `%MAVEN_HOME%\bin`
4. नया terminal open करें

---

## ✅ Project Run करने के Steps

### IDE से (सबसे आसान):
1. IDE में project open करें
2. `HomeXpertApplication.java` run करें
3. Browser में: http://localhost:8080

### Command Line से (Maven install के बाद):
```powershell
cd D:\Projects\HomeXpert
mvn clean install
mvn spring-boot:run
```

---

## 🎯 Recommendation

**IDE use करें** - यह सबसे आसान और तेज़ तरीका है। IntelliJ IDEA community edition free है और best Java IDE है।

---

## ⚡ Quick Commands

```powershell
# Java check
java -version

# Maven check (install के बाद)
mvn -version

# Project run (Maven install के बाद)
mvn spring-boot:run
```
