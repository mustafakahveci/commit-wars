# Commit Wars

Commit Wars is a full-stack GitHub activity leaderboard application where developers compete based on their public GitHub push activity.

The project was inspired by my previous **GitHub User Activity CLI** (https://github.com/mustafakahveci/github-user-activity) 
project and extends the same idea into a web-based leaderboard system with scheduled synchronization and persistent storage.

---

# Features

- Add developers by GitHub username
- Fetch public GitHub activity using the GitHub REST API
- Store GitHub activities in MySQL
- Prevent duplicate activity records using GitHub event IDs
- Automatically sync activities with a scheduled job
- Weekly push leaderboard
- Monthly push leaderboard
- React frontend for displaying rankings
- Spring Boot backend with layered architecture

---

# Tech Stack

## Backend

- Java
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Hibernate
- MySQL
- Lombok
- GitHub REST API
- Scheduler

## Frontend

- React
- Vite
- JavaScript
- CSS
- Fetch API

---

# How It Works

1. A user adds a developer with a GitHub username.
2. The backend periodically fetches public GitHub activity data.
3. New activities are stored in the database.
4. Duplicate activities are ignored using the GitHub event ID.
5. Leaderboards are calculated from stored activity records.
6. The frontend displays weekly and monthly rankings.

---

# Leaderboard Logic

The current version focuses on `PushEvent` activity.

```text
1 PushEvent = 1 leaderboard point
```

Leaderboards are available for:

- Weekly ranking
- Monthly ranking

Activities are synced every 6 hours.

---

# Status

Version 1 is completed as a working MVP.
