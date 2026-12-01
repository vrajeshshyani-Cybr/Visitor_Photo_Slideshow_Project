# AI Log

Record the actual prompts and outcomes used while developing this project. The entries below are starter examples; replace or supplement them with your real AI interactions and observations.

## Prompt 1 — Project structure
**Prompt:** Create a visitor photo slideshow project with HTML, CSS, JavaScript and Java Spring Boot.
**Outcome:** Generated separate frontend pages and a backend starter.

## Prompt 2 — Visitor form
**Prompt:** Build a responsive visitor form with name, phone, multiple image upload and consent.
**Outcome:** Added client-side validation and previews.

## Prompt 3 — Slideshow
**Prompt:** Make a full-screen slideshow that rotates photos automatically.
**Outcome:** Added a 7-second rotation and empty state.

## Prompt 4 — Admin panel
**Prompt:** Create an admin dashboard with visitor and photo counts and delete controls.
**Outcome:** Added a simple gallery and stats.

## AI mistake case 1 — Cross-device expectations
**Initial issue:** Browser localStorage does not synchronize data to a separate TV or computer.
**How noticed:** A photo submitted in one browser profile was not visible in another.
**Correction:** Documented this limitation and identified a shared backend + WebSocket/SSE as the production requirement.

## AI mistake case 2 — Backend persistence
**Initial issue:** The starter API keeps metadata in memory, so metadata is lost after a server restart.
**How noticed:** Restarting the API clears its in-memory photo list.
**Correction:** Documented the need for JPA/MySQL persistence before production.

## Prompt 7 — Upload validation
**Prompt:** Validate image MIME types and enforce a 5 MB file limit.
**Outcome:** Added browser and API-side validation.

## Prompt 8 — Privacy
**Prompt:** Require visitor consent before public display.
**Outcome:** Added consent checkbox and consent requirement to API.

## Prompt 9 — Documentation
**Prompt:** Write assumptions and setup instructions.
**Outcome:** Added README and ASSUMPTIONS.

## Prompt 10 — Review
**Prompt:** Review the demo limitations and list production hardening tasks.
**Outcome:** Documented persistence, authentication, shared storage and HTTPS needs.
