# 🧠 Spring Dependency Injection – Hands-on Practice

## 📌 Project Overview

This project is a **learning-focused implementation of Dependency Injection (DI)** using **Java** and **Spring Boot**.

I started by creating objects **manually using `new`**, and then converted the same code into a **Spring Boot application** using:

* `@Component`
* `@Autowired`

The goal is to **clearly understand why Dependency Injection exists** and how **Spring manages object creation for us**.

---

## 🎯 Why I Built This Project

Before using Spring, I wanted to answer these questions clearly:

* ❓ Why do we need Dependency Injection?
* ❓ What problem does `new` create?
* ❓ What exactly does `@Autowired` do?
* ❓ How does Spring reduce coupling?

This project answers all of them **with code**, not theory.

---

## 🧩 Core Concept: Dependency Injection (DI)

### ❌ Problem (Without DI)

* Classes create their own dependencies using `new`
* Code becomes:

    * tightly coupled
    * hard to test
    * hard to change

### ✅ Solution (With DI)

* Dependencies are **created externally**
* Passed into a class by:

    * Constructor
    * or Spring using `@Autowired`

Spring becomes responsible for:

* Object creation
* Object lifecycle
* Injecting dependencies automatically

---

## 🏗️ Folder Structure 

```
src/main/java/com/ashu/robot
├── components
│   ├── AIchip.java
│   ├── Motor.java
│   └── Sensor.java
├── Robot.java
└── Main.java
```

---

## 💻 Example 1: Robot System

### 🔹 Step 1: Manual Dependency Creation (Without Spring)

### Components

* AIchip
* Motor
* Sensor

Each component has a simple method like `start()` or `load()`.

```java

AIchip aichip = new CPU();
Motor motor = new Motor();
Sensor sensor = new Sensor();

Robot robot = new Robot(aichip, motor, sensor);
robot.start();
```

❌ **Problem:**
`Robot` is tightly coupled with concrete implementations.

---

### 🔹 Step 2: Spring Dependency Injection (With Spring Boot)

### 🔸 Components

```java
@Component
public class AIchip {
    public void start() {
        System.out.println("AI processing data...");
    }
}
```

(Same for `Motor` and `Sensor`)

---

### 🔸 Robot Class

```java
@Component
public class Robot {

    @Autowired
    private AIchip aichip;

    @Autowired
    private Motor motor;

    @Autowired
    private Sensor sensor;

    public void start() {
        System.out.println("Robot is active 🤖");
        sensor.scan();
        motor.move();
        aichip.process();
    }
}
```

---

### 🔸 Main Application

```java
@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        ApplicationContext context =
                SpringApplication.run(Main.class, args);

        Computer computer = context.getBean(Robot.class);
        computer.start();
    }
}
```

---

### ✅ Output

```
Robot is active 🤖!
Sensor is scanning...
Motor is moving ...
AI processing data...
```

---

## 🧠 Key Learnings from Robot Example

- ✔ Spring creates objects automatically
- ✔ No `new` keyword inside dependent classes
- ✔ Loose coupling
- ✔ Easy to modify and test
- ✔ Real-world architecture foundation

---

## 🔑 Concepts Practiced

* Dependency Injection (DI)
* Inversion of Control (IoC)
* Spring Beans
* `@Component`
* `@Autowired`
* ApplicationContext
* Loose Coupling
* Real-world system modeling

---

## 🚀 Why This Matters for My Growth

* This mirrors **real industry Spring Boot projects**
* Builds **strong fundamentals**
* Makes frameworks **less magical**
* Prepares me for:

    * Backend internships
    * Microservices
    * Enterprise Java

---

## 🏁 Final Note

> **“Frameworks make sense only after you understand the problem they solve.”**

This project helped me *feel* Dependency Injection instead of memorizing it.

---

