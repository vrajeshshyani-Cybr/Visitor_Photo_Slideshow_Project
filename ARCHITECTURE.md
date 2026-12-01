# Architecture

## Stack
- HTML/CSS/JavaScript: browser user interface and slideshow.
- Java 17 + Spring Boot: REST API and upload validation.
- MySQL + Spring Data JPA: intended persistent visitor/photo metadata store.
- Git/GitHub: version control and public submission.

## Logical flow
```text
Visitor browser
   | name + phone + consent + images
   v
Frontend validation
   | multipart HTTP request
   v
Java Spring Boot REST API
   | validate file type/size and consent
   +------> Image storage
   |
   +------> MySQL (production persistence)
                 |
                 v
         Slideshow / Admin clients
```

## Data model (recommended production schema)
- Visitor(id, full_name, mobile_number, created_at, last_visit_at)
- Photo(id, visitor_id, storage_key, original_filename, uploaded_at, consent_at, approved, deleted_at)
- Admin(id, username, password_hash, role)

A visitor has many photos. Store image bytes in file/object storage and store a storage key in the database rather than putting large image blobs in visitor rows.

## Real-time updates
The demo polls browser storage. For a real multi-device installation, use WebSocket or Server-Sent Events from the backend and have all displays fetch images from a shared storage service.

## Security
Validate content, size and consent on the server. Add admin authentication/authorization, HTTPS, rate limiting, safe image decoding, retention controls and audit logs before public deployment.
