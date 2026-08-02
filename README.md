# Team Management System (Java Swing + JDBC + MySQL)

A desktop-based **Team Management System** built using **Java Swing**, **JDBC**, and **MySQL**. This application provides a simple graphical interface for managing team/student records and performing CRUD (Create, Read, Update, Delete) operations directly on a MySQL database.

---

## 📌 Features

- ➕ Insert new team member records
- 📋 Fetch and display all records
- ✏️ Update GPA using member name
- ❌ Delete a specific record
- 🗑️ Delete all records from the table
- 📊 Sort records by GPA (Highest to Lowest)
- 🔍 Search functionality:
  - GPA greater than a value
  - GPA between two values
  - Search by Name using LIKE operator
- 📑 Displays data using `JTable`

---

## 🛠️ Technologies Used

- Java
- Java Swing (GUI)
- JDBC
- MySQL
- AWT
- SQL

---

## 📂 Project Structure

```
Team-Management-System/
│
├── UiJdbcProject.java
├── README.md
└── screenshots/ (Optional)
```

---

## 🗄️ Database Setup

### 1. Create Database

```sql
CREATE DATABASE employees;
```

### 2. Use Database

```sql
USE employees;
```

### 3. Create Table

```sql
CREATE TABLE onkars_team_ois(
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    age INT,
    gender VARCHAR(20),
    course VARCHAR(100),
    year INT,
    email VARCHAR(100),
    phone VARCHAR(20),
    address VARCHAR(255),
    gpa DECIMAL(3,2)
);
```

---

## ⚙️ JDBC Configuration

Update the database credentials inside the project if needed.

```java
con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/employees",
    "root",
    "YOUR_PASSWORD"
);
```

Replace:

```
YOUR_PASSWORD
```

with your MySQL password.

---

## ▶️ How to Run

### Step 1

Clone the repository

```bash
git clone https://github.com/yourusername/Team-Management-System.git
```

### Step 2

Open the project in Eclipse, IntelliJ IDEA, or NetBeans.

### Step 3

Add the **MySQL JDBC Driver** (`mysql-connector-j.jar`) to your project's build path.

### Step 4

Create the database and table using the SQL commands provided above.

### Step 5

Run

```
UiJdbcProject.java
```

---

## 📷 Application Interface

The application contains:

- Form for entering member details
- CRUD operation buttons
- Search panel
- JTable for displaying records

You can add screenshots inside a `screenshots` folder and include them here.

Example:

```
screenshots/home.png
```

---

## 📋 Available Operations

### Insert

Adds a new member to the database.

### Fetch

Displays all records in the JTable.

### Update

Updates the GPA of a member using their name.

### Delete

Deletes a specific member by name.

### Delete Table

Removes every record from the table.

### Order By GPA

Displays members sorted by GPA in descending order.

### Search Options

- WHERE GPA >
- BETWEEN GPA
- LIKE Name

---

## 🖥️ GUI Components

- JFrame
- JPanel
- JLabel
- JTextField
- JButton
- JTable
- JScrollPane
- JComboBox
- DefaultTableModel
- JOptionPane

---

## 📚 SQL Queries Used

### Insert

```sql
INSERT INTO onkars_team_ois (...);
```

### Fetch

```sql
SELECT * FROM onkars_team_ois;
```

### Update

```sql
UPDATE onkars_team_ois
SET gpa = ?
WHERE name = ?;
```

### Delete

```sql
DELETE FROM onkars_team_ois
WHERE name = ?;
```

### Delete All

```sql
DELETE FROM onkars_team_ois;
```

### Order By GPA

```sql
SELECT * FROM onkars_team_ois
ORDER BY gpa DESC;
```

### Search

```sql
SELECT * FROM onkars_team_ois
WHERE gpa > ?;

SELECT * FROM onkars_team_ois
WHERE gpa BETWEEN ? AND ?;

SELECT * FROM onkars_team_ois
WHERE name LIKE '%keyword%';
```

---

## 🚀 Future Improvements

- Use `PreparedStatement` to prevent SQL Injection.
- Input validation for all fields.
- Email and phone number validation.
- Search by multiple fields.
- Export data to Excel/PDF.
- Login authentication.
- Update all member details instead of only GPA.
- Better UI design using JavaFX or FlatLaf.
- Pagination for large datasets.

---

## ⚠️ Limitations

- Uses `Statement` instead of `PreparedStatement`.
- Password is hardcoded.
- No authentication system.
- No input validation.
- Updates only GPA.
- Deletes records based on name only.

---

## 👨‍💻 Author

**Tejas M. Surkar**

- GitHub: https://github.com/tejas666-ai
- LinkedIn: https://www.linkedin.com/in/tejas-surkar-7a620a363

---

## ⭐ If you found this project useful, consider giving it a star on GitHub!
