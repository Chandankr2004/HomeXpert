# HomeXpert Project Run करने के Instructions (Hindi/English)

## 📋 Prerequisites (पहले Install करें)

### 1. Java 17+ Install करें
```bash
# Check करें Java installed है या नहीं
java -version

# अगर नहीं है, तो download करें:
# https://adoptium.net/ से Java 17 या उससे ऊपर download करें
```

### 2. Maven Install करें
```bash
# Check करें Maven installed है या नहीं
mvn -version

# अगर नहीं है, तो download करें:
# https://maven.apache.org/download.cgi से Maven download करें
```

### 3. MySQL Install करें
```bash
# MySQL 8.0+ install करें:
# Option 1: https://dev.mysql.com/downloads/ से direct download
# Option 2: XAMPP/WAMP install करें (जिसमें MySQL included है)
```

## 🗄️ Database Setup (Database तैयार करें)

### Step 1: MySQL Start करें
- XAMPP/WAMP use कर रहे हैं तो MySQL start करें
- या MySQL service start करें

### Step 2: Database Create करें
MySQL command line या MySQL Workbench में जाएं और run करें:
```sql
CREATE DATABASE homexpert_db;
```

### Step 3: Database Credentials Update करें
File खोलें: `src/main/resources/application.properties`

इन lines को अपने MySQL credentials से update करें:
```properties
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```

**Note:** अगर आपका MySQL password blank है, तो:
```properties
spring.datasource.password=
```

## 💳 Razorpay Setup (Payment के लिए - Optional)

अगर payment feature test करना है:

1. https://razorpay.com/ पर account बनाएं
2. Dashboard → Settings → API Keys से Key ID और Secret Key copy करें
3. `src/main/resources/application.properties` में update करें:
```properties
razorpay.key.id=rzp_test_xxxxxxxxxxxxx
razorpay.key.secret=your_secret_key_here
```

**Note:** Development के लिए test keys use करें। Payment test नहीं करना है तो skip कर सकते हैं।

## 🚀 Project Run करने के तरीके

### Method 1: Command Line से (Terminal/CMD)

```bash
# Step 1: Project folder में जाएं
cd D:\Projects\HomeXpert

# Step 2: Maven dependencies download करें (पहली बार)
mvn clean install

# Step 3: Application run करें
mvn spring-boot:run
```

### Method 2: IDE से (IntelliJ IDEA / Eclipse / VS Code)

#### IntelliJ IDEA:
1. File → Open → `HomeXpert` folder select करें
2. Maven project के रूप में import होगा
3. Dependencies automatically download होंगी
4. `src/main/java/com/homexpert/HomeXpertApplication.java` file खोलें
5. Right-click → Run 'HomeXpertApplication'

#### Eclipse:
1. File → Import → Existing Maven Projects
2. `HomeXpert` folder select करें
3. Finish click करें
4. `HomeXpertApplication.java` पर right-click → Run As → Java Application

#### VS Code:
1. VS Code में folder open करें
2. Java Extension Pack install करें (अगर नहीं है)
3. `HomeXpertApplication.java` file खोलें
4. Run button click करें

## ✅ Application Access करें

Application start होने के बाद:

- **Home Page**: http://localhost:8080
- **Admin Login**: 
  - Username: `admin`
  - Password: `admin123`

## 🧪 Test करने के लिए

### 1. User Registration
1. http://localhost:8080 पर जाएं
2. "Register" click करें
3. Form भरें और account बनाएं

### 2. Service Booking
1. Login करें
2. Home page पर किसी service पर "Book Now" click करें
3. Booking form भरें
4. Submit करें

### 3. Admin Panel
1. Admin credentials से login करें
2. Admin dashboard में users, experts, bookings manage करें

## ⚠️ Common Issues और Solutions

### Issue 1: Port 8080 Already in Use
**Solution:**
`application.properties` में port change करें:
```properties
server.port=8081
```

### Issue 2: Database Connection Error
**Solutions:**
- MySQL service running है या नहीं check करें
- Database name `homexpert_db` create किया है या नहीं
- Username/password सही है या नहीं
- MySQL port 3306 है या नहीं

### Issue 3: Maven Dependencies Download नहीं हो रही
**Solutions:**
- Internet connection check करें
- Maven settings में proxy configure करें (अगर proxy use कर रहे हैं)
- `mvn clean install -U` command try करें

### Issue 4: Application Start नहीं हो रही
**Solutions:**
- Console में error message check करें
- Java version 17+ है या नहीं verify करें
- `target` folder delete करके फिर से `mvn clean install` run करें

### Issue 5: File Upload Error
**Solution:**
Project root में `uploads` folder manually create करें:
```bash
mkdir uploads
```

## 📝 Important Notes

1. **First Time Run**: पहली बार run करने पर database tables automatically create होंगी
2. **Default Admin**: Application start होते ही default admin user create हो जाएगा
3. **Default Services**: 10 services automatically initialize होंगी
4. **Hot Reload**: Code change करने पर application automatically restart होगी (DevTools के कारण)

## 🎯 Quick Start (सबसे तेज़ तरीका)

```bash
# 1. MySQL start करें और database create करें
CREATE DATABASE homexpert_db;

# 2. application.properties में database password update करें

# 3. Terminal में project folder में जाएं
cd D:\Projects\HomeXpert

# 4. Run करें
mvn spring-boot:run

# 5. Browser में खोलें
http://localhost:8080
```

## 📞 Help

अगर कोई problem आए:
1. Console में error message check करें
2. `README.md` और `SETUP.md` files पढ़ें
3. Application logs check करें

---

**Happy Coding! 🚀**
