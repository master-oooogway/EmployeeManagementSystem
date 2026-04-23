EMPLOYEE MANAGEMENT SYSTEM  
============================

PROJECT OVERVIEW:
-----------------
This is a Full Stack Employee Management System developed as a part of academic project work.  
It allows users to perform CRUD operations on employee data, family members, departments, designations, and more with proper validation and authentication.  

The system is built using:
- Spring Boot (Java) for backend REST APIs with Spring Security and JWT Authentication  
- MySQL as the production database (auto table generation via JPA/Hibernate)  
- React.js with Vite for the frontend interface  
- Tailwind CSS for UI styling  
- Axios for API requests  

FOLDER STRUCTURE:
-----------------
- `ems-backend/` - Spring Boot backend project  
- `ems-frontend/` - React frontend project  
- `Screenshots/` - Project screenshots used for documentation and presentation  
- `Report/` - Final project report in Word format  
- `start-ems.bat` - Startup script to run backend and frontend together  
- `.vscode/` - VS Code workspace settings  

HOW TO RUN:
-----------
1. Open `ems-backend/` in your IDE (VS Code/IntelliJ/Eclipse), configure MySQL credentials in `application.properties`, and run the Spring Boot application.  
2. Open terminal in `ems-frontend/` and run:  
   - `npm install`  
   - `npm run dev`  
3. Access the frontend at `http://localhost:5173/` and backend APIs at `http://localhost:8080/`.  

FEATURES IMPLEMENTED:
---------------------
- Authentication with JWT  
- Employee CRUD with validations  
- Department, Designation, Family Members CRUD  
- Responsive Frontend UI with form validations  
- RESTful API integration with Axios  
- Testing with Postman and browser UI  

NOTES:
------
- Database tables are automatically created by Spring Boot on first run  
- Make sure MySQL service is running before starting backend  
- Frontend and Backend are loosely coupled — can be deployed separately  

CREDITS:
--------
Developed by Ketan Verma (SSIPMT Raipur) as part of Vocational Training Project  
Mentors: [Add Mentor Names if any]  

