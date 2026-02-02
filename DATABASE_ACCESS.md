# Database Access Guide

## PostgreSQL Database Information

### Connection Details
- **Host**: localhost
- **Port**: 5432
- **Database Name**: mydatabase
- **Username**: myuser
- **Password**: secret

## How to Access the Database

### Option 1: Using pgAdmin (Recommended for GUI)

1. **Download and Install pgAdmin**:
   - Visit: https://www.pgadmin.org/download/
   - Install for Windows

2. **Connect to Database**:
   - Open pgAdmin
   - Right-click "Servers" → Create → Server
   - **General Tab**:
     - Name: `Student Management System`
   - **Connection Tab**:
     - Host: `localhost`
     - Port: `5432`
     - Database: `mydatabase`
     - Username: `myuser`
     - Password: `secret`
   - Click "Save"

3. **Browse Tables**:
   - Expand: Servers → Student Management System → Databases → mydatabase → Schemas → public → Tables

### Option 2: Using DBeaver (Free Universal Database Tool)

1. **Download DBeaver**:
   - Visit: https://dbeaver.io/download/
   - Install Community Edition

2. **Create New Connection**:
   - Click "New Database Connection"
   - Select "PostgreSQL"
   - Enter connection details above
   - Test Connection → Finish

### Option 3: Using Command Line (psql)

```bash
# Connect to PostgreSQL
docker exec -it assignment-postgres-1 psql -U myuser -d mydatabase

# Common commands:
\dt              # List all tables
\d student       # Describe student table
SELECT * FROM student;
SELECT * FROM course;
SELECT * FROM student_course_enrollment;
\q               # Quit
```

### Option 4: Using IntelliJ IDEA Database Tool

1. **Open Database Tool Window**:
   - View → Tool Windows → Database (or press Alt+1)

2. **Add Data Source**:
   - Click "+" → Data Source → PostgreSQL
   - **Host**: localhost
   - **Port**: 5432
   - **Database**: mydatabase
   - **User**: myuser
   - **Password**: secret
   - Click "Test Connection" → "OK"

3. **Browse Tables**:
   - Expand: mydatabase → public → tables

## Database Tables

Your application creates the following tables:

1. **user** - Base user table
2. **student** - Student information (extends user)
3. **teacher** - Teacher information (extends user)
4. **department** - Department information
5. **course** - Course information
6. **student_course_enrollment** - Many-to-many relationship between students and courses

## Docker Commands

```bash
# Start PostgreSQL
docker compose up -d postgres

# Stop PostgreSQL
docker compose stop postgres

# View PostgreSQL logs
docker logs assignment-postgres-1

# Check PostgreSQL status
docker ps

# Remove PostgreSQL container (will delete data!)
docker compose down postgres

# Remove PostgreSQL container and volumes (complete cleanup)
docker compose down -v
```

## Viewing Data Without Tools

You can also use the Spring Boot application logs to see SQL queries being executed. Check `application.properties`:

```properties
spring.jpa.show-sql=true  # Shows SQL queries in console
```

## Troubleshooting

### Can't Connect to Database

1. **Check if PostgreSQL is running**:
   ```bash
   docker ps
   ```
   You should see `assignment-postgres-1` in the list.

2. **Restart PostgreSQL**:
   ```bash
   docker compose restart postgres
   ```

3. **Check PostgreSQL logs**:
   ```bash
   docker logs assignment-postgres-1
   ```

### Data Not Persisting

- The data is stored in a Docker volume named `postgres_data`
- To check volumes: `docker volume ls`
- To inspect volume: `docker volume inspect assignment_postgres_data`

## Default Login Credentials

### Teacher Account
- **Username**: teacher
- **Password**: password

### Student Account
- **Username**: student
- **Password**: test

Both passwords are encrypted using SHA-256 algorithm.
