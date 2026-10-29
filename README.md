# Vistula Book 📚 (Project-77363-77277)

Vistula Book is a modern web application built with **Java Spring Boot**. The system integrates with a **PostgreSQL** database and is fully containerized using **Docker**. It is designed for algorithmic performance and cloud scalability.

**Team: Hot Fisher**
* Bohdan Kravchuk (Student ID: 77363)
* Oleksandr Paduh (Student ID: 77277)

---

## 🛠️ Tech Stack

* **Framework:** Java Spring Boot (Corretto 17 / Java 17)
* **Database:** PostgreSQL
* **Build Tool:** Maven (Generates a `.jar` artifact of approx. 50 MB)
* **Containerization:** Docker & Docker Compose

---

## 🌍 Deployment & Live URLs

The application has been successfully deployed and tested across multiple cloud platforms. 
**Health Check Endpoints:** `/api/health` or `/home`

* **AWS Elastic Beanstalk (Main Platform):** [Link to AWS](https://libraryvistula-hjfja6hbeth5amg0.polandcentral-01.azurewebsites.net/)
  * *Used as the primary pre-production environment for the backend logic.*
* **Render (Full Stack: App + DB):** [https://project-77363-77277.onrender.com/](https://project-77363-77277.onrender.com/)
  * *Hosts both the Java Spring application and a dedicated PostgreSQL instance.*
* **Railway:** [https://project-77363-77277-production.up.railway.app/](https://project-77363-77277-production.up.railway.app/)
  * *Used for rapid container deployment with full CI/CD integration.*
* **Fly.io:** [https://project-77363-77277.fly.dev/](https://project-77363-77277.fly.dev/)
  * *Utilized for global Docker container hosting.*
* **Microsoft Azure:** [Link to Azure](https://libraryvistula-hjfja6hbeth5amg0.polandcentral-01.azurewebsites.net/)
  * *Used during the initial testing phases.*

---

## 🚀 Getting Started (Local Setup)

To run the project from scratch on a new machine, follow these steps:

### 1. Clone the repository
```bash
git clone [https://github.com/Bohdan-Savchuk-77363/Project-77363-77277.git](https://github.com/Bohdan-Savchuk-77363/Project-77363-77277.git)
cd Project-77363-77277
