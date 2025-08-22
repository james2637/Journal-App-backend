# 📓 Journal Entry Backend (Spring Boot)

This is a **Spring Boot backend application** for managing journal entries.  
It provides APIs for user authentication, authorization, and journal entry management.  
You can interact with it using tools like **Postman** or integrate it with a frontend of your choice.

---

## 🚀 Features
- 🔑 **Authentication & Authorization**
  - User registration & login
  - Role-based user access (e.g., USER, ADMIN)
- 🛡 **Spring Security**
  - Protects endpoints with Spring Security
  - CSRF protection enabled
- 📂 **Journal Entries**
  - Create, read, update, and delete journal entries
- 🗄 **MongoDB Data Store**
  - Stores users and journal entries in MongoDB
- 👥 **Role-based User Authentication**
  - Different access levels for users and admins

---

## ⚙️ Tech Stack
- **Java 17+**
- **Spring Boot**
- **Spring Security**
- **MongoDB**
- **Maven**

---

## 🛠 How to Run Locally

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/journal-app.git
   cd journal-app
2. **Configure MongoDB**
Make sure MongoDB is running on your system.

Default connection: mongodb://localhost:27017/journaldb

You can update connection details in application.properties.

3. **Build and Run the Application**
   ```bash
   ./mvnw spring-boot:run

4. **Test with Postman**
