package com.harika.developerassistant.service;

import org.springframework.stereotype.Service;

@Service
public class AiAssistantService {

    public String generateAnswer(String topic, String question) {

        String selectedTopic = topic == null ? "" : topic.trim().toLowerCase();
        String userQuestion = question == null ? "" : question.trim().toLowerCase();

        String explanation;

        // Identify the actual question first
        if (userQuestion.contains("inheritance")) {

            explanation =
                "Inheritance is an Object-Oriented Programming concept " +
                "in which one class acquires the properties and methods " +
                "of another class.\n\n" +
                "The existing class is called the parent or superclass. " +
                "The new class is called the child or subclass.\n\n" +
                "In Java, inheritance is implemented using the extends keyword.\n\n" +
                "Example:\n" +
                "class Animal {\n" +
                "    void eat() {\n" +
                "        System.out.println(\"Eating\");\n" +
                "    }\n" +
                "}\n\n" +
                "class Dog extends Animal {\n" +
                "    void bark() {\n" +
                "        System.out.println(\"Barking\");\n" +
                "    }\n" +
                "}\n\n" +
                "Here, Dog inherits the eat() method from Animal.\n\n" +
                "Types of inheritance: Single, Multilevel and Hierarchical. " +
                "Java does not support multiple inheritance through classes.";

        } else if (userQuestion.contains("polymorphism")) {

            explanation =
                "Polymorphism means one name having many forms. " +
                "It allows the same method name or interface to behave " +
                "differently in different situations.\n\n" +
                "Java supports two main types:\n" +
                "1. Compile-time polymorphism – Method overloading.\n" +
                "2. Runtime polymorphism – Method overriding.\n\n" +
                "Example:\n" +
                "class Calculator {\n" +
                "    int add(int a, int b) {\n" +
                "        return a + b;\n" +
                "    }\n\n" +
                "    int add(int a, int b, int c) {\n" +
                "        return a + b + c;\n" +
                "    }\n" +
                "}\n\n" +
                "Here, the add() method is overloaded with different parameters.";

        } else if (userQuestion.contains("encapsulation")) {

            explanation =
                "Encapsulation is the process of wrapping data and methods " +
                "together into a single unit called a class.\n\n" +
                "It protects data by restricting direct access to class fields.\n\n" +
                "In Java, encapsulation is commonly achieved using private " +
                "variables and public getter and setter methods.\n\n" +
                "Example:\n" +
                "class Student {\n" +
                "    private int age;\n\n" +
                "    public void setAge(int age) {\n" +
                "        this.age = age;\n" +
                "    }\n\n" +
                "    public int getAge() {\n" +
                "        return age;\n" +
                "    }\n" +
                "}";

        } else if (userQuestion.contains("abstraction")) {

            explanation =
                "Abstraction means hiding implementation details and " +
                "showing only essential features to the user.\n\n" +
                "Java achieves abstraction using abstract classes and interfaces.\n\n" +
                "Example:\n" +
                "abstract class Vehicle {\n" +
                "    abstract void start();\n" +
                "}\n\n" +
                "class Car extends Vehicle {\n" +
                "    void start() {\n" +
                "        System.out.println(\"Car starts\");\n" +
                "    }\n" +
                "}\n\n" +
                "The user knows that the vehicle can start without needing " +
                "to know every internal implementation detail.";

        } else if (userQuestion.contains("constructor")) {

            explanation =
                "A constructor is a special member of a Java class " +
                "used to initialize objects.\n\n" +
                "It has the same name as the class and does not have a return type.\n\n" +
                "Types include:\n" +
                "1. Default constructor.\n" +
                "2. No-argument constructor.\n" +
                "3. Parameterized constructor.\n\n" +
                "Example:\n" +
                "class Student {\n" +
                "    Student() {\n" +
                "        System.out.println(\"Object created\");\n" +
                "    }\n" +
                "}";

        } else if (userQuestion.contains("exception")) {

            explanation =
                "Exception handling is a mechanism used to handle runtime " +
                "errors so that the normal flow of a program can continue.\n\n" +
                "Java provides try, catch, finally, throw and throws.\n\n" +
                "Example:\n" +
                "try {\n" +
                "    int result = 10 / 0;\n" +
                "} catch (ArithmeticException e) {\n" +
                "    System.out.println(\"Cannot divide by zero\");\n" +
                "}\n\n" +
                "The catch block handles the ArithmeticException.";

        } else if (userQuestion.contains("collection")) {

            explanation =
                "The Java Collections Framework provides classes and " +
                "interfaces to store and manipulate groups of objects.\n\n" +
                "Important interfaces include List, Set, Queue and Map.\n\n" +
                "Examples:\n" +
                "ArrayList – resizable array.\n" +
                "LinkedList – linked-list implementation.\n" +
                "HashSet – stores unique elements.\n" +
                "HashMap – stores key-value pairs.";

        } else if (userQuestion.contains("thread") ||
                   userQuestion.contains("multithreading")) {

            explanation =
                "Multithreading is the process of executing multiple " +
                "threads concurrently within a program.\n\n" +
                "A thread is a lightweight unit of execution.\n\n" +
                "Java supports multithreading using the Thread class " +
                "and Runnable interface.\n\n" +
                "It helps improve responsiveness and resource utilization.";

        } else if (userQuestion.contains("join")) {

            explanation =
                "A JOIN in SQL is used to combine rows from two or more " +
                "tables based on a related column.\n\n" +
                "Main types include INNER JOIN, LEFT JOIN, RIGHT JOIN " +
                "and FULL OUTER JOIN.";

        } else if (userQuestion.contains("select")) {

            explanation =
                "SELECT is an SQL command used to retrieve data from a table.\n\n" +
                "Syntax:\n" +
                "SELECT column_name FROM table_name;\n\n" +
                "To retrieve all columns, use:\n" +
                "SELECT * FROM table_name;";

        } else if (userQuestion.contains("primary key")) {

            explanation =
                "A primary key is a column or combination of columns " +
                "that uniquely identifies each row in a database table.\n\n" +
                "It does not allow duplicate or NULL values.";

        } else if (userQuestion.contains("dependency injection") ||
                   userQuestion.contains("inversion of control")) {

            explanation =
                "Dependency Injection is a design technique in which " +
                "an object's dependencies are provided from outside " +
                "rather than created by the object itself.\n\n" +
                "In Spring, the IoC container manages objects called beans " +
                "and provides their dependencies.";

        } else if (selectedTopic.equals("java")) {

            explanation =
                "Java is an object-oriented, class-based programming language.\n\n" +
                "It is platform-independent because Java code is compiled " +
                "into bytecode, which runs on the Java Virtual Machine (JVM).\n\n" +
                "Important concepts include OOP, data types, control statements, " +
                "collections, exception handling and multithreading.";

        } else if (selectedTopic.equals("sql")) {

            explanation =
                "SQL stands for Structured Query Language. " +
                "It is used to store, retrieve and manage data in relational databases.\n\n" +
                "Important concepts include SELECT, INSERT, UPDATE, DELETE, " +
                "joins, keys, constraints and indexes.";

        } else if (selectedTopic.equals("oop")) {

            explanation =
                "OOP stands for Object-Oriented Programming. " +
                "It organizes programs using classes and objects.\n\n" +
                "Its four main principles are encapsulation, inheritance, " +
                "polymorphism and abstraction.";

        } else if (selectedTopic.equals("spring")) {

            explanation =
                "Spring is a Java framework used to develop enterprise applications.\n\n" +
                "Important concepts include Inversion of Control, " +
                "Dependency Injection, Spring Beans, Spring MVC and REST APIs.";

        } else {

            explanation =
                "The selected topic is " + topic + ".\n\n" +
                "Your question is: " + question + "\n\n" +
                "Try studying its definition, key concepts, working process, " +
                "syntax and a practical example.";

        }

        return "Topic: " + topic +
                "\nYour question: " + question +
                "\n\nExplanation:\n" + explanation +
                "\n\nInterview tip: Explain the definition clearly, " +
                "describe how it works and give one practical example.";
    }
}