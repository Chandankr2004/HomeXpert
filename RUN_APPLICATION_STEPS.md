# IntelliJ में Main Application Run करने के Steps

## ✅ Test Run हो गया है, अब Main Application Run करें

### Method 1: Main Class से Direct Run (Easiest)

1. **Project window में navigate करें:**
   ```
   src/main/java/com/homexpert/HomeXpertApplication.java
   ```

2. **File खोलें** (double-click)

3. **Run करें:**
   - File में **right-click** करें
   - **Run 'HomeXpertApplication'** select करें
   - या file के बगल में **green ▶️ button** click करें
   - या `Shift + F10` press करें

### Method 2: Run Configuration से

1. **Top right corner** में **Run** dropdown click करें
2. अगर **HomeXpertApplication** configuration नहीं दिख रही:
   - **Edit Configurations...** click करें
   - **+** button → **Application** select करें
   - Fill करें:
     ```
     Name: HomeXpertApplication
     Main class: com.homexpert.HomeXpertApplication
     Use classpath of module: homexpert
     ```
   - **OK** click करें
3. **Run** button (▶️) click करें

### Method 3: Maven से Run

1. **Right side में Maven tool window** open करें
2. **homexpert** → **Plugins** → **spring-boot** expand करें
3. **spring-boot:run** double-click करें

---

## 🎯 Expected Output

Application start होने पर **Run** tab में दिखेगा:

```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.2.0)

... (logs) ...

Started HomeXpertApplication in X.XXX seconds
```

---

## 🌐 Browser में खोलें

Application start होने के बाद:
```
http://localhost:8080
```

---

## 🔐 Login Credentials

**Admin:**
- Username: `admin`
- Password: `admin123`

---

## ⚠️ Important Notes

1. **Database**: पहले MySQL में database create करें:
   ```sql
   CREATE DATABASE homexpert_db;
   ```

2. **MySQL Service**: MySQL service running होना चाहिए

3. **Port**: अगर 8080 busy है, तो `application.properties` में change करें

---

## 🛑 Application Stop करने के लिए

- **Run** tab में **Stop** button (⏹️) click करें
- या `Ctrl + F2` press करें

---

**अब Main Application Run करें, Test नहीं!**
