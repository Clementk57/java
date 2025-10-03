# Spring TODO — Demo 🎮

Petite **todo‑list** en **Spring Boot + Thymeleaf + H2**.
Interface sombre, légère, *inspirée par quelques classiques PlayStation* (Sly Cooper, Ratchet & Clank, Jak & Daxter, God of War).

## Stack

- **Java 21**, **Spring Boot 3**
- **Thymeleaf** (UI) + **REST** (endpoints JSON)
- **H2** en mémoire (console embarquée)
- **Maven Wrapper** (`mvnw` / `mvnw.cmd`)

## Lancer le projet

```bash
# Mac / Linux
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

- Users : http://localhost:8080/users
- Tasks : http://localhost:8080/tasks
- H2 Console : http://localhost:8080/h2
  - JDBC URL: `jdbc:h2:mem:demo` — user: `sa` — password: *(vide)*

## API rapide

- `GET /api/users` • `GET /api/users/{id}` • `POST /api/users` • `DELETE /api/users/{id}`
- `GET /api/tasks` • `GET /api/tasks/{id}` • `POST /api/tasks` • `DELETE /api/tasks/{id}`

## Build du jar

```bash
./mvnw -q clean package -DskipTests
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

## Arbo courte

```
src/main/java/com/example/demo
  ├─ domain/  ├─ repo/  ├─ web/api/  ├─ web/view/  └─ DemoApplication.java
src/main/resources
  ├─ templates/ (users/, tasks/, fragments/_layout.html)
  ├─ static/css/styles.css
  └─ application.yml
```
