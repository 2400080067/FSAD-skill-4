# Skill-4: Spring Dependency Injection – Constructor & Setter Injection

## 📌 Overview
This project demonstrates **Constructor Injection** and **Setter Injection** using:
- **XML Configuration** (`applicationContext.xml` + `ClassPathXmlApplicationContext`)
- **Annotation/Java Configuration** (`AppConfig.java` + `AnnotationConfigApplicationContext`)

---

## 📁 Project Structure
```
spring-di-skill4/
├── pom.xml
└── src/
    └── main/
        ├── java/com/training/di/
        │   ├── xml/
        │   │   ├── Student.java          ← POJO (XML config)
        │   │   └── MainXML.java          ← Loads XML IoC container
        │   └── annotation/
        │       ├── Student.java          ← POJO (Annotation config)
        │       ├── AppConfig.java        ← @Configuration class
        │       └── MainAnnotation.java   ← Loads Annotation IoC container
        └── resources/
            └── applicationContext.xml    ← Spring XML bean definitions
```

---

## 🔧 Prerequisites
- Java 17+
- Maven 3.8+

---

## ▶️ How to Run

### Option 1 – XML Configuration
```bash
mvn compile exec:java -Dexec.mainClass="com.training.di.xml.MainXML"
```

### Option 2 – Annotation Configuration
```bash
mvn compile exec:java -Dexec.mainClass="com.training.di.annotation.MainAnnotation"
```

### Option 3 – Using your IDE
- Right-click `MainXML.java` → Run
- Right-click `MainAnnotation.java` → Run

---

## 💡 Concepts Demonstrated

| Feature | XML Config | Annotation Config |
|---|---|---|
| Constructor Injection | `<constructor-arg>` | `new Student(...)` in `@Bean` |
| Setter Injection | `<property>` | `@Value` on setter / explicit setter call |
| Container Type | `ClassPathXmlApplicationContext` | `AnnotationConfigApplicationContext` |

---

## 🧪 Expected Output (XML)
```
[XML] Student bean created via Parameterised Constructor (Constructor Injection path)
[XML] Student bean created via No-Arg Constructor (Setter Injection path)
[XML] setCourse() called → M.Tech AI
[XML] setYear() called → 1

----- [1] Constructor Injection -----
Retrieved Bean  : Student { studentId=101, name='Alice Johnson', course='B.Tech CSE', year=2 }

----- [2] Setter Injection -----
Retrieved Bean  : Student { studentId=102, name='Bob Smith', course='M.Tech AI', year=1 }
```

---

## 📤 GitHub Push Commands
```bash
git init
git add .
git commit -m "Skill-4: Spring DI - Constructor and Setter Injection"
git remote add origin https://github.com/<your-username>/spring-di-skill4.git
git push -u origin main
```
