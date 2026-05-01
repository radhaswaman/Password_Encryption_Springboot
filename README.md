# Password Encryption in Spring Boot (BCrypt)

This project shows how to build a Spring Boot application where user passwords are securely stored and validated using **BCrypt**.

It includes:
- BCrypt password encoder configuration
- Encrypted password storage in database (H2)
- User authentication using encrypted passwords
- Login validation checks (success/failure)
- Simple UI for Register, Login, and Authentication Result

---

## 1. Project Requirements

Install these on your laptop:
1. **Java 17 (JDK)**
2. **Maven 3.9+**
3. **VS Code**
4. VS Code extensions:
   - Extension Pack for Java
   - Spring Boot Extension Pack

Check installation in terminal:

```powershell
java -version
mvn -version
```

---

## 2. Open Project in VS Code

1. Open VS Code.
2. Click **File -> Open Folder**.
3. Select this folder:
   - `Password_Encryption_Springboot`
4. Wait until Java and Maven dependencies are indexed (first time may take a few minutes).

---

## 3. How This Project Works (Task Mapping)

### Task 1: Configure password encoder (BCrypt)
In `SecurityConfig`, a bean is created:
- `PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }`

### Task 2: Store encrypted passwords in database
In `AuthService`, while registering:
- `passwordEncoder.encode(rawPassword)` is used
- only the encrypted hash is saved in DB

### Task 3: Authenticate users with encrypted passwords
`DaoAuthenticationProvider` + `UserDetailsService` is configured.
During login, Spring Security compares raw password with stored BCrypt hash.

### Task 4: Verify password validation during login
If username/password is wrong, user is redirected to:
- `/login?error=true`

If valid, user is redirected to:
- `/dashboard?loginSuccess=true`

### Task 5: Display authentication results
`dashboard.html` displays:
- success message after login
- current authenticated username

---

## 4. Run the Application (In VS Code)

### Option A: Maven command
Open terminal in VS Code and run:

```powershell
mvn spring-boot:run
```

### Option B: Run from Java main class
1. Open `PasswordEncryptionApplication.java`
2. Click **Run** above `main` method.

App URL:
- `http://localhost:8080`

---

## 5. Test Flow (Important for Exam)

1. Open `http://localhost:8080/register`
2. Create a user:
   - username: `student1`
   - password: `mypassword123`
3. You will be redirected to login page.
4. Login with same credentials.
5. You should see authentication success on dashboard.
6. Logout.
7. Try wrong password and confirm error message appears.

---

## 6. Verify Password is Encrypted in DB

H2 console URL:
- `http://localhost:8080/h2-console`

Use these values:
- JDBC URL: `jdbc:h2:file:./data/userdb`
- User Name: `sa`
- Password: *(leave empty)*

Run query:

```sql
SELECT id, username, password, role FROM users;
```

You will see password like:
- `$2a$10$...`
- This confirms BCrypt hash (not plain text).

---

## 7. Project Structure

```text
src/main/java/com/example/passwordencryption
  config/SecurityConfig.java
  controller/AuthController.java
  controller/HomeController.java
  dto/RegisterRequest.java
  model/AppUser.java
  repository/AppUserRepository.java
  service/AppUserDetailsService.java
  service/AuthService.java
  PasswordEncryptionApplication.java

src/main/resources
  templates/login.html
  templates/register.html
  templates/dashboard.html
  static/css/styles.css
  application.properties
```

---

## 8. Setup on a Different Laptop (Step-by-Step)

### Method 1: Copy folder manually
1. Copy this full project folder to pen drive/cloud.
2. Paste in new laptop.
3. Install Java + Maven + VS Code + extensions.
4. Open folder in VS Code.
5. Run:

```powershell
mvn clean install
mvn spring-boot:run
```

### Method 2: Git (Recommended)
1. Create a new GitHub repository.
2. Push this project.
3. On new laptop, clone it:

```powershell
git clone <your-repo-url>
cd Password_Encryption_Springboot
mvn spring-boot:run
```

---

## 9. Common Issues and Fixes

1. `mvn` not recognized:
   - Maven not installed or PATH not set.
2. Java version error:
   - Ensure JDK 17 is installed.
3. Port 8080 busy:
   - Change in `application.properties`:
   - `server.port=8081`
4. H2 login error:
   - Use exact JDBC URL from `application.properties`.

---

## 10. Useful Commands

```powershell
mvn clean
mvn test
mvn spring-boot:run
```

---

## 11. What You Learned

- BCrypt hashing for password encryption
- Secure login with Spring Security
- Never storing plain text passwords
- Authentication success and failure handling in UI

## How to run now in VS Code:

- Open terminal in this folder.
- Run: mvn spring-boot:run
- Open browser: http://localhost:8080
- Register a new user.
- Login and check authentication success message.
- Logout and try wrong password to see failure message.
- Optional DB check at: http://localhost:8080/h2-console

