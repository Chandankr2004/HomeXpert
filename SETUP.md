# HomeXpert Setup Guide

## Quick Start Guide

### 1. Prerequisites Installation

#### Install Java 17+
```bash
# Check Java version
java -version

# If not installed, download from: https://adoptium.net/
```

#### Install Maven
```bash
# Check Maven version
mvn -version

# If not installed, download from: https://maven.apache.org/download.cgi
```

#### Install MySQL
```bash
# Download and install MySQL 8.0+ from: https://dev.mysql.com/downloads/
# Or use XAMPP/WAMP which includes MySQL
```

### 2. Database Setup

#### Create Database
```sql
-- Open MySQL command line or MySQL Workbench
CREATE DATABASE homexpert_db;
```

#### Update Database Credentials
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```

### 3. Razorpay Setup (For Payment Integration)

1. **Create Razorpay Account**
   - Go to https://razorpay.com/
   - Sign up for a free account
   - Complete KYC verification

2. **Get API Keys**
   - Go to Dashboard → Settings → API Keys
   - Copy Key ID and Key Secret

3. **Update Configuration**
   Edit `src/main/resources/application.properties`:
   ```properties
   razorpay.key.id=rzp_test_xxxxxxxxxxxxx
   razorpay.key.secret=your_secret_key_here
   ```

   **Note**: Use test keys for development. For production, use live keys.

### 4. Build and Run

#### Option 1: Using Maven
```bash
# Navigate to project directory
cd HomeXpert

# Clean and build
mvn clean install

# Run the application
mvn spring-boot:run
```

#### Option 2: Using IDE (IntelliJ IDEA / Eclipse)
1. Import project as Maven project
2. Wait for dependencies to download
3. Run `HomeXpertApplication.java`

#### Option 3: Using JAR
```bash
# Build JAR
mvn clean package

# Run JAR
java -jar target/homexpert-1.0.0.jar
```

### 5. Access the Application

- **Home Page**: http://localhost:8080
- **Admin Login**: 
  - Username: `admin`
  - Password: `admin123`

### 6. Create Test Users

#### Register as Regular User
1. Go to http://localhost:8080/register
2. Fill in the registration form
3. You'll be automatically logged in

#### Create Expert Account (via Admin)
1. Login as admin
2. Go to Admin Panel → Users
3. Create a new user with role EXPERT
4. Or register normally and change role in database

### 7. Test the Application Flow

1. **Register/Login** as a user
2. **Book a Service**:
   - Go to Home page
   - Click "Book Now" on any service
   - Fill booking form
   - Submit
3. **Expert Assignment**:
   - System automatically assigns expert (if available)
   - Expert can accept booking from their dashboard
4. **Payment**:
   - After expert accepts, make payment
   - Use Razorpay test card: 4111 1111 1111 1111
5. **Review**:
   - After service completion, add review

## Troubleshooting

### Port 8080 Already in Use
```properties
# Change port in application.properties
server.port=8081
```

### Database Connection Error
- Check MySQL is running
- Verify username/password
- Ensure database exists
- Check MySQL port (default: 3306)

### Razorpay Payment Not Working
- Verify API keys are correct
- Check if using test keys in test mode
- Ensure internet connection for API calls

### File Upload Not Working
- Create `uploads/` folder in project root
- Check file size limits in application.properties

## Development Tips

1. **Hot Reload**: Spring Boot DevTools enables auto-reload on code changes
2. **Database Changes**: Hibernate auto-updates schema (ddl-auto=update)
3. **Logs**: Check console for detailed logs
4. **Debug Mode**: Enable in IDE for breakpoints

## Production Deployment

1. Change `ddl-auto` to `validate` or `none`
2. Use production database credentials
3. Use Razorpay live keys
4. Enable CSRF protection
5. Configure proper security settings
6. Use HTTPS
7. Set up proper logging

## Support

For issues or questions, check:
- README.md for project overview
- Application logs for errors
- Spring Boot documentation: https://spring.io/projects/spring-boot
