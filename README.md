# Object Oriented Programming and Design (OOPD) Workshop

Welcome to my **Object Oriented Programming and Design (OOPD)** workshop repository. This repository contains my weekly workshop assignments, Java programs, practical exercises, PDF question sheets, and learning progress throughout the 12-week workshop.

The main goal of this repository is to document my practical learning journey in Java programming and Object-Oriented Programming.

## 📚 Workshop Progress

| Week | Workshop | Topics | Status |
|---|---|---|---|
| Week 1 | Java Programming Fundamentals | Variables, Data Types, Operators, User Input, Classes & Objects | ✅ Completed |
| Week 2 | Inheritance and Abstraction | Inheritance, Super, Abstract Classes, Interfaces | ✅ Completed |
| Week 3 | Encapsulation and Polymorphism | Encapsulation, Access Modifiers, Immutable Objects, Polymorphism, Static & Final, Upcasting & Downcasting | ✅ Completed |
| Week 4 | Upcoming Workshop | To be updated | ⏳ Upcoming |
| Week 5 | Upcoming Workshop | To be updated | ⏳ Upcoming |
| Week 6 | Upcoming Workshop | To be updated | ⏳ Upcoming |
| Week 7 | Upcoming Workshop | To be updated | ⏳ Upcoming |
| Week 8 | Upcoming Workshop | To be updated | ⏳ Upcoming |
| Week 9 | Upcoming Workshop | To be updated | ⏳ Upcoming |
| Week 10 | Upcoming Workshop | To be updated | ⏳ Upcoming |
| Week 11 | Upcoming Workshop | To be updated | ⏳ Upcoming |
| Week 12 | Upcoming Workshop | To be updated | ⏳ Upcoming |

**Current Progress: 3 / 12 Workshops Completed**

---

## 🟢 Week 1 – Java Programming Fundamentals

### About This Workshop

The first workshop introduces the fundamentals of Java programming. It focuses on understanding Java syntax, variables, data types, mathematical operations, user input, and basic object-oriented programming.

### What I Learned

- Displaying output using Java.
- Declaring and using variables.
- Working with primitive data types (`int`, `double`, `char`).
- Performing arithmetic operations.
- Calculating areas of geometric shapes.
- Using Heron's formula to calculate the area of a triangle.
- Converting Celsius to Fahrenheit.
- Calculating simple interest.
- Taking user input in Java.
- Creating classes and objects.
- Using constructors.
- Overriding the `toString()` method.

### Practical Exercises

The workshop contains 12 practical exercises:

1. Printing a message using a variable.
2. Calculating the difference and product of two numbers.
3. Printing integer, double, and character values.
4. Calculating the area of a triangle.
5. Calculating the area of a square.
6. Converting Celsius to Fahrenheit.
7. Calculating simple interest.
8. Performing basic arithmetic operations.
9. Calculating the area of a circle.
10. Calculating the total cost of items.
11. Creating a Book class and overriding `toString()`.
12. Creating a Rectangle class with a constructor and `toString()` method.

### Why This Workshop Matters

These exercises establish the foundation for writing Java programs and understanding how classes, objects, variables, and methods work.

### Workshop Materials

📄 [View Workshop 1 PDF](docs/workshops/Workshop-1.pdf)

💻 **Source Code:** `workshop1/`

### Next Workshop

Week 2 builds on these programming fundamentals by introducing inheritance, abstraction, and interfaces in Java.

---

## 🟢 Week 2 – Inheritance and Abstraction

### About This Workshop

The second workshop focuses on important Object-Oriented Programming concepts, especially inheritance, abstraction, interfaces, and code reusability.

### What I Learned

**1. Types of Inheritance**
- Single Inheritance
- Multilevel Inheritance
- Hierarchical Inheritance
- Hybrid Inheritance using interfaces

**2. Super Keyword**
- Accessing parent class constructors using `super()`.
- Accessing parent class methods using `super`.

**3. Abstract Classes and Methods**
- Creating abstract classes.
- Defining abstract methods.
- Implementing abstract methods in subclasses.
- Using concrete methods inside abstract classes.

**4. Interfaces**
- Creating and implementing interfaces.
- Implementing multiple interfaces.
- Understanding interface methods.

**5. Multiple Inheritance**
- Achieving multiple inheritance using interfaces.
- Handling default method conflicts between interfaces.

### Practical Exercises

The workshop contains 12 practical exercises covering:

1. Single inheritance.
2. Multilevel inheritance.
3. Hierarchical inheritance.
4. Hybrid inheritance using interfaces.
5. Accessing parent constructors using `super`.
6. Accessing parent methods using `super`.
7. Abstract classes with abstract methods.
8. Abstract classes with concrete methods.
9. Basic interface implementation.
10. Implementing multiple interfaces.
11. Multiple inheritance using interfaces.
12. Resolving default method conflicts.

### Why This Workshop Matters

Inheritance and abstraction help developers write reusable, organized, and maintainable code. These concepts are essential for understanding real-world object-oriented software development.

### Workshop Materials

📄 [View Workshop 2 PDF – Inheritance and Abstraction](docs/workshops/Workshop-2-Inheritance-and-Abstraction.pdf)

