# 🚀 Dockerized Products Management System

> "Simplicity is the soul of efficiency." – Austin Freeman

[![License](https://img.shields.io/badge/License-Proprietary-red?style=flat-square)](#-license)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen?style=flat-square&logo=spring-boot)](https://spring.io/projects/spring-boot)
[![Docker](https://img.shields.io/badge/Docker-24.x-2496ED?style=flat-square&logo=docker&logoColor=white)](https://www.docker.com/)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15.x-316192?style=flat-square&logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![Docker Compose](https://img.shields.io/badge/Docker%20Compose-3.x-2496ED?style=flat-square&logo=docker&logoColor=white)](https://docs.docker.com/compose/)
![Visitors](https://visitor-badge.laobi.icu/badge?page_id=ARONAGENT.Dockerized_Spring_boot_App)
[![GitHub stars](https://img.shields.io/github/stars/ARONAGENT/Dockerized_Spring_boot_App?style=flat-square)](https://github.com/ARONAGENT/Dockerized_Spring_boot_App/stargazers)
[![Docker Pulls](https://img.shields.io/docker/pulls/rohan1010/product-service?style=flat-square&logo=docker)](https://hub.docker.com/r/rohan1010/product-service)

---

## 📖 Overview

**Dockerized Products Management System** is a production-ready Spring Boot application that demonstrates the power of containerization in modern application deployment. This project showcases a complete CRUD (Create, Read, Update, Delete) product management service that runs seamlessly anywhere Docker is available.

The journey begins with a simple Spring Boot application running locally and evolves into a fully containerized solution using Docker and Docker Compose. Once containerized, this application can be deployed on any environment with a simple pull and run command, eliminating the "it works on my machine" problem forever.

**🎯 The Power of Containerization:** Build once, run anywhere. This project demonstrates how Docker transforms application deployment from a complex, environment-dependent process into a simple, reproducible workflow.

---

## ✨ Features

- 🏗️ **Complete CRUD Operations** - Create, Read, Update, and Delete products with ease
- 🐳 **Fully Dockerized** - Application and database containerized for consistent deployment
- 📦 **Multi-Container Orchestration** - Docker Compose manages application and PostgreSQL database
- 🌍 **Platform Independent** - Run on Windows, macOS, or Linux without modifications
- 🚀 **One-Command Deployment** - Start the entire stack with `docker-compose up`
- 📤 **Docker Hub Integration** - Pre-built image available for instant deployment
- 🔄 **Environment Isolation** - Each deployment runs in its own isolated environment
- 💾 **Persistent Data Storage** - Database volumes ensure data persists across container restarts
- 🔧 **Easy Configuration** - Environment variables for flexible configuration
- 📊 **Production Ready** - Follows best practices for containerized applications
- 🎯 **RESTful API** - Clean and intuitive REST endpoints for product management
- 🔐 **Database Security** - Secure PostgreSQL configuration with custom credentials

---

## 🛠️ Technologies

| Technology | Version | Purpose |
|------------|---------|---------|
| **Spring Boot** | 3.x | Backend REST API framework |
| **Spring Data JPA** | 3.x | Database ORM and data access layer |
| **Java** | 17 | Programming language |
| **PostgreSQL** | 15.x | Relational database for product storage |
| **Docker** | 24.x | Container runtime platform |
| **Docker Compose** | 2.x | Multi-container orchestration tool |
| **Maven** | 3.x | Build automation and dependency management |
| **Hibernate** | 6.x | JPA implementation for database operations |
| **Docker Hub** | - | Container image registry and distribution |

---

## 🎯 Key Features Breakdown

### Product Management Capabilities
- ✅ Create new products with name, description, and price
- ✅ Retrieve all products or individual product by ID
- ✅ Update existing product information
- ✅ Delete products from the system
- ✅ RESTful API endpoints for all operations

### Containerization Benefits
- 📦 Single command deployment across all environments
- 🔄 Automatic database initialization and schema creation
- 🌐 Network isolation between application and database
- 💾 Volume persistence for database data
- 🔧 Environment-based configuration management
- 📤 Ready-to-use Docker image on Docker Hub

---

## 📸 Execution Screenshots

| # | Screenshot | Description |
|---|------------|-------------|
| 1 | <img width="541" height="540" alt="25  Docker File that have configs for no need to copy jar file again and again" src="https://github.com/user-attachments/assets/158fa910-96a1-4d53-8126-3c4ec69764f9" />| Docker File Structure |
| 2 | <img width="792" height="852" alt="24  Docker Compose yml file " src="https://github.com/user-attachments/assets/4ac84b8d-75f0-4ef6-963c-30e5de262bd6" />  | Docker Compose File Structure |
| 3 | <img width="1904" height="1047" alt="image" src="https://github.com/user-attachments/assets/337ce79f-cd84-4e2a-956e-999f0b5a075a" />| Docker Image Push Success |

## 📸 Demostration of Dockerized the Application


https://github.com/user-attachments/assets/d4fb5c72-2ba7-4412-96f6-4ae8e97d7fb1


---

## 🐳 Docker Hub

**Pull the pre-built image:**

```bash
docker pull rohan1010/product-service
```
<div align="center">
  
  [![Docker Hub](https://img.shields.io/badge/Docker%20Hub-rohan1010%2Fproduct--service-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://hub.docker.com/r/rohan1010/)
  
</div>

The image is production-ready and includes all necessary dependencies. Simply pull and run with Docker Compose!

---

## 🚀 Installation

### Prerequisites

Ensure you have the following installed on your system:

- ✅ Docker Desktop (Windows/Mac) or Docker Engine (Linux) - [Download Here](https://www.docker.com/)
- ✅ Docker Compose (usually included with Docker Desktop)
- ✅ Git (for cloning the repository)
- ✅ Internet connection (for pulling images)

### Quick Start - Using Docker Hub Image

**Option 1: Run with Docker Compose (Recommended)**

1. **Clone the repository**
   ```bash
   git clone https://github.com/ARONAGENT/Dockerized_Spring_boot_App.git
   cd Dockerized_Spring_boot_App
   ```

2. **Start the application**
   ```bash
   docker-compose up -d
   ```

3. **Access the application**
   - API Base URL: http://localhost:8080
   - Database: localhost:5432

**Option 2: Build from Source**

1. **Clone the repository**
   ```bash
   git clone https://github.com/ARONAGENT/Dockerized_Spring_boot_App.git
   cd Dockerized_Spring_boot_App
   ```

2. **Build the Docker image**
   ```bash
   docker build -t product-service:latest .
   ```

3. **Run with Docker Compose**
   ```bash
   docker-compose up -d
   ```

### Verification

Check if containers are running:
```bash
docker ps
```

You should see two containers: `product-service` and `postgres-db`

---

## 💻 Usage

### API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/products` | Retrieve all products |
| POST | `/api/products` | Create a new product |


### Docker Commands

**Start the application:**
```bash
docker-compose up -d
```

**Stop the application:**
```bash
docker-compose down
```

**View logs:**
```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f product-service
```

**Rebuild and restart:**
```bash
docker-compose up -d --build
```

**Remove all containers and volumes:**
```bash
docker-compose down -v
```

### Database Access

**Connection Details:**
- Host: localhost
- Port: 5432
- Database: productdb
- Username: admin
- Password: password

**Connect using psql:**
```bash
docker exec -it postgres-db psql -U admin -d productdb
```

---

## 🏗️ Project Structure

```
Dockerized_Spring_boot_App/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/productservice/
│   │   │       ├── controller/
│   │   │       │   └── ProductController.java
│   │   │       ├── model/
│   │   │       │   └── Product.java
│   │   │       ├── repository/
│   │   │       │   └── ProductRepository.java
│   │   │       ├── service/
│   │   │       │   └── ProductService.java
│   │   │       └── ProductServiceApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md
```

---

## 🔧 Configuration

### Dockerfile

The Dockerfile uses a multi-stage build approach for optimal image size:

```dockerfile
FROM maven:3.8.5-openjdk-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM openjdk:17-jdk-slim
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

### Docker Compose

The docker-compose.yml orchestrates both the application and database:

```yaml
version: '3.8'

services:
  postgres-db:
    image: postgres:15
    container_name: postgres-db
    environment:
      POSTGRES_DB: productdb
      POSTGRES_USER: admin
      POSTGRES_PASSWORD: password
    ports:
      - "5432:5432"
    volumes:
      - postgres-data:/var/lib/postgresql/data
    networks:
      - product-network

  product-service:
    image: rohan1010/product-service:latest
    container_name: product-service
    ports:
      - "8080:8080"
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres-db:5432/productdb
      SPRING_DATASOURCE_USERNAME: admin
      SPRING_DATASOURCE_PASSWORD: password
    depends_on:
      - postgres-db
    networks:
      - product-network

volumes:
  postgres-data:

networks:
  product-network:
    driver: bridge
```

---

## 🤝 Contributing

Contributions make the open-source community an amazing place to learn, inspire, and create. Any contributions you make are **greatly appreciated**!

### How to Contribute

1. **Fork the Project**
2. **Create your Feature Branch**
   ```bash
   git checkout -b feature/AmazingFeature
   ```
3. **Commit your Changes**
   ```bash
   git commit -m 'Add some AmazingFeature'
   ```
4. **Push to the Branch**
   ```bash
   git push origin feature/AmazingFeature
   ```
5. **Open a Pull Request**

### Contribution Guidelines

- Write clear, descriptive commit messages
- Follow existing code style and conventions
- Add tests for new features
- Update documentation as needed
- Ensure all tests pass before submitting PR

---

## 🐛 Troubleshooting

### Common Issues

**Port Already in Use:**
```bash
# Change ports in docker-compose.yml
ports:
  - "8081:8080"  # Changed from 8080:8080
```

**Database Connection Issues:**
- Ensure PostgreSQL container is running: `docker ps`
- Check database logs: `docker logs postgres-db`
- Verify connection settings in docker-compose.yml

**Image Pull Errors:**
```bash
# Login to Docker Hub if using private images
docker login

# Pull image manually
docker pull rohan1010/product-service:latest
```

**Container Won't Start:**
```bash
# Check logs
docker-compose logs product-service

# Rebuild without cache
docker-compose build --no-cache
```

---

## 📄 License

```
Copyright (c) 2024 ROHAN UKE

This project and its source code are the exclusive property of the author.
Unauthorized copying, modification, distribution, or commercial use is strictly prohibited.
Limited use is granted for learning, reviewing, and non-commercial demonstration purposes only.
No warranties are provided; use at your own risk.
For permissions beyond this notice, contact: rohanuke1@gmail.com
```

---

## 🙏 Acknowledgments

This project stands on the shoulders of giants. Special thanks to:

- **Spring Framework Team** - For creating an exceptional framework that makes Java development a joy
- **Docker Inc.** - For revolutionizing how we build, ship, and run applications
- **PostgreSQL Global Development Group** - For the world's most advanced open-source database
- **Maven Community** - For reliable build automation and dependency management
- **Docker Hub** - For providing free hosting and distribution of container images
- **Open Source Community** - For countless libraries, tools, and inspiration
- **Stack Overflow** - For being there when documentation falls short
- **GitHub** - For providing an excellent platform for collaboration and version control

### Inspiration

This project was inspired by the need to demonstrate how containerization simplifies deployment and makes applications truly portable. Special thanks to all the developers sharing their knowledge and contributing to the Docker and Spring Boot ecosystems.

---
## 📬 Contact & Support **ROHAN UKE** - 
- 📧 Email: rohanuke1@gmail.com
- 🐙 GitHub: [@ARONAGENT](https://github.com/ARONAGENT) 
- 🐳 Docker Hub: [rohan1010/product-service](https://hub.docker.com/r/rohan1010/product-service)  
- 💼 Project Link: [https://github.com/ARONAGENT/Dockerized_Spring_boot_App](https://github.com/ARONAGENT/Dockerized_Spring_boot_App) 

### Get Help - 

- 🐛 **Found a bug?** [Open an issue](https://github.com/ARONAGENT/Dockerized_Spring_boot_App/issues)  
- 💡 **Have a feature request?** [Start a discussion](https://github.com/ARONAGENT/Dockerized_Spring_boot_App/discussions) 
- ❓ **Need help?** Check the [troubleshooting section](#-troubleshooting) or open an issue

---

<div align="center">

### 🌟 Star this repo if you find it helpful! ⭐

 "The only way to do great work is to love what you do." – Steve Jobs
 
**Built with ❤️ by [ARONAGENT](https://github.com/ARONAGENT)**

**Thank you for visiting! Happy Coding! 🚀**

</div>
