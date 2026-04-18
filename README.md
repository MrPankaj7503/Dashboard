# Dashboard
Full-stack data dashboard using Spring Boot and Chart.js to visualize CSV data with interactive charts.

# Full Stack Data Dashboard (Spring Boot + Chart.js)

A **full-stack data visualization dashboard** built using **Spring Boot (Java)** for backend and **HTML + Chart.js** for frontend.
It reads data from a CSV file, exposes it via REST API, and displays it in interactive charts.

---

## Features

* 📂 CSV Data Integration
* ⚙️ Spring Boot REST API
* 📊 Interactive Charts (Bar, Line, Pie)
* 🌙 Dark Mode UI
* 📁 File Upload + Drag & Drop
* 📈 KPI Metrics (Total, Average, Max)
* 🎯 Clean & Responsive Dashboard UI

---

## Tech Stack

### Backend

* Java 17+
* Spring Boot
* Maven

### Frontend

* HTML, CSS, JavaScript
* Chart.js

---

##  Project Structure

```
dashboard-project/
│
├── src/main/java/com/dashboard/
│   ├── controller/
│   │   └── DataController.java
│   ├── service/
│   │   └── DataService.java
│   ├── model/
│   │   └── DataPoint.java
│   └── DashboardApplication.java
│
├── src/main/resources/
│   ├── static/
│   │   ├── index.html
│   │   └── sample.csv
│   └── application.properties
│
├── pom.xml
```

---

## How to Run

### Clone the Repository

```
git clone https://github.com/your-username/dashboard-project.git
cd dashboard-project
```

---

### Run Backend

```
mvn spring-boot:run
```

---

### Open Dashboard

```
http://localhost:8080/index.html
```

---

## Sample CSV Format

```
Name,Marks
Alex,60
Bob,55
Charlie,63
Daisy,82
Steve,91
```

---

## API Endpoint

```
GET /api/data
```

### Response Example:

```json
[
  {"label":"Alex","value":60},
  {"label":"Bob","value":55}
]
```

---

## Dashboard Preview

* Bar Chart
* Line Chart
* Pie Chart
* KPI Cards

---

## Common Issues

* ❌ CSV file not found → Place in `resources/static/`
* ❌ API not working → Check if backend is running
* ❌ Charts not loading → Check browser console

---

## Future Enhancements

* 🗄 Database Integration (MySQL)
* 🔐 Authentication System
* 📊 Advanced Filters & Analytics
* ☁️ Cloud Deployment

---

## Author

Pankaj Kumar

---