💻 **Source Code:** `Workshop2_Java/`

### Next Workshop

Week 3 introduces encapsulation, immutable objects, polymorphism, and type casting in Java.

---

## 🟢 Week 3 – Encapsulation and Polymorphism

### About This Workshop

The third workshop focuses on advanced Object-Oriented Programming concepts in Java. It covers encapsulation, access modifiers, immutable objects, polymorphism, static and final keywords, upcasting, and downcasting.

The practical exercises use competitor-related classes to demonstrate how these concepts work in real Java programs.

### What I Learned

**1. Encapsulation and Access Modifiers**
- Creating classes with private fields.
- Using getters and setters to access private data.
- Controlling access to class attributes.
- Applying validation inside setter methods.
- Preventing invalid competitor IDs and levels.

**2. Immutable Objects**
- Creating immutable classes.
- Using `final` fields.
- Initializing objects through constructors.
- Understanding why immutable objects cannot be modified after creation.

**3. Polymorphism**
- Creating subclasses from a superclass.
- Method overriding.
- Runtime polymorphism.
- Method overloading.
- Implementing different `getOverallScore()` methods.
- Understanding average and weighted average calculations.

**4. Static and Final**
- Using the `final` keyword with variables.
- Making competitor IDs final.
- Understanding final methods.
- Preventing method overriding using `final`.

**5. Upcasting and Downcasting**
- Converting subclass references into superclass references.
- Understanding runtime method execution.
- Accessing parent and child class methods.
- Downcasting superclass references into subclasses.
- Using `instanceof` for safe type checking.
- Handling `ClassCastException`.

### Practical Exercises

The workshop contains 14 practical exercises covering:

1. Creating an `XXXCompetitor` class with private fields, getters, setters, and an overall score method.
2. Adding validation to setters for competitor IDs and competition levels.
3. Creating an immutable `Name` class using final fields and constructors.
4. Creating Beginner, Intermediate, and Advanced competitor subclasses with overridden score methods.
5. Demonstrating runtime polymorphism and method overloading.
6. Making competitor IDs final and demonstrating that they cannot be changed.
7. Creating a `CompetitionRules` class with a final method and understanding why it cannot be overridden.
8. Demonstrating upcasting and understanding parent reference limitations.
9. Creating `Competitor` and `ArcheryCompetitor` classes to demonstrate upcasting.
10. Creating Archery, Esports, and Shooting competitors and storing them in an `ArrayList<Competitor>`.
11. Demonstrating downcasting to access subclass-specific methods.
12. Using `instanceof` to safely downcast multiple competitor types.
13. Upcasting an `EsportsCompetitor` and safely downcasting it to access `getGamePlayed()`.
14. Demonstrating and handling `ClassCastException` when attempting an invalid downcast.

### Why This Workshop Matters

Encapsulation helps protect data and maintain control over how objects are modified. Immutable objects improve data reliability, while polymorphism allows flexible and reusable code.

Upcasting and downcasting help developers understand object relationships and runtime behavior in Java.

These concepts are important for developing structured, maintainable, and scalable object-oriented applications.

### Workshop Materials

📄 [View Workshop 3 PDF – Encapsulation and Polymorphism](docs/workshops/OODP-Week-3-Workshop.pdf)

💻 **Source Code:** `Workshop3_Java/`

### Next Workshop

Week 4 will continue building on the Java and Object-Oriented Programming concepts learned in the previous workshops. The exact topics and practical exercises will be added when the next workshop is assigned.

---

## 🎥 Workshop Video Recordings

Workshop recordings will be organized here so visitors can follow the practical demonstrations alongside the assignments.

- Week 1 – Java Programming Fundamentals: To be added.
- Week 2 – Inheritance and Abstraction: To be added.
- Week 3 – Encapsulation and Polymorphism: To be added.

---

## 🛠️ Technologies and Tools

- **Programming Language:** Java
- **IDE:** Eclipse IDE
- **Version Control:** Git & GitHub
- **Core Concepts:** Object-Oriented Programming

## 📁 Repository Structure

```text
oopd-workshop/
│
├── README.md
│
├── workshop1/
│   └── Java source files
│
├── Workshop2_Java/
│   └── Java source files
│
├── Workshop3_Java/
│   └── Java source files
│
└── docs/
    └── workshops/
        ├── Workshop-1.pdf
        ├── Workshop-2-Inheritance-and-Abstraction.pdf
        └── OODP-Week-3-Workshop.pdf
```

## 🎯 Learning Objectives

Throughout these 12 workshops, I aim to:

- Improve my Java programming skills.
- Understand Object-Oriented Programming principles.
- Develop problem-solving abilities.
- Practice writing clean and reusable code.
- Gain hands-on experience through practical assignments.
- Build a strong foundation for software development.

## 📌 Note

This repository will be updated weekly as I complete new workshops. Each completed workshop will include its practical source code, assignment PDF, and relevant learning materials.

**Learning by coding, improving through practice!**

---

*Repository maintained as part of my Object Oriented Programming and Design learning journey.*
