# Library Management — Spring Cloud Microservices

Monorepo containing 4 Spring Boot microservices + Eureka Service Discovery, demonstrating a complete cloud-native architecture.

## Architecture Overview
```
┌─────────────┐
│   Client    │
└──────┬──────┘
       │
       ▼
┌─────────────┐     ┌─────────────┐
│  API GW     │────▶│  Eureka     │ (Port 8761)
│  (Optional) │     │  Registry   │
└─────────────┘     └──────┬──────┘
                           │
        ┌──────────────────┼──────────────────┐
        ▼                  ▼                  ▼
┌───────────────┐  ┌───────────────┐  ┌───────────────┐
│  book         │  │  Borrowing    │  │  user         │
│  (8081)       │  │  (8082)       │  │  (8083)       │
│  Book CRUD    │  │  Borrow/Return│  │  Auth + User  │
│  Search       │  │  History      │  │  JWT          │
└───────┬───────┘  └───────┬───────┘  └───────┬───────┘
        │                  │                  │
        ▼                  ▼                  ▼
   ┌─────────┐        ┌─────────┐        ┌─────────┐
   │ MySQL   │        │ MySQL   │        │ MySQL   │
   │ book_db │        │ borrow_ │        │ user_db │
   └─────────┘        └─────────┘        └─────────┘
```

## Services

| Service | Port | Description | Database |
|---------|------|-------------|----------|
| **Eureka** | 8761 | Service Registry & Discovery | — |
| **book** | 8081 | Book catalog: CRUD, search, availability | `book_db` |
| **Borrowing** | 8082 | Borrowing lifecycle: issue, return, history, fines | `borrow_db` |
| **user** | 8083 | User management, registration, JWT auth, roles | `user_db` |

## Tech Stack
| Layer | Technology |
|-------|------------|
| Language | Java 17 |
| Framework | Spring Boot 3.4, Spring Cloud 2023 |
| Discovery | Netflix Eureka |
| Client | OpenFeign (service-to-service) |
| Security | Spring Security 6, JWT |
| Data | Spring Data JPA, Hibernate |
| Database | MySQL 8 (per service) |
| Build | Maven (multi-module) |
| Container | Docker, Docker Compose |

## Project Structure
```
Book-for-the-3-microservice-application/
├── Eureka/                 # Discovery Server
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
├── book/                   # Book Service
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
├── Borrowing/              # Borrowing Service
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
├── user/                   # User/Auth Service
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
├── docker-compose.yml      # Full stack orchestration
└── README.md
```

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.9+
- Docker & Docker Compose
- MySQL 8 (or use Docker Compose)

### Option 1: Docker Compose (Recommended)
```bash
# Clone
git clone https://github.com/nitishshukla121/Book-for-the-3-microservice-application.git
cd Book-for-the-3-microservice-application

# Start all services + MySQL + Eureka
docker compose up --build -d

# Check logs
docker compose logs -f eureka
docker compose logs -f book
docker compose logs -f borrowing
docker compose logs -f user

# Eureka Dashboard: http://localhost:8761
# Book API: http://localhost:8081
# Borrowing API: http://localhost:8082
# User API: http://localhost:8083
```

### Option 2: Local Development (Per Service)
```bash
# Terminal 1: Eureka
cd Eureka && ./mvnw spring-boot:run

# Terminal 2: User Service (start first - others depend on it for auth)
cd user && ./mvnw spring-boot:run

# Terminal 3: Book Service
cd book && ./mvnw spring-boot:run

# Terminal 4: Borrowing Service
cd Borrowing && ./mvnw spring-boot:run
```

## API Endpoints

### User Service (Port 8083)
| Method | Path | Auth | Description |
|--------|------|------|-------------|
| POST | `/api/auth/register` | Public | Register new user |
| POST | `/api/auth/login` | Public | Login → JWT |
| GET | `/api/users/me` | JWT | Current user profile |
| GET | `/api/users/{id}` | JWT | Get user by ID |
| PUT | `/api/users/me` | JWT | Update profile |

