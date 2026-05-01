# IntelliJ IDEA में Project Run करने के Steps

## 📋 Step-by-Step Guide

### Step 1: IntelliJ IDEA में Project Open करें

1. **IntelliJ IDEA** open करें
2. **File** → **Open** (या `Ctrl + O`)
3. `D:\Projects\HomeXpert` folder select करें
4. **OK** click करें
5. IntelliJ automatically Maven project detect करेगा

### Step 2: Lombok Plugin Install करें (Important!)

1. **File** → **Settings** (या `Ctrl + Alt + S`)
2. Left side में **Plugins** click करें
3. Search box में **"Lombok"** type करें
4. **Lombok** plugin install करें (अगर नहीं है)
5. **Apply** और **OK** click करें
6. IntelliJ restart करने को कहेगा - **Restart** करें

### Step 3: Annotation Processing Enable करें

1. **File** → **Settings** → **Build, Execution, Deployment** → **Compiler** → **Annotation Processors**
2. ✅ **Enable annotation processing** checkbox check करें
3. **Apply** और **OK** click करें

### Step 4: Maven Dependencies Download करें

1. Right side में **Maven** tab open करें (या View → Tool Windows → Maven)
2. **Reload All Maven Projects** button click करें (🔄 icon)
3. Dependencies automatically download होंगी
4. Wait करें जब तक सभी dependencies download नहीं हो जाती

### Step 5: Database Setup

1. MySQL में database create करें:
   ```sql
   CREATE DATABASE homexpert_db;
   ```

2. `src/main/resources/application.properties` file check करें:
   - Database credentials सही हैं या नहीं
   - Password blank है (जैसा आपने set किया था)

### Step 6: Application Run करें

**Method 1: Main Class से Run**
1. `src/main/java/com/homexpert/HomeXpertApplication.java` file खोलें
2. File में right-click करें
3. **Run 'HomeXpertApplication'** select करें
   - या Green ▶️ button click करें
   - या `Shift + F10` press करें

**Method 2: Run Configuration से**
1. Top right corner में **Run** dropdown click करें
2. **Edit Configurations...** select करें
3. **+** button click करें → **Application** select करें
4. **Name**: `HomeXpert`
5. **Main class**: `com.homexpert.HomeXpertApplication`
6. **OK** click करें
7. **Run** button click करें

### Step 7: Application Start होने का Wait करें

Terminal में दिखेगा:
```
Started HomeXpertApplication in X.XXX seconds
```

### Step 8: Browser में खोलें

```
http://localhost:8080
```

### Step 9: Login करें

**Admin Credentials:**
- Username: `admin`
- Password: `admin123`

---

## ⚠️ Common Issues और Solutions

### Issue 1: Lombok Errors दिख रहे हैं
**Solution:**
1. Lombok plugin install किया है या नहीं check करें
2. Annotation processing enable है या नहीं verify करें
3. **File** → **Invalidate Caches / Restart** → **Invalidate and Restart**

### Issue 2: Maven Dependencies Download नहीं हो रही
**Solution:**
1. Maven tab में **Reload All Maven Projects** click करें
2. **File** → **Settings** → **Build, Execution, Deployment** → **Build Tools** → **Maven**
3. Maven home path सही है या नहीं check करें

### Issue 3: Database Connection Error
**Solution:**
1. MySQL service running है या नहीं check करें
2. Database `homexpert_db` create किया है या नहीं
3. `application.properties` में credentials सही हैं या नहीं

### Issue 4: Port 8080 Already in Use
**Solution:**
1. `application.properties` में port change करें:
   ```properties
   server.port=8081
   ```
2. या जो application port use कर रहा है उसे stop करें

### Issue 5: Compilation Errors
**Solution:**
1. **Build** → **Rebuild Project** click करें
2. **File** → **Invalidate Caches / Restart**
3. Maven → **Reload All Maven Projects**

---

## ✅ Success Indicators

Application successfully start होने पर:
- ✅ Terminal में "Started HomeXpertApplication" message दिखेगा
- ✅ Browser में `http://localhost:8080` open होगा
- ✅ Home page दिखेगा

---

## 🎯 Quick Checklist

- [ ] Project IntelliJ में open है
- [ ] Lombok plugin installed है
- [ ] Annotation processing enabled है
- [ ] Maven dependencies downloaded हैं
- [ ] Database `homexpert_db` created है
- [ ] MySQL service running है
- [ ] Application run हो रही है
- [ ] Browser में `http://localhost:8080` open हो रहा है

---

## 📝 Tips

1. **First Run**: पहली बार run करने पर database tables automatically create होंगी
2. **Hot Reload**: Code change करने पर application automatically restart होगी (DevTools के कारण)
3. **Logs**: Console में detailed logs दिखेंगे
4. **Debug Mode**: Breakpoints set करके debug कर सकते हैं

---

**Happy Coding! 🚀**
