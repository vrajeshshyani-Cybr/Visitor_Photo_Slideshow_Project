# Visitor Photo Slideshow

A responsive visitor photo submission experience with a live slideshow and a lightweight admin gallery.

## Included
- Visitor form with name, mobile number, multiple image upload and public-display consent.
- Image previews and browser-side validation (JPG/PNG/WEBP, 5 MB per image).
- Full-screen slideshow with a 7-second interval.
- Admin gallery, visitor/photo counts and photo deletion.
- Java 17 + Spring Boot REST API starter in `backend/`.

## Run the frontend demo
The quickest demo uses browser local storage:
1. Open the project folder in VS Code.
2. Install the **Live Server** extension, or run `python -m http.server 5500` from the project root.
3. Open `http://localhost:5500`.
4. Submit photos, then open `/slideshow.html` in another tab and `/admin.html` for the admin gallery.

**Demo limitation:** browser local storage is local to one browser profile and is not shared between devices or TV browsers. The included frontend demo is for evaluation and UI testing, not multi-device production.

## Run the Java API
Requirements: Java 17+ and Maven.
1. `cd backend`
2. `mvn spring-boot:run`
3. API starts at `http://localhost:8080`.
4. Upload endpoint: `POST /api/photos` as multipart form fields `name`, `phone`, `consent=true`, and one or more `files`.
5. List endpoint: `GET /api/photos`; delete endpoint: `DELETE /api/photos/{id}`.

The API starter currently stores photo metadata in memory and image files in `backend/uploads`. Add a persistent database and authentication before production use.

## Suggested next production steps
- Persist visitors/photos with Spring Data JPA and MySQL.
- Serve images through a protected/static media endpoint.
- Connect frontend uploads to the API and use WebSocket/SSE for cross-device updates.
- Add admin authentication, moderation and photo deletion from disk.
- Configure HTTPS, backups, retention and consent withdrawal.

## Repository
Push with meaningful commits. Never commit real credentials or private visitor photos.
