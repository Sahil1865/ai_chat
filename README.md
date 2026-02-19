# AI Chatbot – Spring Boot + React

A full-stack AI-powered real-time chat application built with **Java Spring Boot** (backend) and **React** (frontend).

This project demonstrates authentication, real-time messaging with WebSockets, database persistence, and AI integration.

---

## 🚀 Tech Stack

**Backend**

* Java 17
* Spring Boot 3
* Spring Security + JWT
* Spring WebSocket (STOMP)
* Spring Data JPA (Hibernate)
* MySQL / PostgreSQL

**Frontend**

* React (Vite)
* Axios
* @stomp/stompjs
* sockjs-client

**AI Integration**

* Gemini / OpenAI API

---

## ✨ Features

* 🔐 JWT Authentication (Register / Login)
* 💬 Real-time messaging with WebSockets
* 🤖 AI-generated responses
* 🗂 Persistent chat history
* ⚡ Asynchronous AI processing
* 🌐 Separate frontend & backend architecture

---

## 📂 Project Structure

```
ai-chatbot/
├── backend/   → Spring Boot API
└── frontend/  → React client
```

---

## 🛠 Run Locally

### Backend

```bash
cd backend
mvn spring-boot:run
```

Runs on: `http://localhost:8080`

### Frontend

```bash
cd frontend
npm install
npm run dev
```

Runs on: `http://localhost:5173`

---

## 🔐 Environment Variables

Configure in backend:

```
spring.datasource.url=
spring.datasource.username=
spring.datasource.password=
jwt.secret=
ai.api.key=
```

---

## 📌 What This Project Shows

* Secure REST API development
* Real-time communication with WebSockets
* AI API integration
* Full-stack architecture design

---

## 👨‍💻 Author

**Sahil**
Full-stack AI portfolio project

---
