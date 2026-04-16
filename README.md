# Resort Management System

A comprehensive full-stack web application designed to streamline resort operations, from guest bookings to automated billing. This project provides an integrated platform for managing resort activities, guest services, and administrative tasks.


## 🚀 Features

* **Guest Dashboard:** A personalized interface for guests to view booking details, manage profiles, and browse available resort activities.
* **Activity Management:** Tools for administrators to schedule and manage resort activities, and for guests to sign up for them.
* **Automated Billing:** A robust billing controller that calculates costs based on stay duration, room type, and participated activities.
* **Role-Based Access Control:** Secure login and distinct interfaces for guests and resort staff.
* **Real-time Availability:** Dynamic tracking of room and activity availability to prevent overbooking.

## 🛠️ Tech Stack

* **Backend:** Java with Spring Boot
* **Frontend:** HTML5, CSS3, and Thymeleaf templates
* **Build Tool:** Gradle
* **Database:** SQL (Integrated via Spring Data JPA)

## 📋 Project Structure

```text
Resort_Management_System/
├── src/
│   ├── main/
│   │   ├── java/         # Spring Boot controllers, entities, and services
│   │   └── resources/    # HTML templates and application configuration
├── build.gradle          # Project dependencies and build scripts
└── gradlew               # Gradle wrapper for consistent builds
```

## ⚙️ Setup and Installation

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/AnkitaMuni/Resort_Management_System.git
    cd Resort_Management_System
    ```

2.  **Configure the Database:**
    Update `src/main/resources/application.properties` with your database credentials (URL, username, and password).

3.  **Build and Run:**
    Using the Gradle wrapper:
    ```bash
    ./gradlew bootRun
    ```

4.  **Access the Application:**
    Open your browser and navigate to `http://localhost:8080`.

