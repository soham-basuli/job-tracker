# Job Application Tracker

A full stack web app to keep track of job applications and their status.

![Job Tracker screenshot](screenshots/app.png)

## Features
- Add and delete job applications
- Update status: Applied, Interview, Offer, Rejected
- Data saved in MySQL

## Tech stack
Java, Spring Boot, Spring Data JPA, MySQL, HTML, CSS, JavaScript

## Run locally
You need Java 17 or newer and a running MySQL server. The app connects as `root`.

```powershell
$env:DB_PASSWORD="your_mysql_password"
.\mvnw.cmd spring-boot:run
```

Then open http://localhost:8080

## API
| Method | URL | Action |
|---|---|---|
| GET | /api/applications | List all |
| POST | /api/applications | Add |
| PUT | /api/applications/{id} | Update |
| DELETE | /api/applications/{id} | Delete |