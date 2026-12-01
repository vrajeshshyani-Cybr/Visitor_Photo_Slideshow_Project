# Manual Test Plan

| Test | Steps | Expected result |
|---|---|---|
| Visitor registration | Enter name and 10-digit phone, select image, consent and submit | Success message and photo saved |
| Required fields | Submit without name or phone | Browser blocks submission |
| Consent | Leave consent unchecked | Submission blocked |
| Supported image | Upload JPG, PNG or WEBP under 5 MB | Preview and upload accepted |
| Unsupported image | Select a non-image file | Rejected |
| Oversized image | Select image above 5 MB | Rejected |
| Slideshow | Open slideshow after upload | Image appears and rotates every 7 seconds |
| Returning visitor | Submit again with same phone | Existing visitor record is reused |
| Admin stats | Open admin page | Visitor and photo counts are shown |
| Delete photo | Click Delete on a photo | Photo removed from gallery |
| Empty state | Remove all photos | Slideshow empty state appears |

Record actual pass/fail results and date after running each test.
