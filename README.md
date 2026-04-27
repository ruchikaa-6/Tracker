#  Fintrix – Expense Tracker

A modern and user-friendly **Expense Tracker Web Application** built using Java Spring Boot.
It helps users manage income and expenses efficiently with a clean dashboard and visual reports.

---

## Features

* ➕ Add, Edit, Delete Transactions
* 📊 Dashboard with Total Income, Expenses & Balance
* 🔍 Filter Transactions (All / Income / Expense)
* 📈 Reports & Analytics (Charts & Graphs)
* 🧾 Category-wise Expense Tracking
* 💡 Simple, clean, and intuitive UI

---
### Dashboard

<img width="1901" height="843" alt="image" src="https://github.com/user-attachments/assets/e7a8698c-1600-4520-ac94-a4fdca0a42f3" />


### Reports & Analytics

<img width="789" height="827" alt="image" src="https://github.com/user-attachments/assets/96a19fc4-5d5a-4876-962c-5c20a3bc0a4f" />

---

## Tech Stack

* **Backend:** Java, Spring Boot
* **Frontend:** Thymeleaf, HTML, CSS, Bootstrap
* **Database:** MySQL / H2
* **Tools:** Eclipse / IntelliJ, Git

---

## Project Structure

```
Fintrix-ExpenseTracker/
│
├── src/main/java/        → Backend (Controllers, Services, Models)
├── src/main/resources/
│   ├── templates/        → HTML pages (Thymeleaf)
│   ├── static/           → CSS, JS files
│   └── application.properties
│
├── pom.xml               → Maven dependencies
└── README.md
```

---

## How to Run

1️⃣ Clone the repository:

```
git clone https://github.com/your-username/Fintrix-ExpenseTracker.git
```

2️⃣ Open the project in IDE (Eclipse / IntelliJ)

3️⃣ Run the application:

```
mvn spring-boot:run
```

4️⃣ Open browser:

```
http://localhost:8080
```

---

## How It Works

* Users can add income and expense records
* The system stores data in the database
* Dashboard automatically calculates totals
* Charts provide visual analysis of spending patterns

---

##  Problem Solved

Traditional expense tracking using notebooks is:

* Time-consuming
* Error-prone
* Hard to analyze

Fintrix solves this by:

* Digital tracking
* Automatic calculations
* Visual insights

---

## Future Improvements

* Mobile responsiveness improvement
* User authentication (Login/Signup)
* Cloud deployment
* Advanced analytics
