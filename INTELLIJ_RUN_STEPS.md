# IntelliJ में Application Run करने के Steps

## ✅ Step-by-Step Guide

### Step 1: Main Class खोलें
1. IntelliJ में left sidebar में `src/main/java/com/homexpert/HomeXpertApplication.java` file खोलें
2. File में right-click करें

### Step 2: Run Option Select करें
**Method 1: Right-Click Menu से**
- Right-click करें → **Run 'HomeXpertApplication'** select करें

**Method 2: Green Button से**
- File के बगल में green ▶️ (Run) button click करें

**Method 3: Keyboard Shortcut**
- `Shift + F10` press करें

### Step 3: Application Start होने का Wait करें
Terminal/Bottom panel में दिखेगा:
```
Started HomeXpertApplication in X.XXX seconds
```

### Step 4: Browser में खोलें
1. Browser open करें (Chrome, Firefox, Edge)
2. Address bar में type करें: `http://localhost:8080/register`
3. Enter press करें

---

## ⚠️ अगर Application Run नहीं हो रही है:

### Issue 1: Run Option नहीं दिख रहा
**Solution:**
1. **File** → **Project Structure** (Ctrl + Alt + Shift + S)
2. **Modules** → **HomeXpert** select करें
3. **Sources** tab में check करें कि `src/main/java` marked है
4. **OK** click करें
5. **File** → **Invalidate Caches / Restart** → **Invalidate and Restart**

### Issue 2: Main Class नहीं मिल रही
**Solution:**
1. `HomeXpertApplication.java` file खोलें
2. `public static void main(String[] args)` method check करें
3. अगर नहीं है, तो file में ये code होना चाहिए:
```java
@SpringBootApplication
public class HomeXpertApplication {
    public static void main(String[] args) {
        SpringApplication.run(HomeXpertApplication.class, args);
    }
}
```

### Issue 3: Port 8080 Already in Use
**Solution:**
1. `src/main/resources/application.properties` file खोलें
2. Port change करें:
```properties
server.port=8081
```
3. फिर browser में `http://localhost:8081/register` खोलें

### Issue 4: Database Connection Error
**Solution:**
1. MySQL service running है या नहीं check करें
2. `application.properties` में database password check करें:
```properties
spring.datasource.password=Aryan@9832
```

### Issue 5: Compilation Errors
**Solution:**
1. **Build** → **Rebuild Project** click करें
2. Maven tab में **Reload All Maven Projects** click करें
3. **File** → **Invalidate Caches / Restart**

---

## 🎯 Quick Checklist

- [ ] `HomeXpertApplication.java` file open है
- [ ] Right-click menu में "Run" option दिख रहा है
- [ ] Application successfully start हो गई है
- [ ] Terminal में "Started HomeXpertApplication" message दिख रहा है
- [ ] Browser में `http://localhost:8080/register` open हो रहा है

---

## 📝 Alternative: Terminal से Run करें

अगर IntelliJ में run option नहीं दिख रहा, तो terminal से run करें:

```powershell
cd D:\Projects\HomeXpert
mvn spring-boot:run
```

या:

```powershell
mvn clean install
java -jar target\homexpert-1.0.0.jar
```

---

**Note:** Application start होने के बाद browser में manually `http://localhost:8080/register` type करना होगा। IntelliJ automatically browser नहीं खोलता।
