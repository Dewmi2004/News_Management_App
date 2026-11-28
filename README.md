# News Management App - Sentura Technologies Technical Test

Spring Boot REST API (backend) + React with Vite (frontend). Full CRUD for news posts.
Storage is an in-memory map (data resets when the backend restarts, as the task allows).

## Run

Backend (Java 17+, Maven):

    cd backend
    mvn spring-boot:run          # http://localhost:8080

Frontend (Node 18+):

    cd frontend
    npm install
    npm run dev                  # http://localhost:5173

To point the frontend at another API URL, create `frontend/.env` with
`VITE_API_URL=http://localhost:8080/api/news`.

## API

| Method | Endpoint        | Success | Errors                       |
|--------|-----------------|---------|------------------------------|
| POST   | /api/news       | 201     | 400 if title/content blank   |
| GET    | /api/news       | 200     |                              |
| GET    | /api/news/{id}  | 200     | 404 if id not found          |
| PUT    | /api/news/{id}  | 200     | 400 / 404                    |
| DELETE | /api/news/{id}  | 204     | 404 if id not found          |

Fields: `id` (generated), `title` (required), `content` (required), `author` (optional).

Quick test:

    curl -X POST localhost:8080/api/news -H "Content-Type: application/json" \
         -d '{"title":"Hello","content":"First post","author":"Imasha"}'
    curl localhost:8080/api/news

Run the backend test with `mvn test`.

## Structure

    backend/src/main/java/com/sentura/news/
      model/News.java                  fields + validation (@NotBlank)
      service/NewsService.java         in-memory CRUD
      controller/NewsController.java   REST endpoints and status codes
      config/CorsConfig.java           allows http://localhost:5173
      config/ApiExceptionHandler.java  400 JSON for validation errors
    frontend/src/
      api.js        fetch calls
      App.jsx       state, load/save/delete, list refresh
      NewsForm.jsx  create / edit form
      NewsList.jsx  table with title, content preview, author, edit/delete

## Design notes (for the interview)

- Controller -> Service -> in-memory store: the controller handles HTTP only, the service holds the logic.
- ConcurrentHashMap + AtomicLong: thread-safe store and ID generation.
- Bean Validation returns 400 with a message per invalid field; missing IDs return 404.
- CORS is limited to the dev server origin and /api/**.
- After create, update or delete, the React app reloads the list from the server.
- Not implemented on purpose (per the scope): auth, pagination, search, routing, persistence.
