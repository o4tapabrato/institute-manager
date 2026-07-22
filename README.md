# Institute Manager Backend

A backend application built with **Spring Boot** for managing academic institutes, conferences, workshops, and events. The system provides RESTful APIs for handling participants, certificate generation, abstract management, and other administrative operations.

## ✨ Features

- 📋 Participant and registration management
- 🏆 Certificate generation
- 📖 Abstract book compilation
- 📊 Event and conference management
- 🔐 Secure REST APIs
- 🗄️ MongoDB database integration

## 🛠️ Tech Stack

- Java
- Spring Boot
- Spring Web
- Spring Data MongoDB
- MongoDB
- Maven

## 📁 Project Structure

```
src/
 ├── controller/
 ├── service/
 ├── repository/
 ├── model/
 ├── dto/
 ├── config/
 └── resources/
```

## 🚀 Getting Started

### Prerequisites

- Java 17 or later
- Maven
- MongoDB

### Installation

1. Clone the repository

```bash
git clone https://github.com/your-username/institute-manager-backend.git
```

2. Navigate to the project

```bash
cd institute-manager-backend
```

3. Configure MongoDB in `application.properties`

```properties
spring.data.mongodb.uri=your_mongodb_connection_string
```

4. Run the application

```bash
mvn spring-boot:run
```

The server will start on:

```
http://localhost:8080
```

## 📡 API

The backend exposes REST APIs for:

- Participant management
- Certificate generation
- Abstract management
- Event management

These APIs can be consumed by any frontend application or external client.

## 📌 Future Improvements

- Authentication & Role-Based Access Control
- Email notifications
- Analytics dashboard
- File storage integration
- Docker support

## 🤝 Contributing

Contributions are welcome. Feel free to fork the repository and submit a pull request.

## 📄 License

This project is licensed under the MIT License.
