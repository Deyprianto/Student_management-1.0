# 📘 Student Management App

An Android application to manage student records using **Java, Volley, PHP, and MySQL**.

---

## ✨ Features

* 📋 View all students
* 🔍 Search students by name
* ➕ Add new student
* ✏️ Edit student information
* ❌ Delete student
* 🖼️ Upload student image

---

## 📱 Screenshots

### 🏠 Home Screen

![Home Screen](./images/home.jpeg)

---

### ➕ Add Student

![Add Student](./images/add.jpeg)

---

### ✏️ Edit Student

![Edit Student](./images/edit.jpeg)

---

### 🔍 Search Student

![Search Student](./images/search.jpeg)

---

## 🛠️ Tech Stack

* **Android (Java)**
* **Volley (HTTP Library)**
* **PHP (REST API)**
* **MySQL Database**

---

## 🔗 API Overview

### Get All Students

```sql
SELECT * FROM user_info;
```

### Search Students

```sql
SELECT * FROM user_info WHERE name LIKE '%keyword%';
```

---

## 🚀 Getting Started

1. Clone the repository:

   ```bash
   git clone https://github.com/your-username/your-repo-name.git
   ```

2. Open project in **Android Studio**

3. Setup backend:

   * Install XAMPP / Laragon
   * Place PHP files in `htdocs`
   * Import database

4. Update API base URL in your Android app

5. Run the app 🎉

---

## 📁 Project Structure

```
android-app/
api/
database/
images/
```

---

## ⚠️ Note

This project is intended for **learning and demonstration purposes**.

---

## 👨‍💻 Author

**Prianto Chandra Dey**