### Book Service (Port 8081)
| Method | Path | Auth | Description |
|--------|------|------|-------------|
| POST | `/api/books` | JWT (ADMIN) | Create book |
| GET | `/api/books` | JWT | List books (paginated, searchable) |
| GET | `/api/books/{id}` | JWT | Get book details |
| PUT | `/api/books/{id}` | JWT (ADMIN) | Update book |
| DELETE | `/api/books/{id}` | JWT (ADMIN) | Delete book |
| GET | `/api/books/available` | JWT | List available books |

### Borrowing Service (Port 8082)
| Method | Path | Auth | Description |
|--------|------|------|-------------|
| POST | `/api/borrowings` | JWT | Borrow a book |
| PATCH | `/api/borrowings/{id}/return` | JWT | Return a book |
| GET | `/api/borrowings/me` | JWT | My borrowing history |
| GET | `/api/borrowings/overdue` | JWT (ADMIN) | Overdue list |
| GET | `/api/borrowings/{id}` | JWT | Borrowing details |

## Inter-Service Communication
- **Feign Clients** in each service call other services via Eureka
- Example: `BorrowingService` → `BookService` (check availability) + `UserService` (validate user)
- Load balancing via Spring Cloud LoadBalancer (round-robin)

## Database Schema (Per Service)

### user_db
```sql
CREATE TABLE users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  email VARCHAR(100) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  full_name VARCHAR(100),
  role ENUM('USER','ADMIN') DEFAULT 'USER',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### book_db
```sql
CREATE TABLE books (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(200) NOT NULL,
  author VARCHAR(150),
  isbn VARCHAR(20) UNIQUE,
  category VARCHAR(50),
  total_copies INT DEFAULT 1,
  available_copies INT DEFAULT 1,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### borrow_db
```sql
CREATE TABLE borrowings (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  book_id BIGINT NOT NULL,
  borrowed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  due_date TIMESTAMP NOT NULL,
  returned_at TIMESTAMP NULL,
  fine_amount DECIMAL(10,2) DEFAULT 0,
  status ENUM('BORROWED','RETURNED','OVERDUE') DEFAULT 'BORROWED'
);
```

## Configuration

### Environment Variables (docker-compose.yml)
```yaml
# Shared
EUREKA_CLIENT_SERVICEURL_DEFAULTZONE: http://eureka:8761/eureka/
SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/{db_name}?createDatabaseIfNotExist=true
SPRING_DATASOURCE_USERNAME: root
SPRING_DATASOURCE_PASSWORD: root
JWT_SECRET: your-shared-256-bit-secret
JWT_EXPIRATION: 86400000
```

### Application.yml (per service)
```yaml
server:
  port: 8081  # 8081 book, 8082 borrowing, 8083 user, 8761 eureka

spring:
  application:
    name: book-service  # book-service, borrowing-service, user-service
  datasource:
    hikari:
      maximum-pool-size: 10
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: false

eureka:
  client:
    register-with-eureka: true
    fetch-registry: true
```

## Testing
```bash
# Run all tests
./mvnw test -pl Eureka,book,Borrowing,user

# Integration tests (requires running services)
./mvnw verify -pl book -Dspring-boot.run.profiles=test
```

## CI/CD (GitHub Actions)
See `.github/workflows/ci.yml` — builds each service independently on push/PR.

## Future Enhancements
- [ ] API Gateway (Spring Cloud Gateway)
- [ ] Distributed tracing (Micrometer + Zipkin)
- [ ] Centralized config (Spring Cloud Config)
- [ ] Circuit breaker (Resilience4j)
- [ ] Event-driven (Kafka/RabbitMQ) for borrowing events
- [ ] Kubernetes manifests (Helm charts)

## License
MIT — free for learning and portfolio use.