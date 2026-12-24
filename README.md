# ⏰ Smart Timetable Generator

A full-stack Java web application that automatically generates college timetables. Enter your college timings, sections, teachers and their preferences, and it builds a clash-free timetable with lab sessions included.

## ✨ Features

- 4-step wizard: College Config → Sections → Teachers → Generate
- Auto-generates period slots from college start/end time, period length, short breaks and lunch
- Supports multiple sections (A, B, C, ...)
- Teacher preferences: preferred days, unavailable days, morning/afternoon slot
- Lab scheduling in consecutive period blocks
- Teacher clash prevention (one teacher cannot be in two places at once)
- View timetable by **Section** or by **Teacher**
- Warnings when some periods cannot be scheduled
- Print-friendly output
- No database needed; everything runs in memory

## 🛠 Tech Stack

| Layer    | Technology                          |
|----------|-------------------------------------|
| Backend  | Java 17, Spring Boot 3.2, REST API  |
| Frontend | HTML, CSS, JavaScript (vanilla)     |
| Build    | Maven                               |
| Deploy   | Docker, Render                      |

## 📁 Project Structure

```
smart-timetable-generator/
├── pom.xml
├── Dockerfile
├── README.md
└── src/main/
    ├── java/com/timetable/
    │   ├── TimetableApplication.java
    │   ├── controller/TimetableController.java
    │   ├── dto/
    │   │   ├── TimetableRequest.java
    │   │   └── TimetableResponse.java
    │   ├── model/
    │   │   ├── CollegeConfig.java
    │   │   ├── Teacher.java
    │   │   ├── TimeSlot.java
    │   │   └── TimetableEntry.java
    │   └── service/
    │       ├── TimeSlotGeneratorService.java
    │       └── TimetableGeneratorService.java
    └── resources/
        ├── application.properties
        └── static/index.html
```

## 🚀 Run Locally

**Requirements:** Java 17+ and Maven

```bash
git clone https://github.com/gayatrinandini144/smart-timetable-generator.git
cd smart-timetable-generator
mvn spring-boot:run
```

Open **http://localhost:8080**

Or build a JAR:

```bash
mvn clean package -DskipTests
java -jar target/smart-timetable-generator-1.0.0.jar
```

## 🧭 How to Use

1. **College Configuration**: set start/end time, period duration, short break, lunch time and duration, lab duration and working days.
2. **Sections**: choose the number of sections and preview the generated period slots.
3. **Teachers**: add each teacher's name, subject, periods per week, preferred time, preferred and unavailable days, and lab sessions.
4. **Generate**: review the setup and click **Generate Timetable**. Switch between Section view and Teacher view, then print.

## 🔌 API Endpoints

| Method | Endpoint             | Description                          |
|--------|----------------------|--------------------------------------|
| POST   | `/api/generate`      | Generate the full timetable          |
| POST   | `/api/preview-slots` | Preview time slots for a college config |
| GET    | `/api/health`        | Health check                         |

### Sample request: `/api/generate`

```json
{
  "collegeConfig": {
    "collegeName": "My College",
    "startTime": "09:00",
    "endTime": "17:00",
    "periodDurationMins": 50,
    "breakDurationMins": 10,
    "lunchStartTime": "13:00",
    "lunchDurationMins": 60,
    "labDurationMins": 120,
    "workingDays": ["Monday","Tuesday","Wednesday","Thursday","Friday"],
    "numberOfSections": 2,
    "sectionNames": ["A","B"]
  },
  "teachers": [
    {
      "name": "Dr. Ravi Kumar",
      "subject": "Mathematics",
      "periodsPerWeekPerSection": 5,
      "preferredTimeSlot": "morning",
      "preferredDays": ["Monday","Wednesday"],
      "unavailableDays": [],
      "canHandleLab": false,
      "labSessionsPerWeek": 0,
      "labSubject": ""
    }
  ]
}
```

## 🧠 Scheduling Logic

1. Time slots are generated from the college timings, with lunch and short breaks placed automatically.
2. **Lab sessions are scheduled first**, since they need consecutive periods (afternoon preferred).
3. **Theory periods** are then distributed across days, honouring preferred days, unavailable days and morning/afternoon preference.
4. Teacher clashes are prevented using a busy-slot tracker.
5. Remaining slots become **Free Periods**.

## ☁️ Deploy on Render (Docker)

1. Push this repo to GitHub (make sure `Dockerfile` is in the root).
2. On [render.com](https://render.com): **New → Web Service** → connect the repo.
3. Set **Runtime = Docker**, instance type **Free**.
4. Click **Create Web Service**.

## 🔮 Future Improvements

- Save and load timetables with a database (MySQL/PostgreSQL)
- Export to PDF / Excel
- Multiple lab rooms and room allocation
- Login for admin users

## 👩‍💻 Author

**Gayatri**: B.Tech CSE, Andhra University
GitHub: [@gayatrinandini144](https://github.com/gayatrinandini144)