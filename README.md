# SoCompany Management System

A comprehensive Java Swing application designed for efficient enterprise management, including employee tracking, inventory control, and sales monitoring.

## 🚀 Features

### 🔐 Authentication & Security
- **Secure Login & Registration**: Role-based access control for Admins and standard Users.
- **Modern UI**: Elegant gradient-based interfaces with focus on user experience.

### 👥 Employee Management
- **Full CRUD Support**: Manage employee records seamlessly.
- **Smart Filtering**: Filter employees by salary range or search by name/position.
- **Dynamic View**: Instantly update lists without refreshing the page.

### 📦 Product & Inventory Management
- **Real-time Inventory**: Monitor stock levels and receive "Out of Stock" alerts.
- **Multi-Criteria Sorting**: Organize products by name, price, or stock quantity.
- **Categorization**: Group products for better warehouse management.

### 📊 Sales Tracking & Analytics
- **Integrated Sales**: Link transactions to specific staff and products.
- **Advanced Filtering**: Analyze sales performance within specific date ranges.
- **Financial Calculations**: Automated profit and total sales tracking per item.

### 📈 Interactive Dashboards
- **Data Visualization**: High-impact charts (Bar & Pie) powered by JFreeChart.
- **Employee Rankings**: Visualize top performers based on sales data.
- **Inventory Insights**: Distribution charts for product stock and sales popularity.
- **Admin Control**: Centralized hub for system overview and administrative actions.

## 🛠 Tech Stack
- **Language**: Java 22 (Standard Edition)
- **UI Framework**: Java Swing (with AWT for advanced graphics)
- **Database**: MySQL (Reliable relational storage)
- **Library Stack**: 
  - `MySQL Connector/J`: Database connectivity
  - `JFreeChart`: Professional chart rendering
  - `JCommon`: Shared chart components

## 📋 Database Setup

1. Create a MySQL database named `socompany`.
2. Execute the following SQL schema to set up the required tables:

```sql
CREATE DATABASE IF NOT EXISTS socompany;
USE socompany;

-- Users table (Role-based access)
CREATE TABLE UTILISATEURS (
    ID_Utilisateur INT AUTO_INCREMENT PRIMARY KEY,
    Nom_Utilisateur VARCHAR(50) UNIQUE NOT NULL,
    Mot_de_Passe VARCHAR(50) NOT NULL,
    Role_Utilisateur ENUM('Admin', 'Utilisateur') NOT NULL
);

-- Employees table
CREATE TABLE employes (
    ID_Employe INT AUTO_INCREMENT PRIMARY KEY,
    Nom VARCHAR(50) NOT NULL,
    Prenom VARCHAR(50) NOT NULL,
    Poste VARCHAR(50),
    Salaire DOUBLE
);

-- Products table
CREATE TABLE produits (
    ID_Produit INT AUTO_INCREMENT PRIMARY KEY,
    Nom VARCHAR(100) NOT NULL,
    Prix DOUBLE,
    Quantity INT
);

-- Sales table
CREATE TABLE ventes (
    ID_Vente INT AUTO_INCREMENT PRIMARY KEY,
    ID_Employe INT,
    ID_Produit INT,
    Quantity INT,
    Date_Vente DATE,
    FOREIGN KEY (ID_Employe) REFERENCES employes(ID_Employe),
    FOREIGN KEY (ID_Produit) REFERENCES produits(ID_Produit)
);

-- Initial Admin Credentials
-- User: admin | Pass: admin123
INSERT INTO UTILISATEURS (Nom_Utilisateur, Mot_de_Passe, Role_Utilisateur) 
VALUES ('admin', 'admin123', 'Admin');
```

## 🏃 How to Run

### Prerequisites
- Java Development Kit (JDK) 22 or higher.
- MySQL Server.
- Required JAR libraries (included in the workspace):
  - `mysql-connector-j-9.1.0.jar`
  - `jfreechart-1.0.19.jar`
  - `jcommon-1.0.23.jar`

### Steps
1. **Configure Database**: Ensure your MySQL server is running on `127.0.0.1:3306` with user `root` (no password).
2. **Compile and Run**: Use your favorite IDE (IntelliJ, Eclipse, NetBeans) or compile via terminal.
3. **Run class**:
    The main entry point is the `LoginFrame` class.
    ```bash
    java AuthentificationInterface.LoginFrame
    ```

# Images 
![alt text](image.png)
![alt text](image-1.png)
![alt text](image-2.png)
![alt text](image-3.png)
![alt text](image-4.png)
![alt text](image-5.png)
![alt text](image-6.png)
![alt text](image-7.png)

## 📝 License
This project is for educational purposes.
© 2024 Société SoCompany
