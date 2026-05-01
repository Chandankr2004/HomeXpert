# IntelliJ में Main Application File Find और Run करने के Steps

## 🎯 Problem: Run Option नहीं दिख रहा

### Solution: सही File पर Right-Click करें

## Step-by-Step Guide:

### Step 1: Project Window में Navigate करें

1. **Left side में Project window** open करें (अगर नहीं दिख रहा तो `Alt + 1` press करें)
2. **src** folder expand करें (click करें)
3. **main** folder expand करें
4. **java** folder expand करें
5. **com** folder expand करें
6. **homexpert** folder expand करें
7. **HomeXpertApplication.java** file दिखेगी

### Step 2: Main Class File खोलें

1. **HomeXpertApplication.java** file पर **double-click** करें
2. File editor में open होगी

### Step 3: Run करें

**Method 1: Right-Click से**
1. **HomeXpertApplication.java** file में **right-click** करें
2. **Run 'HomeXpertApplication'** option select करें

**Method 2: Green Button से**
1. File के बगल में **green ▶️ button** click करें
2. या `Shift + F10` press करें

**Method 3: Top Menu से**
1. Top menu में **Run** → **Run 'HomeXpertApplication'**
2. या `Shift + F10`

---

## 📁 Correct File Path:

```
HomeXpert (Project Root)
└── src
    └── main
        └── java
            └── com
                └── homexpert
                    └── HomeXpertApplication.java  ← इस file पर right-click करें
```

---

## ⚠️ Common Mistakes:

❌ **Wrong:** `target` folder पर right-click करना
❌ **Wrong:** `pom.xml` पर right-click करना  
❌ **Wrong:** Test files पर right-click करना
✅ **Correct:** `HomeXpertApplication.java` file पर right-click करना

---

## 🔍 अगर File नहीं दिख रही:

1. **Project Structure Check करें:**
   - File → Project Structure
   - Modules tab में `homexpert` module check करें
   - Sources में `src/main/java` marked है या नहीं

2. **Maven Reload करें:**
   - Right side में Maven tool window
   - Reload All Maven Projects button click करें

3. **Invalidate Caches:**
   - File → Invalidate Caches / Restart
   - Invalidate and Restart

---

## 🎯 Quick Visual Guide:

1. Left sidebar में **src** folder expand करें
2. **main → java → com → homexpert** तक navigate करें
3. **HomeXpertApplication.java** file find करें
4. File पर **right-click** करें
5. **Run 'HomeXpertApplication'** select करें

---

## ✅ Success Indicator:

Application start होने पर:
- Run tab में Spring Boot logo दिखेगा
- "Started HomeXpertApplication" message दिखेगा
- Browser में `http://localhost:8080` open कर सकेंगे

---

**अब `HomeXpertApplication.java` file find करें और उस पर right-click करें!**
