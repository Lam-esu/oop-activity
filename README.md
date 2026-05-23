# Secure Records JavaFX Application

A complete JavaFX desktop application using Maven, MVC architecture, JDBC, MySQL, HikariCP connection pooling, environment-based configuration, and BCrypt password hashing.

## Features

- Login screen with BCrypt password verification
- Dashboard screen
- Records Management screen
- Settings/Profile screen
- MySQL database connection using JDBC
- HikariCP connection pooling
- Full CRUD operations for records
- Environment variables loaded from `.env`
- No hardcoded credentials
- Clean MVC folder structure
- Public Git repository ready

## Screenshots

Add your screenshots here after running the application:

- Login Screen
- Dashboard Screen
- Records Management Screen
- Settings/Profile Screen

## Requirements

- Java JDK 17 or newer
- Maven
- MySQL Server
- JavaFX dependencies are handled by Maven

## Project Structure

```text
secure-records-javafx/
├── pom.xml
├── .gitignore
├── .env.example
├── README.md
├── sql/
│   ├── schema.sql
│   └── sample_data.sql
└── src/
    └── main/
        ├── java/
        │   └── com/secureapp/
        │       ├── MainApp.java
        │       ├── config/
        │       ├── controller/
        │       ├── dao/
        │       ├── model/
        │       ├── service/
        │       └── util/
        └── resources/
            └── com/secureapp/view/
```

## Database Setup

1. Open MySQL.
2. Run:

```sql
SOURCE sql/schema.sql;
SOURCE sql/sample_data.sql;
```

Or copy and paste the contents of those files into MySQL Workbench.

## Environment Setup

1. Copy `.env.example` and rename it to `.env`.

```bash
cp .env.example .env
```

2. Edit `.env` with your local MySQL credentials:

```env
DB_HOST=localhost
DB_PORT=3306
DB_NAME=secure_records_db
DB_USER=root
DB_PASSWORD=your_password
```

3. Never commit `.env` to GitHub. This project already excludes it in `.gitignore`.

## Running the Application

From the project root:

```bash
mvn clean javafx:run
```

## Default Login

The sample data creates this user:

```text
Username: admin
Password: Admin123!
```

## Security Notes

- Database credentials are not hardcoded.
- Credentials are loaded from environment variables or `.env`.
- `.env` is ignored by Git.
- Passwords are stored using BCrypt hashes.
- SQL queries use prepared statements to reduce SQL injection risk.
- User input is validated before database operations.
- Database connections use HikariCP pooling.

## GitHub Upload Instructions

```bash
git init
git add .
git commit -m "Initial secure JavaFX records app"
git branch -M main
git remote add origin https://github.com/your-username/secure-records-javafx.git
git push -u origin main
```

Before pushing, make sure `.env` is not included:

```bash
git status
```
