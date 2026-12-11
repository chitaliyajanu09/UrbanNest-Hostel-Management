🏨 UrbanNest Hostel Management System

📌 About the Project

UrbanNest Hostel Management System is a web-based application developed to simplify and manage hostel activities digitally. It provides a centralized platform for students, administrators, and parents to manage hostel-related services efficiently.

The system helps reduce manual work and makes hostel management easier, faster, and more organized.

🎯 Project Objectives

- Manage student information.
- Manage hostel rooms and room allocation.
- Maintain fee records.
- Manage library books and book issuing.
- Display mess menu information.
- Submit and manage student complaints.
- Apply for leave and manage leave approvals.
- Manage laundry services.
- Provide a separate Parent Panel.

 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend Programming |
| Spring Boot | Backend Framework |
| Spring MVC | Web Application Development |
| Spring Data JPA | Database Operations |
| Hibernate | ORM |
| MySQL | Database |
| HTML | Frontend Structure |
| CSS | Frontend Styling |
| JavaScript | Frontend Interactivity |
| Thymeleaf | Dynamic Web Pages |
| Maven | Project Management |
| Eclipse IDE | Development Environment |

 👥 User Roles

 1. Admin Panel
- Dashboard
- Student Management
- Parent Management
- Room Management
- Library Management
- Mess Management
- Fee Management
- Complaint Management
- Leave Approval
- Laundry Management

2. Student Panel
- Student Dashboard
- My Room
- Fee Details
- Mess Menu
- Library
- Laundry Service
- Complaint Submission
- Leave Application
- Profile Management

 3. Parent Panel
- Parent Login
- View Linked Student Information
- View Pending Leave Applications
- Approve or Reject Leave Applications
- Logout

🗄️ Database

Database Name: hostel_management

The project uses MySQL for storing and managing application data.

Main database entities:

- User
- ParentAccount
- Room
- Fee
- Complaint
- LeaveRequest
- LaundryOrder
- Book
- IssuedBook
- MessMenu

⚙️ Installation and Setup

Step 1: Clone the Repository

bash
git clone https://github.com/YOUR-USERNAME/UrbanNest-Hostel-Management.git


Step 2: Open Project

- Open Eclipse IDE.
- Select File → Import.
- Select Existing Maven Projects.
- Choose the downloaded project folder.
- Click Finish.

Step 3: Create MySQL Database

Open MySQL and execute:

sql
CREATE DATABASE hostel_management;

Step 4: Configure Database

Update your database username and password in:

src/main/resources/application.properties

Use your own MySQL credentials.

Step 5: Run the Application

- Open the main Spring Boot application class.
- Right-click on the file.
- Select Run As → Spring Boot App.

Open the application in your browser using the configured localhost port.

📂 Project Structure


UrbanNest-Hostel-Management/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/hostel/
│   │   │       ├── controller/
│   │   │       ├── entity/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       └── config/
│   │   │
│   │   └── resources/
│   │       ├── templates/
│   │       ├── static/
│   │       └── application.properties
│   │
├── pom.xml
└── README.md

👩‍💻 Developer

Project Name: UrbanNest Hostel Management System

Developed By: Janu Chitaliya

📄 License

This project is developed for educational and academic purposes.
