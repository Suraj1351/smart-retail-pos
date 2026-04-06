# 🛒 Smart Retail POS System (Ongoing)

## 📌 Project Overview

Smart Retail POS is a backend-driven Point of Sale (POS) system being developed as a scalable multi-tenant SaaS application. The system is designed to help retail businesses manage products, inventory, orders, and store operations efficiently.

This project is currently under active development 🚧.

---

## 🚀 Tech Stack

### 🔧 Backend

* Java
* Spring Boot
* Spring Security
* JWT Authentication
* JPA / Hibernate
* MySQL

### ⚛️ Frontend (Ongoing)

* React
* Redux Toolkit
* Axios

---

## 🧱 Architecture

The backend follows a layered architecture:

```text
Controller → Service → Repository → Database
```

* DTO & Mapper pattern for clean data transfer
* RESTful APIs
* Modular structure for scalability

---

## 🔐 Features Implemented (Completed ✅)

### Authentication & Security

* User Signup API
* User Login API
* JWT Token Generation
* Password Encryption (BCrypt)

### Backend Structure

* Layered architecture setup
* DTO & Mapper implementation
* Repository layer with JPA
* Basic error handling

---

## 🔄 Features In Progress

* JWT validation filter (API security)
* Role-based authorization (Admin, Manager, Cashier)
* Product management module
* Order & billing system
* Inventory management
* Frontend integration (React UI)

---

## 📦 Planned Features

* Multi-tenant architecture (tenant isolation)
* Store & branch management
* Refund system
* Shift reporting
* Analytics dashboard
* Payment gateway integration

---

## 🗄️ Database Entities

* User
* Store
* Branch
* Product
* Category
* Inventory
* Order & Order Items
* Refund
* Shift Report

---

## ⚠️ Current Status

```text
🟢 Authentication working
🟡 Core modules under development
🔴 Multi-tenancy not yet implemented
```

---

## ▶️ How to Run (Backend)

1. Clone the repository:

```bash
git clone https://github.com/Suraj1351/smart-retail-pos.git
```

2. Navigate to project:

```bash
cd smart-retail-pos
```

3. Configure database in `application.properties`

4. Run the application:

```bash
mvn spring-boot:run
```

5. Server runs on:

```text
http://localhost:5000
```

---

## 📡 API Endpoints

### Auth APIs

* `POST /auth/signup`
* `POST /auth/login`

---

## 🧠 Learning Highlights

This project helped in understanding:

* Spring Boot architecture
* JWT authentication
* DTO vs Entity separation
* Debugging real backend issues
* API design and testing

---

## ⚖️ License / Copyright

© 2026 Suraj Sambrekar

This project is developed for educational purposes.
Unauthorized commercial use is prohibited.

---

## 🚀 Future Vision

This project aims to evolve into a full-fledged:

```text
Enterprise Multi-Tenant SaaS POS System
```

---

## 🤝 Contributing

This is currently a personal learning project, but improvements and suggestions are welcome.

---

## 📬 Contact

* GitHub: https://github.com/Suraj1351
* Project Repo: https://github.com/Suraj1351/smart-retail-pos

---
