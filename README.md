# Student Management System (CRUD + MVC)

A complete Java console application implementing CRUD operations using the MVC (Model-View-Controller) design pattern.

## 📁 Project Structure

```
mini-project/
├── src/
│   ├── Main.java                    # Application entry point
│   ├── controller/
│   │   └── StudentController.java   # Business logic layer
│   ├── db/
│   │   └── Database.java            # In-memory database (singleton)
│   ├── dto/
│   │   ├── StudentRequest.java      # Data Transfer Object for input
│   │   └── StudentResponse.java     # Data Transfer Object for output
│   ├── exception/
│   │   ├── StudentNotFoundException.java
│   │   └── ValidationException.java
│   ├── mapper/
│   │   └── StudentMapper.java       # Maps between entities and DTOs
│   ├── model/
│   │   └── Student.java             # Entity model
│   └── view/
│       └── ConsoleView.java         # User interface layer
└── README.md
```

## 🎯 Features

### CRUD Operations
1. **Create** - Add new students to the system
2. **Read** - View all students or search by ID
3. **Update** - Modify existing student information
4. **Delete** - Remove students from the system
5. **Search** - Find students by name

### Architecture Pattern - MVC
- **Model** (`model/Student.java`): Represents the data structure
- **View** (`view/ConsoleView.java`): Handles all user interface interactions
- **Controller** (`controller/StudentController.java`): Manages business logic and coordinates between Model and View

### Additional Components
- **DTO Layer**: Separates internal data representation from external API
- **Mapper**: Converts between entities and DTOs
- **Exception Handling**: Custom exceptions for better error management
- **Database**: Singleton pattern for in-memory data storage
- **Validation**: Input validation for all fields

## 🚀 How to Compile and Run

### Compile the project:
```bash
javac -d out -sourcepath src src\Main.java
```

### Run the application:
```bash
java -cp out Main
```

## 📖 Usage

When you run the application, you'll see a menu with the following options:

```
╔═══════════════════════════════════════════╗
║     STUDENT MANAGEMENT SYSTEM (CRUD)      ║
╚═══════════════════════════════════════════╝
  1. View All Students
  2. View Student by ID
  3. Add New Student
  4. Update Student
  5. Delete Student
  6. Search Students by Name
  0. Exit
───────────────────────────────────────────
  Choose option:
```

### Example Operations:

#### 1. View All Students
- Displays a formatted table of all students in the system
- Shows ID, Name, Email, Major, and GPA

#### 2. View Student by ID
- Enter a student ID to view detailed information
- Shows error if student not found

#### 3. Add New Student
- Enter student details:
  - Name (required)
  - Email (must contain @)
  - Major (required)
  - GPA (0.0 - 4.0)
- Returns success message with new student ID

#### 4. Update Student
- Enter student ID
- View current information
- Enter new information
- All validations apply

#### 5. Delete Student
- Enter student ID
- View student details
- Confirm deletion (yes/no)
- Student is removed if confirmed

#### 6. Search Students by Name
- Enter name (partial match supported)
- Displays all matching students
- Case-insensitive search

## 🎨 Sample Data

The application comes with 3 pre-loaded students:
1. John Doe - Computer Science - 3.8 GPA
2. Jane Smith - Mathematics - 3.9 GPA
3. Bob Johnson - Physics - 3.5 GPA

## ✅ Validation Rules

- **Name**: Cannot be empty
- **Email**: Must contain @ symbol
- **Major**: Cannot be empty
- **GPA**: Must be between 0.0 and 4.0

## 🏗️ Design Patterns Used

1. **MVC (Model-View-Controller)**: Separates concerns
2. **Singleton**: Database instance
3. **DTO (Data Transfer Object)**: Request/Response objects
4. **Mapper Pattern**: Entity-DTO conversion

## 🔧 Technical Details

- **Language**: Java
- **Java Version**: Compatible with Java 8+
- **Dependencies**: None (pure Java)
- **Storage**: In-memory (data lost on exit)
- **Input/Output**: Console-based

## 📝 Code Quality Features

- ✅ Proper separation of concerns
- ✅ Exception handling
- ✅ Input validation
- ✅ Clean code principles
- ✅ Consistent naming conventions
- ✅ Comprehensive error messages
- ✅ User-friendly interface

## 🎓 Learning Objectives

This project demonstrates:
- MVC architecture implementation
- CRUD operations
- Object-oriented programming
- Exception handling
- Data validation
- Design patterns
- Code organization
- User interface design

## 📄 License

This is an educational project created for learning purposes.

## 👨‍💻 Author

Created as a mini-project demonstration of CRUD + MVC pattern in Java.

