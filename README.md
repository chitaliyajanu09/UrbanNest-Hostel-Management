# 🏨 UrbanNest Hostel Management System

A web-based Hostel Management System developed using Java, Spring Boot, Thymeleaf and MySQL. It provides a centralized platform for managing hostel activities, including student records, room allocation, fees, library, mess, complaints, leave applications and laundry services.

The application provides separate panels for Admin, Students and Parents to make hostel management simple, efficient and organized.

---

## 📌 Table of Contents

- About the Project
- Project Objectives
- Key Features
- Application Modules
- Technologies Used
- User Roles
- Database Management
- Project Structure
- Application Workflow
- Installation and Setup
- How to Run the Project
- Dependencies
- Security
- Future Enhancements
- Conclusion
- Author

---

## 📖 About the Project

UrbanNest Hostel Management System is a web-based application designed to simplify hostel administration and student services.

The application provides three main panels:

**1. Admin Panel:** Allows administrators to manage students, parents, rooms, library, mess, fees, complaints, leave approvals and laundry services.

**2. Student Panel:** Allows students to access room details, fee information, mess menu, library, laundry services, complaints, leave applications and profile information.

**3. Parent Panel:** Allows parents to view linked student information and manage pending leave applications by approving or rejecting them before final administrator approval.

The application provides a clean and professional user interface with a beige and brown colour theme.

---

## 🎯 Project Objectives

- To digitize hostel management activities.
- To manage student information efficiently.
- To maintain room allocation and availability records.
- To manage hostel fee information.
- To provide library and mess management facilities.
- To simplify complaint registration and management.
- To manage student leave applications.
- To provide laundry service management.
- To provide parents with access to student leave applications.
- To reduce manual paperwork and administrative work.

---

## ✨ Key Features

### 1. User Authentication
- Student registration and login.
- Admin login.
- Parent login.
- Password validation.
- Password show/hide functionality.
- Role-based access.

### 2. Dashboard
- Separate Admin and Student dashboards.
- Organized navigation.
- Access to different hostel modules.
- User-friendly dashboard interface.

### 3. Student Management
- Manage student information.
- View student details.
- Maintain student records.

### 4. Room Management
- Manage hostel rooms.
- Maintain room numbers and room types.
- Track room capacity.
- Track occupied and available beds.

### 5. Fee Management
- Maintain student fee records.
- View total fee amounts.
- Track paid and pending amounts.
- Manage fee due dates and payment status.

### 6. Library Management
- Manage library books.
- Maintain book availability.
- Issue books to students.
- Maintain issued book records.

### 7. Mess Management
- Manage daily mess menu.
- Display breakfast, lunch and dinner information.

### 8. Complaint Management
- Students can submit complaints.
- Admin can view submitted complaints.
- Manage complaint status.
- Provide administrative responses.

### 9. Leave Management
- Students can submit leave applications.
- Parents can approve or reject pending applications.
- Admin can provide final leave approval.

### 10. Laundry Management
- Students can place laundry orders.
- Manage clothing quantities.
- Maintain laundry order amounts.
- Track order and payment status.

### 11. Parent Panel
- Parent login.
- View linked student information.
- View pending leave applications.
- Approve leave applications.
- Reject leave applications.
- Forward applications for administrator's final approval.

### 12. Professional UI Design
- Beige and brown colour theme.
- Clean and organized layouts.
- Consistent sidebar navigation.
- User-friendly interface.
- Separate navigation for Admin and Students.

---

## 👥 Application Modules

### A. Admin Module

The Admin Module is designed to manage hostel operations.

Main functionalities:

- Admin Dashboard
- Student Management
- Parent Management
- Room Management
- Library Management
- Mess Management
- Fee Management
- Complaint Management
- Leave Approval
- Laundry Management

### B. Student Module

The Student Module allows students to access hostel services.

Main functionalities:

- Student Dashboard
- My Room
- Fee Details
- Mess Menu
- Library
- Laundry Service
- Complaint Submission
- Leave Application
- Profile Management
- Logout

### C. Parent Module

The Parent Module allows parents to stay connected with their linked student's leave applications.

Main functionalities:

- Parent Login
- Linked Student Information
- Pending Leave Applications
- Approve Leave Application
- Reject Leave Application
- Logout

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend Programming |
| Spring Boot | Backend Framework |
| Spring MVC | Web Application Development |
| Spring Data JPA | Database Operations |
| Hibernate | Object Relational Mapping |
| MySQL | Database Management |
| HTML | Frontend Structure |
| CSS | Frontend Styling |
| JavaScript | Frontend Interactivity |
| Thymeleaf | Dynamic Web Pages |
| Maven | Dependency Management |
| Eclipse IDE | Development Environment |
| Git | Version Control |
| GitHub | Source Code Hosting |

