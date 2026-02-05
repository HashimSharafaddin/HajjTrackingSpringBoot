# Hajj Tracking Backend API (Qareeboon)

This project is the backend API for the **Qareeboon** mobile application (Flutter), designed to help manage and track Hajj and Umrah groups. It provides functionalities for user authentication, group management, real-time tracking, ritual management, and messaging.

## 🚀 Technologies Used

- **Language:** Java 17
- **Framework:** Spring Boot 3.3.5
- **Build Tool:** Gradle
- **Database:** MySQL / MariaDB
- **Security:** Spring Security
- **Data Access:** Spring Data JPA
- **Utilities:** Lombok, ZXing (QR Code generation), Apache Commons Codec

## ✨ Key Functionalities

### 1. Authentication & User Accounts
- **Registration**: Allows users to sign up with valid credentials (`/auth/register`).
- **Login**: Authenticates users and retrieves their profile data (`/auth/checkLogin`).
- **Profile Management**: Profile picture upload (`/auth/uploadImage`) and retrieval.
- **Security**: Ensures secure access to backend resources.

### 2. Group Management & Joining via QR
- **Create Group**: Users can create Hajj/Umrah groups, defining attributes like radius (geofence area), name, and description.
- **Join by QR Code**: The backend generates a unique `gCode` for each group. Users join by scanning this code (handled by the mobile app) and sending the code to the `/group/joinGroup` endpoint.
- **Lifecycle Management**: Supports leaving groups, deleting groups (owner only), and updating group settings.

### 3. Real-time Tracking & Location Updates
- **Location Persistence**: The `/track/saveGpsPoint` endpoint receives and stores user latitude/longitude, battery level, and timestamps.
- **Group Monitoring**: Group leaders can view members' locations relative to the defined geofence `circleArea`.

### 4. gathering Points
- **Coordination**: Leaders can set specific "Gathering Points" with a name, description, and time.
- **Management**: Endpoints to add (`/group/addNewGatherPoint`) and update meeting locations to keep the group organized during rituals.

### 5. Communication
- **In-App Messaging**: Built-in messaging system allows communication within the group.
- **Message Status**: Tracks delivery and read statuses.

### 6. Validation & Security
- **Data Validation**: Uses **Jakarta Bean Validation** (e.g., `@NotBlank`, `@Valid`) to ensure data integrity for all incoming requests (registration, group creation, etc.).
- **Authentication**: Secure user registration and login flows.
- **Image Handling**: Secure upload and retrieval of user profile images.

## 📂 Project Structure

- **controller:** REST API endpoints.
- **model:** JPA Entities mapping to database tables.
- **repository:** Data access layer.
- **service:** Business logic.
- **request:** DTOs for incoming API requests.
- **response:** DTOs for API responses.
- **config:** Security and application configuration.
- **util:** Helper classes (ApiResponse, wrappers, etc.).

## ⚙️ Setup & Configuration

### Prerequisites
- JDK 17
- MySQL Database
- Gradle (wrapper included)

### Database Configuration
The application connects to a MySQL database. Default configuration is mapped in `src/main/resources/application.properties`.

**Key Properties:**
```properties
server.port=8080
spring.datasource.url=jdbc:mysql://<HOST>:<PORT>/<DB_NAME>?useSSL=false
spring.datasource.username=<USERNAME>
spring.datasource.password=<PASSWORD>
spring.jpa.hibernate.ddl-auto=update
upload.dir=src/main/resources/static/images
```

## 🛠️ Build and Deploy

### Option 1: Without Docker (Localhost)
This method runs the application directly on your local machine using the Gradle wrapper.

1.  **Clone the repository.**
2.  **Configure Database:** update database credentials (`spring.datasource.*`) in `src/main/resources/application.properties`.
3.  **Run the application:**
    Open a terminal in the project root and run:
    ```bash
    ./gradlew bootRun
    ```
    *On Windows CMD, use `gradlew bootRun`*

The application will start on `http://localhost:8080`.

### Option 2: Using Docker
This method containerizes the application, ensuring it runs in an isolated environment.

1.  **Build the JAR file:**
    ```bash
    ./gradlew clean build
    ```

2.  **Build the Docker Image:**
    ```bash
    docker build -t hajj-tracking-api .
    ```

3.  **Run the Container:**
    ```bash
    docker run -p 8080:8080 hajj-tracking-api
    ```

The application will be accessible at `http://localhost:8080`.

## 📦 API Overview

The API is organized into the following modules:
- **Auth (`/auth`)**: User registration, login, profile, and image upload.
- **Groups (`/group`)**: Create, join, leave, delete groups, and manage gathering points.
- **Messaging (`/messaging`)**: Send and retrieve messages within groups.
- **Tracking (`/track`)**: Update and save GPS locations.

For detailed API documentation, please refer to [API_DOCUMENTATION.md](API_DOCUMENTATION.md).

## 📄 License

## 📄 License

**© 2024 Hashim Sharafaddin. All Rights Reserved.**

This project is intended for **Personal Use Only**.

Unauthorized copying, modification, distribution, or commercial use of this software, via any medium, is strictly prohibited without the express written permission of the author.
