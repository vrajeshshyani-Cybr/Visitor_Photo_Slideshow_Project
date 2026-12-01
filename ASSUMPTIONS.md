# Assumptions

1. A mobile number is the returning-visitor identifier because names alone may not be unique.
2. Mobile numbers are validated as 10 digits for this India-focused assignment demo.
3. Each image is limited to 5 MB and only JPG, PNG and WEBP are accepted.
4. Visitors must explicitly consent before photos are included in a public display.
5. Each photo is displayed for 7 seconds; this is configurable in `frontend/js/slideshow.js`.
6. The slideshow loops through all consented photos in upload order.
7. The browser demo stores data in localStorage to make it easy to run without a database. It is not a multi-device storage solution.
8. The Java API starter writes image files to a local `uploads` folder and keeps metadata in memory. Production deployment must replace this with persistent storage and a database.
9. An administrator may remove a photo when asked or when it is unsuitable for display.
10. A production deployment must provide an accessible photo-removal request process and retention policy.
