  # 🌾 Nandurbar Krushi Hub
  
  **Nandurbar Krushi Hub** is a web-based agricultural platform designed to connect farmers and buyers through digital services. It helps farmers manage crop information and enables users to access agricultural features online.
  
  ## 🌐 Live Project
  
  - **Frontend:** https://6b028a1a9e95f62189143f87--regal-gumdrop-39ec0f.netlify.app/
  - **Backend API:** https://nandurbar-krushi-hub-backend.onrender.com
  
  ## ✨ Features
  
  - Farmer Registration and Login
  - Farmer Profile Management
  - Crop Listing Management
  - Add, View, Update and Delete Crop Records
  - Buyer and Farmer Dashboard
  - Admin Dashboard
  - Enquiry and Notification Management
  - Agricultural Equipment and Labour Information
  - Shop and Livestock Information
  
  ## 🛠️ Technologies Used
  
  ### Backend
  - Java 17
  - Spring Boot
  - Spring Web
  - Spring Data JPA
  - Hibernate
  - Maven
  - MySQL 8
  
  ### Frontend
  - HTML
  - CSS
  - JavaScript
  
  ### Tools and Deployment
  - Eclipse IDE / Spring Tool Suite
  - MySQL Workbench
  - Git and GitHub
  - Docker
  - Render
  - Netlify
  
  ## 🏗️ Backend Architecture
  
  The backend follows a layered architecture:
  
  ```text
  nandurbar-krushi-hub-backend/
  │
  ├── src/
  │   └── main/
  │       ├── java/
  │       │   └── krushi_hub/
  │       │       └── KurshiHubApplication.java
  │       │
  │       └── resources/
  │           └── application.properties
  │
  ├── Dockerfile
  ├── pom.xml
  └── README.md
  ```
  
  The application uses Controller, Service, Repository and Entity layers to organize backend functionality.
  
  ## 🔗 Farmer API Endpoints
  
  | Method | Endpoint | Description |
  |---|---|---|
  | POST | `/api/farmers/register` | Register a farmer |
  | POST | `/api/farmers/login` | Farmer login |
  | GET | `/api/farmers/profile/{mobile}` | Get farmer profile |
  
  ## 🌱 Crop Management
  
  The backend includes crop management functionality:
  
  - Add crop details
  - Retrieve crop records
  - Update crop information
  - Delete crop records
  
  Crop information includes crop name, description, expected price, quantity, unit, location and farmer mobile number.
  
  ## 🗄️ Database
  
  **Database:** MySQL
  
  **Database name:** `krushi_hub`
  
  Main data modules:
  - Farmers
  - Crops
  
  Spring Data JPA and Hibernate are used for database operations.
  
  ## ⚙️ Run Locally
  
  ### 1. Clone the Repository
  
  ```bash
  git clone https://github.com/tusharmarathe204-glitch/nandurbar-krushi-hub-backend.git
  ```
  
  ### 2. Open the Project
  
  Import the project into Eclipse or Spring Tool Suite as an existing Maven project.
  
  ### 3. Configure Database
  
  Create a MySQL database:
  
  ```sql
  CREATE DATABASE krushi_hub;
  ```
  
  Configure your database URL, username and password in `application.properties` or through environment variables.
  
  ### 4. Run the Application
  
  Run the main Spring Boot class:
  
  `KurshiHubApplication.java`
  
  The application uses port `8080` by default when deployed with the provided configuration.
  
  ## 🚀 Deployment
  
  - Backend hosted on Render.
  - MySQL used for persistent database storage.
  
  - Frontend hosted on Netlify.
  ## 🔐 Security Note
  
  Database credentials and other sensitive configuration values should be stored in environment variables. Do not commit passwords, API keys or private credentials to GitHub.
  
  ## 🔮 Future Enhancements
  
  - AI-based crop recommendation
  - Weather information for farmers
  - Crop disease detection
  - Live agricultural market prices
  - Improved farmer-buyer communication
  - Mobile application integration
  
  ## 👨‍💻 Developer
  
  **Tushar Ravindra Marathe**
  
  GitHub: https://github.com/tusharmarathe204-glitch
  
  **Project:** Nandurbar Krushi Hub
  
  ---
  
  *Developed to support farmers through digital agricultural services.*
