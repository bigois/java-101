# JDBC Database Connection

Connects to MySQL with HikariCP, recreates the example tables at startup, and demonstrates JDBC queries and transactions with courses and lessons.

## Responsibilities

1. **Application (`DBConnectionApp`)** opens a connection, initializes the tables, saves and lists sample courses, and saves a course with its lessons in one transaction.
2. **Connection Factory (`DBConnectionFactory`)** obtains the JDBC connection from HikariCP.
3. **Database Initializer (`DatabaseInitializer`)** loads and executes the table scripts from `src/main/resources/sql/dbconnection`.
4. **Services (`CourseService`, `LessonService`)** look up existing records before saving and reuse their IDs when found.
5. **DAOs (`CourseDao`, `LessonDao`)** bind query parameters, map results, and retrieve generated IDs.

## Learning Notes

- `lessons.course_id` references `courses.id`. The initializer drops `lessons` first and creates `courses` first.
- Inserts retrieve MySQL's generated `AUTO_INCREMENT` IDs. The course ID is then used to link each lesson to its course.
- `CourseDao` reads the course list query from `src/main/resources/sql/get-all-courses.sql`.
- The course and its three lessons share one connection. With auto-commit disabled, `commit()` saves the group and `rollback()` undoes its writes if an SQL operation fails.

## Concept Flow

```mermaid
flowchart LR
    Connect["Open JDBC Connection"] --> Reset["Recreate Tables"]
    Reset --> Courses["Save, Update, and List Courses"]
    Courses --> Transaction["Save Course and Lessons in One Transaction"]
```

## Implementation Flow

```mermaid
flowchart LR
    DBConnectionApp --> DBConnectionFactory --> HikariCP --> MySQL
    DBConnectionApp --> DatabaseInitializer --> Scripts["SQL Scripts"]
    DatabaseInitializer --> MySQL
    DBConnectionApp --> CourseService --> CourseDao --> MySQL
    DBConnectionApp --> LessonService --> LessonDao --> MySQL
```

## Running the Example

The `main` expects a local MySQL database named `alura` at `127.0.0.1:3306`, the user `bigois`, and the password in `DB_PASSWORD`. Run `DBConnectionApp.main` from the IDE with a user that has permission to drop and create the tables and read and write their data.

**Each run drops and recreates `courses` and `lessons`, deleting their existing data.** Use a database dedicated to this example.

## Test

`DatabaseInitializerTest` runs the same SQL scripts on an in-memory H2 database in MySQL compatibility mode. It inserts a course and a lesson, initializes the tables again, and checks that both are empty.

```powershell
.\gradlew.bat :app:test --tests br.com.bigois.jpa.dbconnection.bootstrap.DatabaseInitializerTest
```
