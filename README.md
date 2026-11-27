# Dockerized Blog Backend
Java 11, Spring Boot, Maven and Docker. A standalone sample blog CRUD API with in-memory storage (resets on restart).

## Run
Install JDK 11 or compatible JDK, Maven and Docker Desktop. Open a terminal in this folder and start Docker Desktop.

```bash
mvn clean package
docker build -t blog-backend .
docker run --rm --name blog-backend -p 8080:8080 blog-backend
```
The Dockerfile uses Eclipse Temurin 11 JRE (OpenJDK distribution) instead of the legacy openjdk:11-jre tag.

## Test
Open http://localhost:8080/api/posts in a browser or import the included Postman collection. Run requests in order on a fresh container.

| Method | URL | Expected status |
|---|---|---|
| GET | /api/posts | 200 |
| GET | /api/posts/1 | 200 |
| POST | /api/posts | 201 |
| PUT | /api/posts/2 | 200 |
| DELETE | /api/posts/2 | 204 |

POST/PUT JSON: `{"title":"My blog","content":"Hello Docker"}`

## Stop
Press Ctrl+C or run `docker stop blog-backend` in another terminal.

## Submission evidence
Capture your own screenshots of Maven BUILD SUCCESS, Docker image build, running container (`docker ps`) and successful API response in Postman. No fabricated execution screenshots are included.
