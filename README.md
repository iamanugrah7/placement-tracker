# Placement Tracker REST API

A REST API to track job applications during placements: which companies I applied to, for which role, and what stage each one is at.

**Tech:** Java 17, Spring Boot, Spring Data JPA, MySQL, Maven

## Features

- Add, view, update and delete applications
- Filter by status
- Count applications by status
- Input validation, with 400 and 404 error responses

## Endpoints

| Method | URL | What it does |
|---|---|---|
| GET | /applications | View all |
| GET | /applications?status=INTERVIEW | Filter by status |
| GET | /applications/summary | Count by status |
| POST | /applications | Add |
| PUT | /applications/{id} | Update |
| DELETE | /applications/{id} | Delete |

## Example request

```json
{
  "company": "Infosys",
  "role": "Java Developer",
  "status": "APPLIED"
}
```

Status can be APPLIED, TEST, INTERVIEW, SELECTED or REJECTED.

## How to run

1. Install Java 17 or higher and start MySQL.
2. In PowerShell, set your MySQL password: `$env:DB_PASSWORD = 'your_password'`
3. Run `.\mvnw spring-boot:run`
4. Open http://localhost:8080/applications
