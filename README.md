# Graphical Password Authentication System
## Secure Banking Web Application

---

## 📌 About the Project
A Spring Boot web application that replaces traditional text passwords with a
**Click-Based Graphical Password (CCP)** scheme for secure banking.

Users log in by:
1. Entering username + text password
2. Clicking correct images from a grid (graphical password)
3. OTP verification via mobile/email

After **3 failed graphical-password attempts**, the account is locked and a
reset link is sent to the registered email.

---

## 🗂️ Project Structure

```
graphical-password-project/
├── pom.xml                                         ← Maven build config
└── src/main/
    ├── java/com/srm/authapp/authentication/
    │   ├── AuthenticationApplication.java          ← Spring Boot entry point
    │   ├── controller/
    │   │   └── PageController.java                 ← URL routing
    │   └── dto/
    │       └── AuthenticationDto.java              ← Data transfer object
    └── resources/
        ├── application.properties                  ← Server & DB config
        └── templates/
            ├── signup.html                         ← Home / landing page
            ├── register.html                       ← New user registration
            ├── login.html                          ← Login + graphical password
            ├── otp.html                            ← OTP verification
            ├── dashboard.html                      ← Banking dashboard
            └── link.html                           ← Forgot password
```

---

## 🛠️ Tech Stack

| Layer    | Technology                        |
|----------|-----------------------------------|
| Frontend | HTML5, CSS3, JavaScript, Thymeleaf|
| Backend  | Java 11, Spring Boot 2.7          |
| Server   | Embedded Apache Tomcat            |
| Database | H2 (in-memory) — swap for MySQL   |
| Build    | Maven                             |

---

## 🚀 How to Run

### Prerequisites
- Java 11 or higher
- Maven 3.6+

### Steps
```bash
# 1. Navigate to project folder
cd graphical-password-project

# 2. Build the project
mvn clean install

# 3. Run the application
mvn spring-boot:run
```

### Access the app
Open your browser and go to: **http://localhost:8080**

---

## 📄 Pages & URLs

| URL         | Page                  |
|-------------|-----------------------|
| `/`         | Home / Landing        |
| `/signup`   | Home / Landing        |
| `/register` | New User Registration |
| `/login`    | Login (with images)   |
| `/otp`      | OTP Verification      |
| `/dashboard`| Banking Dashboard     |
| `/link`     | Forgot Password       |
| `/h2-console`| H2 DB Console (dev) |

---

## 🔐 How the Graphical Password Works

1. **Registration**: User selects images from a 3×2 grid — the click positions are stored as the graphical password.
2. **Login**: Images appear (can be randomised). User must click the same images/positions.
3. **Verification**: System compares stored signature with entered clicks.
4. **Lock**: 3 wrong attempts → account locked → email recovery link sent.

---

## 🔮 Future Enhancements
- Add image randomisation on every login
- Store click coordinates (x,y) for precise position matching
- Replace H2 with MySQL/PostgreSQL for production
- Add Spring Security for session management
- Add email service (JavaMailSender) for real OTP and recovery emails
