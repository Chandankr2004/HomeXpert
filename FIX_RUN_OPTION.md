# IntelliJ IDEA में Run Option Enable करने के Steps

## 🔧 Problem: Run Option नहीं दिख रहा

### Solution 1: Project को Maven Project के रूप में Import करें

1. **File** → **Close Project** (अगर project open है)
2. **File** → **Open**
3. `D:\Projects\HomeXpert` folder select करें
4. **Open as Project** click करें
5. IntelliJ automatically detect करेगा कि यह Maven project है
6. Wait करें जब तक "Import Maven Project" dialog नहीं आता
7. **Import Maven Project automatically** checkbox check करें
8. **OK** click करें

### Solution 2: Maven Project के रूप में Mark करें

अगर project already open है:

1. Right-click on `pom.xml` file
2. **Add as Maven Project** select करें
3. या **Maven** → **Reload Project**

### Solution 3: Project Structure Check करें

1. **File** → **Project Structure** (या `Ctrl + Alt + Shift + S`)
2. **Project** tab में:
   - **Project SDK**: Java 17 या उससे ऊपर select करें
   - **Project language level**: 17 या उससे ऊपर
3. **Modules** tab में:
   - `homexpert` module दिखना चाहिए
   - **Sources** और **Resources** folders properly marked होने चाहिए
4. **OK** click करें

### Solution 4: Main Class Manually Set करें

1. `src/main/java/com/homexpert/HomeXpertApplication.java` file खोलें
2. File में right-click करें
3. अगर **Run 'HomeXpertApplication'** option नहीं दिख रहा:
   - **File** → **Settings** → **Build, Execution, Deployment** → **Application Servers**
   - या Top menu में **Run** → **Edit Configurations...**
   - **+** button click करें → **Application** select करें
   - **Name**: `HomeXpert`
   - **Main class**: `com.homexpert.HomeXpertApplication` (या browse button से select करें)
   - **Use classpath of module**: `homexpert` select करें
   - **OK** click करें

### Solution 5: Maven Reload करें

1. Right side में **Maven** tool window open करें
2. **Reload All Maven Projects** button click करें (🔄 icon)
3. Wait करें जब तक dependencies download नहीं हो जाती

### Solution 6: Invalidate Caches

1. **File** → **Invalidate Caches / Restart...**
2. **Invalidate and Restart** click करें
3. IntelliJ restart होगा
4. Project फिर से open करें

---

## ✅ Step-by-Step Complete Setup

### Step 1: Project Open करें
```
File → Open → D:\Projects\HomeXpert → OK
```

### Step 2: Maven Import Dialog
- "Import Maven Project" dialog आएगा
- ✅ **Import Maven Project automatically** check करें
- **OK** click करें

### Step 3: Wait for Indexing
- IntelliJ project को index करेगा
- Bottom right corner में progress bar दिखेगा
- Wait करें जब तक indexing complete नहीं हो जाती

### Step 4: Main Class खोलें
```
src/main/java/com/homexpert/HomeXpertApplication.java
```

### Step 5: Run Option Check करें
- File में right-click करें
- **Run 'HomeXpertApplication'** option दिखना चाहिए
- या file के बगल में green ▶️ button दिखना चाहिए

### Step 6: Run Configuration Create करें (अगर फिर भी नहीं दिख रहा)

1. Top menu में **Run** → **Edit Configurations...**
2. **+** button → **Application**
3. Fill करें:
   ```
   Name: HomeXpert
   Main class: com.homexpert.HomeXpertApplication
   Use classpath of module: homexpert
   ```
4. **OK** click करें
5. Top right corner में **HomeXpert** configuration select करें
6. **Run** button (▶️) click करें

---

## 🎯 Alternative: Terminal से Run करें

अगर IntelliJ में run option नहीं मिल रहा, तो IntelliJ के built-in terminal use करें:

1. Bottom में **Terminal** tab click करें
2. ये command run करें:
   ```bash
   mvn spring-boot:run
   ```

---

## ⚠️ Troubleshooting

### Problem: "Cannot resolve symbol" errors
**Solution:**
- Maven → Reload All Maven Projects
- File → Invalidate Caches / Restart

### Problem: Main class not found
**Solution:**
- Project Structure में SDK properly set है या नहीं check करें
- Main class path सही है या नहीं verify करें

### Problem: Maven tool window नहीं दिख रहा
**Solution:**
- View → Tool Windows → Maven
- या Right side में Maven tab click करें

---

## 📝 Quick Checklist

- [ ] Project Maven project के रूप में import हुआ है
- [ ] Maven dependencies download हो गई हैं
- [ ] Project SDK Java 17+ set है
- [ ] Main class file properly open है
- [ ] Run configuration create हो गई है

---

**अगर अभी भी problem है, तो screenshot share करें या exact error message बताएं!**
