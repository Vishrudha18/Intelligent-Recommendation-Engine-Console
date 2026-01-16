## 📌 Intelligent Recommendation Engine

Console-Based Java Project

## 🔹 Description

An intelligent console-based recommendation system developed using Java and MySQL.
The system recommends items to users based on category and user ratings.
It supports real-time updates, rating edits, and prevents duplicate ratings.

## 🚀 Features

✔ User Registration & Login
✔ View Available Items
✔ Rate Items (Decimal ratings supported)
✔ Edit Existing Ratings
✔ Prevent Duplicate Ratings
✔ Category-based Recommendations
✔ Smart Sorting (Best rated first)
✔ Real-time rating updates
✔ MySQL database integration

## 🛠 Technologies Used

- Java
- MySQL
- JDBC
- VS Code
- MySQL Connector J

## 📁 Project Structure

RecommendationEngine/
│
├── src/
│   ├── db/
│   │   └── DBConnection.java
│   ├── models/
│   │   ├── User.java
│   │   └── Item.java
│   ├── services/
│   │   ├── UserService.java
│   │   ├── ItemService.java
│   │   ├── RatingService.java
│   │   └── RecommendationService.java
│   └── Main.java
│
├── lib/
│   └── mysql-connector-j-9.2.0.jar
│
├── database.sql
└── README.md

## ⚙ Database Setup

- Open MySQL Workbench
- Run database.sql file

**Database & tables will be created automatically**

## ▶ How to Run

### Compile
javac -cp ".;lib/mysql-connector-j-9.2.0.jar" -d bin src\db\*.java src\models\*.java src\services\*.java src\Main.java

### Run
java -cp ".;bin;lib/mysql-connector-j-9.2.0.jar" Main

## 📊 Sample Output

--- Recommendation Engine ---
1. Register
2. Login
3. View Items
4. Get Recommendations
5. Rate Item
6. Exit

<img width="1919" height="1006" alt="Image" src="https://github.com/user-attachments/assets/a694419c-bfd0-460d-b45c-697fa438199a" />

<img width="1918" height="1003" alt="Image" src="https://github.com/user-attachments/assets/f841dbf7-bc40-45a6-ba85-2d08358e43f9" />

<img width="1919" height="480" alt="Image" src="https://github.com/user-attachments/assets/4358bd7f-d238-4720-89d7-60b78f275c92" />

<img width="1919" height="956" alt="Image" src="https://github.com/user-attachments/assets/699e2f12-7fae-4c6d-9d6e-997a0bf6e93c" />


## 🧠 Recommendation Logic

- Filters items by category
- Calculates average rating
- Sorts by highest rated
- Displays smart recommendations

## 🔐 Data Validation

✔ Login required
✔ Rating range (1.0 – 5.0)
✔ Duplicate rating prevention
✔ Edit rating option

## 🎯 Learning Outcomes

- JDBC database connectivity
- SQL joins & aggregation
- Clean project architecture
- Real-world recommendation logic

## 🔮 Future Enhancements

- Admin panel
- Collaborative filtering
- Recommendation history
- Export reports (CSV)
- GUI / Web version
