# Project Run करने के Commands

## ✅ Maven Install हो गया है!

अब project run करने के लिए अपने terminal में ये commands run करें:

## Step 1: Dependencies Download करें और Build करें

```powershell
cd D:\Projects\HomeXpert
mvn clean install
```

यह command:
- सभी dependencies download करेगी
- Project compile करेगी
- Tests run करेगी (अगर हैं)
- JAR file create करेगी

**Note:** पहली बार run करने पर कुछ minutes लग सकते हैं (dependencies download होने में)

## Step 2: Application Run करें

```powershell
mvn spring-boot:run
```

या अगर JAR file बन गई है:

```powershell
java -jar target\homexpert-1.0.0.jar
```

## Step 3: Browser में खोलें

Application start होने के बाद:
```
http://localhost:8080
```

## Step 4: Login करें

**Admin Credentials:**
- Username: `admin`
- Password: `admin123`

---

## ⚠️ Important Notes

1. **Database**: पहले MySQL में database create करें:
   ```sql
   CREATE DATABASE homexpert_db;
   ```

2. **Database Connection**: `application.properties` में database password check करें (अभी blank है)

3. **First Run**: पहली बार run करने पर:
   - Database tables automatically create होंगी
   - Default admin user create होगा
   - 10 services automatically initialize होंगी

4. **Port**: अगर 8080 port busy है, तो `application.properties` में change करें:
   ```properties
   server.port=8081
   ```

---

## 🎯 Quick Commands Summary

```powershell
# Build project
mvn clean install

# Run application
mvn spring-boot:run

# Stop application
Ctrl + C
```

---

## ✅ Success Indicators

Application successfully start होने पर terminal में दिखेगा:
```
Started HomeXpertApplication in X.XXX seconds
```

फिर browser में `http://localhost:8080` open करें!

---

**Happy Coding! 🚀**
