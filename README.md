# Activities Finder
This project is a Spring Boot application that provides a RESTful API and frontend layer for managing and retrieving various activities.

## Features

*   **CRUD Operations:** Basic management of activity data (creation, retrieval, updating, deletion).
*   **Activity Filtering:** Filter activities based on various attributes like "one person," "outdoor," "educational," etc.
*   **Random Activity Selection:** Retrieve a random activity.
*   **Newest Activities:** Fetch the most recently added activities.
*   **Data Initialization:** Automatically populates the database with initial activity data from a CSV file upon first startup.

## Technologies Used

*   **Java 17**
*   **Spring Boot:** Framework for building robust, stand-alone, production-grade Spring applications (version 3.3.4).
*   **Spring Data JPA:** For database interaction and object-relational mapping.
*   **MySQL:** Relational database management system.
*   **Lombok:** To reduce boilerplate code (getters, setters, constructors).
*   **Docker & Docker Compose:** For containerization and orchestration of the database and application.
*   **Gradle 9.2.0:** Build tool for dependency management and task automation.

## How to Run Locally

To get the Activities Finder up and running on your local machine, follow these steps using Docker Compose. This method sets up both the MySQL database and the Spring Boot application in isolated Docker containers.

### Prerequisites

*   Java Development Kit (JDK) 17.
*   Gradle 9.2.0.
*   Docker and Docker Compose installed and running on your system.

### Running from IDE (e.g., IntelliJ IDEA)

If you wish to run the Spring Boot application directly from your IDE without Docker Compose, you need to provide the necessary database connection details as environment variables in your run configuration.

In IntelliJ IDEA, go to `Run -> Edit Configurations...`, select your Spring Boot application configuration, and add the following environment variables:

*   `SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/activities_db?serverTimezone=Europe/Warsaw&useSSL=False&allowPublicKeyRetrieval=true`
*   `SPRING_DATASOURCE_USERNAME=activities_user`
*   `SPRING_DATASOURCE_PASSWORD=1_act_Pass`

Ensure your MySQL database is running and accessible on `localhost:3306` with these credentials.

### Running with Docker Compose

1.  **Build the Spring Boot application JAR:**
    Navigate to the root of your project in your terminal and run the Gradle build command:
    ```bash
    ./gradlew clean build
    ```
    This will create the executable JAR file in the `build/libs/` directory, which `Dockerfile.backend` will then use.

2.  **Create a `.env` file for credentials:**
    In the root directory of your project, create a file named `.env`. This file will store sensitive environment variables for your Docker Compose services. Add the following content, replacing placeholder values as needed (e.g., for `MYSQL_ROOT_PASSWORD`):
    ```ini
    # Database credentials for MySQL service
    MYSQL_ROOT_PASSWORD=activities_root_pass
    MYSQL_DATABASE=activities_db
    MYSQL_USER=activities_user
    MYSQL_PASSWORD=1_act_Pass

    # Spring Boot datasource configuration for backend-app service
    SPRING_DATASOURCE_URL=jdbc:mysql://mysql-db:3306/activities_db?serverTimezone=Europe/Warsaw&useSSL=False&allowPublicKeyRetrieval=true
    SPRING_DATASOURCE_USERNAME=activities_user
    SPRING_DATASOURCE_PASSWORD=1_act_Pass
    ```
    **Remember to add `.env` to your `.gitignore` to prevent committing sensitive information.**

3.  **Start all services with Docker Compose:**
    From the root of your project (where `docker-compose.yml` and `.env` are located), execute:
    ```bash
    docker compose up --build
    ```
    This command will:
    *   Load environment variables from your `.env` file.
    *   Build the `mysql-db` service image using your `Dockerfile`.
    *   Build the `backend-app` service image using `Dockerfile.backend`.
    *   Start both the MySQL database and your Spring Boot application.
    *   The database will be initialized with the provided SQL schema (`init.sql`).
    *   The application will automatically import `activities_db_activity.csv` data upon its first successful connection if the database is empty.

    You should see logs for both services in your terminal. Once the `backend-app` starts successfully, you will see output similar to:
    ```
    ... Started ActivitiesFinderApplication in X.XXX seconds (JVM running for Y.YYY)
    ```

4.  **Access the application:**
    The backend application will be accessible on `http://localhost:8081`.

## API Endpoints

Once the application is running, you can access the API endpoints (e.g., using Postman or a web browser):

*   **GET /v1/activities**: Retrieve all activities.
*   **GET /v1/random**: Get a single random activity.
*   **GET /v1/newest**: Get the latest activities.
*   **GET /v1/activities/filtered?filters=onePerson,outdoor**: Filter activities by specified criteria.
*   (Other endpoints are available for specific filters like `/v1/name`, `/v1/min`, `/v1/max`)

## Running Frontend

The frontend application is now bundled with this backend project and located in the `resources/static/` directory. After running the application, you can access the working frontend by navigating to `http://localhost:8081` in your web browser.