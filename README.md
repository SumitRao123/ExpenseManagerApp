# Expense App 💰  

The **Expense App** is a full-stack application that simplifies personal finance management. It allows users to securely record, categorize, and track expenses while ensuring data integrity and privacy. Built with **Spring Boot** and **MySQL**, secured with **JWT Authentication**, tested using **Postman**, containerized with **Docker**, and deployed on **Heroku**.  

---

## 🚀 Features  
- 🔐 **JWT Authentication & Authorization** – Secure login and token-based access for APIs  
- 💵 **Expense Management** – Add, update, delete, and fetch expenses with details (name, description, amount, category, date)  
- 📂 **Category Support** – Organize expenses under categories like Food, Travel, and Utilities  
- 🔎 **Pagination & Search** – Retrieve expenses efficiently with filters  
- 🌐 **RESTful APIs** – Structured endpoints tested via Postman  
- 🐳 **Dockerized Deployment** – Runs inside lightweight containers  
- ☁️ **Heroku Hosting** – Cloud deployment for easy access  

---

## 🛠️ Tech Stack  
- **Backend**: Java, Spring Boot, Hibernate/JPA  
- **Database**: MySQL (H2 for testing)  
- **Security**: Spring Security with JWT  
- **API Testing**: Postman  
- **Containerization**: Docker  
- **Deployment**: Heroku  
- **Build Tool**: Maven  

---


## Future Enhancements
📊 Charts & analytics for insights  
📅 Monthly budgets & savings tracking  
📑 Export reports (CSV/PDF)  
👨‍👩‍👧 Shared/group expenses  


## 📂 Project Structure  
- `UserEntity` → Manages user details  
- `ExpenseEntity` → Tracks user expenses  
- `CategoryEntity` → Defines expense categories  
- `AuthController` → Handles login, signup, and token generation  
- `ExpenseController` → REST endpoints secured with JWT  
- `JwtFilter` & `JwtUtil` → Token validation and authentication  

---

## 📊 Example Workflow  
1. User **registers & logs in** → receives a JWT token  
2. Token must be included in headers:  
