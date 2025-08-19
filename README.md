# 🛒 ShopMate - E-commerce Web Application

[![CI](https://github.com/<owner>/<repo>/actions/workflows/ci-cd.yml/badge.svg)](https://github.com/<owner>/<repo>/actions/workflows/ci-cd.yml)
[![GHCR](https://img.shields.io/badge/ghcr-shopmate-blue?logo=github)](https://ghcr.io/<owner>/<repo>)

**ShopMate** is a full-featured, full-stack e-commerce web application developed using **Java**, **JSP**, **Servlets**, and **MySQL**. This platform allows users to register, log in, browse products by categories, manage a cart, and place orders through a seamless and responsive user interface. An admin dashboard is also provided for product and user management.

---

## 📌 Features

### 👥 User Features
- User Registration and Login
- Browse Products by Categories (Laptops, Mobiles, Accessories, Home Decor)
- Add/Remove Items from Cart
- Dynamic Cart Management (Update Quantity, Subtotal, Total)
- Checkout Page with Order Summary
- Session-based Cart Handling
- Logout functionality

### 👨‍💼 Admin Features
- Admin Login via specific email
- Admin-specific Dashboard (separated from user)
- View All Products and Users (future scope: CRUD operations on products/users)

---

## 🛠️ Technologies Used

| Layer              | Technologies                             |
|-------------------|-------------------------------------------|
| Frontend (UI)     | HTML, CSS                                 |
| Backend           | Java (JSP, Servlets), JDBC                |
| Database          | MySQL                                     |
| Build Tool        | Apache Maven                              |
| Deployment Tools  | Docker (for containerization), GitHub     |

---

## 🚀 Quickstart

### Local with Docker

```bash
cd Ecommerce-Java-Project
docker compose up --build
```

App: `http://localhost:8080`

### CI Integration Tests

The pipeline builds the image, spins up `mysql` + app with `docker-compose.test.yml`, waits for readiness, then runs smoke tests against `/`, `/health`, `login.jsp`, `dashboard.jsp`, and `checkout.jsp`.

---

## ⚙️ Environment Variables

App reads the following variables (with sensible defaults in local compose):

- `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD`

These feed into JDBC URL built in `DBConnection`/`DBUtil`.

---

## 🧩 Architecture

```mermaid
flowchart LR
  A[Browser] -->|HTTP 8080| B[Tomcat / ShopMate]
  B -->|JDBC| C[(MySQL)]
  subgraph Containerized
    B
    C
  end
```

---

## 🎬 Demo Script

1. Open `http://localhost:8080`
2. Navigate to `login.jsp`, log in/register
3. Browse categories, add to cart
4. View `dashboard.jsp`, adjust quantities
5. Proceed to `checkout.jsp` and place order

Recording tips:
- Use 1280x720 or 1920x1080, hide browser bookmarks, capture 45–60 seconds.
- Show the terminal `docker compose up` and a quick refresh hitting `/health`.

---

## 🔒 Security & Improvements

- Use HikariCP for JDBC connection pooling
- Hash passwords with BCrypt (e.g., Spring Security’s BCrypt or jBCrypt)
- Migrations with Flyway instead of ad-hoc SQL
- Structured logging to stdout with correlation IDs
- Add `/health` endpoint (done) and consider `/ready` with deeper checks
- Add Trivy image scan in CI

---

## ☁️ Kubernetes (optional demo)

Example manifests in `k8s/`: `ConfigMap`, `Secret`, `Deployment`, `Service`. Point the `Deployment` to your published GHCR image, and configure env from the ConfigMap/Secret. For demo, you can also deploy a MySQL `Deployment`+`Service` or use a managed DB.

---

## 📦 Packages

Published images: `ghcr.io/<owner>/<repo>:latest` and `:sha-<shortsha>`


## Screenshots
![WhatsApp Image 2025-04-22 at 09 16 09_62597da3](https://github.com/user-attachments/assets/c1ef184f-57bf-48be-8671-fbc3cd1e2457)
![WhatsApp Image 2025-04-22 at 09 18 35_94f631b0](https://github.com/user-attachments/assets/da028058-b3ea-43dd-870f-1c5d6981afe3)
![WhatsApp Image 2025-04-22 at 09 17 19_42420c6f](https://github.com/user-attachments/assets/97c08008-8227-4e90-a3a3-8bff05179250)