---

## 🗄️ Database Management

**Database Name:** `hostel_management`

The application uses MySQL to store and manage hostel-related information.

### Main Database Entities

| Entity | Description |
|---|---|
| User | Stores student and user information |
| ParentAccount | Stores parent account information |
| Room | Stores hostel room details |
| Fee | Stores student fee records |
| Complaint | Stores student complaints |
| LeaveRequest | Stores leave application details |
| LaundryOrder | Stores laundry order information |
| Book | Stores library book details |
| IssuedBook | Stores issued book records |
| MessMenu | Stores daily mess menu information |

---

## 📂 Project Structure

The project follows a Spring Boot MVC architecture.

```text
HostelManagement/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/hostel/
│       │       ├── config/
│       │       ├── controller/
│       │       ├── entity/
│       │       ├── repository/
│       │       └── service/
│       │
│       └── resources/
│           ├── static/
│           │   ├── css/
│           │   ├── js/
│           │   └── images/
│           │
│           ├── templates/
│           │   └── fragments/
│           │
│           └── application.properties
│
├── pom.xml
└── README.md
```

*Note: This is the main logical structure. Refer to the actual project folders for the complete file list.*

---

## 🔄 Application Workflow

```text
             Start Application
                    |
                    v
                 Login Page
                    |
                    v
               Authentication
                    |
          +---------+---------+
          |         |         |
          v         v         v
        Admin    Student    Parent
          |         |         |
          v         v         v
       Admin     Student    Parent
      Dashboard Dashboard  Dashboard
          |         |         |
          v         v         v
     Manage All  Access    View Linked
      Modules   Services    Student
          |         |         |
          |         v         v
          |     Apply Leave  Review Leave
          |         |         |
          +---------+---------+
                    |
                    v
                  Logout
```

---

## 💻 Installation and Setup

Follow these steps to run the project on your computer.

### Step 1: Install Required Software

Install the following:

- Java Development Kit (JDK 21)
- Eclipse IDE
- MySQL Server
- MySQL Workbench
- Git

### Step 2: Clone the Repository

Open CMD or Terminal and execute:

```bash
git clone https://github.com/chitaliyajanu09/UrbanNest-Hostel-Management.git
```

### Step 3: Open the Project

- Open Eclipse IDE.
- Select File → Import.
- Select Existing Maven Projects.
- Browse the downloaded project folder.
- Click Finish.

### Step 4: Create MySQL Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE hostel_management;
```

### Step 5: Configure Database

Open:

`src/main/resources/application.properties`

Configure your MySQL database URL, username and password according to your local system.

Do not upload private passwords or secret credentials to a public repository.

### Step 6: Update Maven Dependencies

In Eclipse:

- Right-click the project.
- Select Maven.
- Click Update Project.
- Click OK.

---

## ▶️ How to Run the Project

1. Open the project in Eclipse IDE.
2. Locate the main Spring Boot application class.
3. Right-click on the main class.
4. Select Run As → Spring Boot App.
5. Wait for the application to start successfully.
6. Open the application in your browser using the configured localhost port.

---

## 📦 Dependencies

The project uses Maven for dependency management.

Main technologies and frameworks:

- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL Connector
- Thymeleaf
- Spring Security
- Hibernate
- Maven

*Refer to `pom.xml` for the exact dependency versions used in the project.*

---

## 🔐 Security

The application uses authentication and role-based access to manage different user panels.

Recommended security practices:

- Use encrypted password storage.
- Validate user input.
- Restrict administrative operations to authorized users.
- Protect database credentials.
- Avoid uploading private configuration files and secrets to public repositories.

---

## 🚀 Future Enhancements

The following features can be considered for future development:

- SMS Notifications
- Online Fee Payment
- Student Attendance Management
- Advanced Reports and Analytics
- Parent Notifications
- Improved Hostel Service Management

---

## 🎓 Conclusion

UrbanNest Hostel Management System provides a centralized digital solution for managing hostel activities.

By combining Java, Spring Boot, MySQL and Thymeleaf, the application helps simplify hostel administration and improves communication between students, parents and administrators.

The project focuses on reducing manual work, organizing hostel records and providing an efficient hostel management experience.

---

## 👩‍💻 Author

**Janu Chitaliya**

**Project Name:** UrbanNest Hostel Management System

**Technology:** Java, Spring Boot, MySQL and Thymeleaf

**GitHub Username:** chitaliyajanu09

**GitHub Repository:** UrbanNest-Hostel-Management
