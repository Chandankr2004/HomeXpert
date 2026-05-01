# HomeXpert - Home Service & Expert Hiring Platform

A full-stack Java web application built with Spring Boot that enables users to book home services, automatically assigns experts, supports online payments, and provides ratings and reviews.

## 🚀 Features

- **User Management**: Registration, login, and role-based access (USER, EXPERT, ADMIN)
- **Service Booking**: Book various home services with problem description and location
- **Expert Assignment**: Automatic assignment of best-rated experts based on service type
- **Payment Integration**: Razorpay payment gateway integration
- **Rating & Reviews**: Users can rate and review experts after service completion
- **Admin Panel**: Manage users, experts, bookings, and services
- **Expert Dashboard**: Experts can accept, start, and complete bookings

## 🛠️ Technology Stack

### Backend
- Java 17+
- Spring Boot 3.2.0
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate ORM
- MySQL Database
- Razorpay Java SDK

### Frontend
- HTML5
- CSS3
- JavaScript
- Bootstrap 5.3
- Font Awesome 6.4
- Thymeleaf Template Engine

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

## 🔧 Setup Instructions

### 1. Database Setup

Create a MySQL database:
```sql
CREATE DATABASE homexpert_db;
```

Update database credentials in `src/main/resources/application.properties`:
```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 2. Razorpay Configuration

1. Sign up at [Razorpay](https://razorpay.com/)
2. Get your Key ID and Key Secret from the dashboard
3. Update in `src/main/resources/application.properties`:
```properties
razorpay.key.id=your_razorpay_key_id
razorpay.key.secret=your_razorpay_key_secret
```

### 3. Build and Run

```bash
# Navigate to project directory
cd HomeXpert

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will be available at: `http://localhost:8080`

### 4. Default Admin Credentials

- Username: `admin`
- Password: `admin123`

## 📁 Project Structure

```
HomeXpert/
├── src/
│   ├── main/
│   │   ├── java/com/homexpert/
│   │   │   ├── config/          # Configuration classes
│   │   │   ├── controller/      # MVC Controllers
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── entity/          # JPA Entities
│   │   │   ├── repository/      # JPA Repositories
│   │   │   ├── service/         # Business Logic
│   │   │   └── util/            # Utility classes
│   │   └── resources/
│   │       ├── static/          # CSS, JS, Images
│   │       ├── templates/       # Thymeleaf templates
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## 🎯 Key Features Implementation

### 1. Service Booking Flow
- User selects service type
- Fills problem description and location
- System automatically assigns best-rated expert
- Expert accepts and completes work
- User makes payment
- User provides rating and review

### 2. Expert Assignment Algorithm
- Finds experts available for the service type
- Filters by availability and verification status
- Sorts by average rating and total reviews
- Assigns the top expert automatically

### 3. Payment Flow
- Creates Razorpay order
- User completes payment
- Verifies payment signature
- Updates booking status

## 📝 Available Services

1. Plumber
2. Electrician
3. Painter
4. AC Repair & Installation
5. Home Cleaning
6. Carpenter
7. Glass & Window Repair
8. CCTV & Security Setup
9. WiFi / Router Setup
10. Interior Small Fixes

## 🔐 Security

- Spring Security for authentication and authorization
- BCrypt password encoding
- Role-based access control (USER, EXPERT, ADMIN)
- CSRF protection (can be enabled in production)

## 📱 API Endpoints

### Public Endpoints
- `GET /` - Home page
- `GET /register` - Registration page
- `POST /register` - Register new user
- `GET /login` - Login page
- `POST /login` - User login

### User Endpoints (Authenticated)
- `GET /dashboard` - User dashboard
- `GET /booking/create` - Create booking form
- `POST /booking/create` - Submit booking
- `GET /booking/my-bookings` - View user bookings
- `GET /payment/create/{bookingId}` - Payment page
- `POST /review/create` - Submit review

### Expert Endpoints
- `GET /expert/dashboard` - Expert dashboard
- `POST /expert/booking/{id}/accept` - Accept booking
- `POST /expert/booking/{id}/start` - Start work
- `POST /expert/booking/{id}/complete` - Complete work

### Admin Endpoints
- `GET /admin/dashboard` - Admin dashboard
- `GET /admin/users` - Manage users
- `GET /admin/experts` - Manage experts
- `GET /admin/bookings` - Manage bookings
- `GET /admin/services` - Manage services

## 🚧 Future Enhancements

- AI-based expert recommendation
- GPS live tracking
- Monthly maintenance plans
- Subscription-based services
- Voice-based issue booking
- Android & iOS mobile app
- Society & apartment service contracts
- Job portal for technicians

## 📄 License

This project is for educational purposes.

## 👨‍💻 Author

HomeXpert Development Team

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

---

**Note**: Remember to update Razorpay credentials and database configuration before running the application.
