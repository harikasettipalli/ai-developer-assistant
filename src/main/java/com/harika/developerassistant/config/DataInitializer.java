package com.harika.developerassistant.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.harika.developerassistant.entity.Question;
import com.harika.developerassistant.repository.QuestionRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final QuestionRepository repository;

    public DataInitializer(QuestionRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {

        add("Core Java", "What is Java?",
                "Java is a high-level, object-oriented programming language.");

        add("Core Java", "What are the main features of Java?",
                "Java is platform independent, object-oriented, secure, robust and supports multithreading.");

        add("Core Java", "What is JVM?",
                "JVM stands for Java Virtual Machine. It executes Java bytecode.");

        add("Core Java", "What is JDK?",
                "JDK stands for Java Development Kit. It contains tools required to develop Java applications.");

        add("Core Java", "What is JRE?",
                "JRE stands for Java Runtime Environment. It provides the environment to run Java programs.");

        add("Core Java", "Why is Java platform independent?",
                "Java source code is compiled into bytecode, which can run on any compatible JVM.");

        add("Core Java", "What are primitive data types in Java?",
                "byte, short, int, long, float, double, char and boolean.");

        add("Core Java", "What is type casting?",
                "Type casting converts a value from one data type to another.");

        add("Core Java", "What is a variable?",
                "A variable is a named memory location used to store data.");

        add("Core Java", "What is the difference between == and equals()?",
                "== compares primitive values or object references. equals() can compare object contents.");

        add("OOP", "What is OOP?",
                "Object-Oriented Programming organizes programs using classes and objects.");

        add("OOP", "What are the four pillars of OOP?",
                "Encapsulation, Inheritance, Polymorphism and Abstraction.");

        add("OOP", "What is a class?",
                "A class is a blueprint used to create objects.");

        add("OOP", "What is an object?",
                "An object is an instance of a class.");

        add("OOP", "What is inheritance?",
                "Inheritance allows one class to acquire properties and methods of another class.");

        add("OOP", "What is polymorphism?",
                "Polymorphism means one interface or method name can represent different behaviours.");

        add("OOP", "What is method overloading?",
                "Method overloading means defining multiple methods with the same name but different parameter lists.");

        add("OOP", "What is method overriding?",
                "Method overriding means a subclass provides its own implementation of an inherited method.");

        add("OOP", "What is encapsulation?",
                "Encapsulation combines data and methods in a class and controls access using access modifiers.");

        add("OOP", "What is abstraction?",
                "Abstraction hides implementation details and exposes essential functionality.");

        add("OOP", "What is a constructor?",
                "A constructor initializes an object when it is created.");

        add("OOP", "Can a constructor be overloaded?",
                "Yes. A class can have multiple constructors with different parameter lists.");

        add("OOP", "What is the use of this keyword?",
                "this refers to the current object.");

        add("OOP", "What is the use of super keyword?",
                "super refers to the immediate parent class object and its members.");

        add("OOP", "What is an interface?",
                "An interface defines a contract that implementing classes must fulfil.");

        add("OOP", "What is an abstract class?",
                "An abstract class cannot be instantiated directly and can contain abstract and concrete methods.");

        add("Strings", "What is a String in Java?",
                "String is an object representing a sequence of characters.");

        add("Strings", "Why are Strings immutable?",
                "A String cannot be changed after creation. This supports security, caching and thread safety.");

        add("Strings", "Difference between String and StringBuilder?",
                "String is immutable, while StringBuilder is mutable.");

        add("Strings", "Difference between StringBuilder and StringBuffer?",
                "StringBuilder is generally faster but not synchronized. StringBuffer is synchronized.");

        add("Strings", "What is the String pool?",
                "The String pool is a special area used to reuse string literals.");

        add("Strings", "What does substring() do?",
                "substring() returns a portion of a string.");

        add("Arrays", "What is an array?",
                "An array stores a fixed number of elements of the same data type.");

        add("Arrays", "How do you find the length of an array?",
                "Use the array.length property.");

        add("Arrays", "What is a multidimensional array?",
                "It is an array containing other arrays, commonly used for matrix-like data.");

        add("Arrays", "What is the default value of an int array element?",
                "The default value is 0.");

        add("Collections", "What is the Collections Framework?",
                "It is a set of interfaces and classes for storing and manipulating groups of objects.");

        add("Collections", "Difference between List and Set?",
                "List allows duplicates and maintains positional order. Set does not allow duplicate elements.");

        add("Collections", "What is ArrayList?",
                "ArrayList is a resizable array implementation of the List interface.");

        add("Collections", "What is LinkedList?",
                "LinkedList is a doubly linked list implementation of List and Deque.");

        add("Collections", "Difference between ArrayList and LinkedList?",
                "ArrayList provides fast indexed access. LinkedList supports efficient insertion and removal through an iterator at a known position.");

        add("Collections", "What is HashSet?",
                "HashSet stores unique elements using hashing.");

        add("Collections", "What is HashMap?",
                "HashMap stores key-value pairs and does not guarantee iteration order.");

        add("Collections", "Can HashMap contain null keys?",
                "Yes. HashMap allows one null key and multiple null values.");

        add("Collections", "Difference between HashMap and Hashtable?",
                "HashMap is not synchronized and permits a null key. Hashtable is synchronized and does not permit null keys or values.");

        add("Collections", "What is an Iterator?",
                "Iterator is used to traverse elements in a collection.");

        add("Collections", "Difference between Comparable and Comparator?",
                "Comparable defines natural ordering in a class. Comparator defines external or custom ordering.");

        add("Exception Handling", "What is an exception?",
                "An exception is an event that disrupts the normal flow of program execution.");

        add("Exception Handling", "What is exception handling?",
                "Exception handling manages runtime problems using try, catch, finally, throw and throws.");

        add("Exception Handling", "Difference between checked and unchecked exceptions?",
                "Checked exceptions are checked at compile time. Unchecked exceptions occur at runtime.");

        add("Exception Handling", "What is finally?",
                "The finally block normally executes after try and catch, whether an exception occurs or not.");

        add("Exception Handling", "Difference between throw and throws?",
                "throw explicitly throws an exception. throws declares possible exceptions in a method signature.");

        add("Exception Handling", "Can we have multiple catch blocks?",
                "Yes. Multiple catch blocks can handle different exception types.");

        add("Multithreading", "What is a thread?",
                "A thread is a lightweight unit of execution within a process.");

        add("Multithreading", "What is multithreading?",
                "Multithreading allows multiple threads to execute concurrently within a program.");

        add("Multithreading", "How can we create a thread in Java?",
                "We can extend the Thread class or implement the Runnable interface.");

        add("Multithreading", "What is synchronization?",
                "Synchronization controls access to shared resources by multiple threads.");

        add("Multithreading", "What is deadlock?",
                "Deadlock occurs when threads wait indefinitely for resources held by each other.");

        add("Multithreading", "Difference between sleep() and wait()?",
                "sleep() pauses a thread without releasing its monitors. wait() releases the object's monitor while waiting.");

        add("Java 8", "What are the important features introduced in Java 8?",
                "Lambda expressions, Stream API, functional interfaces, default methods and the Date and Time API.");

        add("Java 8", "What is a lambda expression?",
                "A lambda expression is a concise way to represent an implementation of a functional interface.");

        add("Java 8", "What is a functional interface?",
                "An interface with exactly one abstract method.");

        add("Java 8", "What is Stream API?",
                "Stream API processes collections of data using operations such as filter, map and reduce.");

        add("Java 8", "Difference between map() and filter()?",
                "map() transforms elements. filter() selects elements based on a condition.");

        add("Java 8", "What is Optional?",
                "Optional is a container that may or may not contain a non-null value.");

        add("JVM", "What is garbage collection?",
                "Garbage collection automatically reclaims memory occupied by objects that are no longer reachable.");

        add("JVM", "Difference between stack and heap memory?",
                "Stack stores method frames and local variables. Heap stores objects and arrays.");

        add("JVM", "What is class loading?",
                "Class loading is the process of loading class definitions into the JVM.");

        add("JDBC", "What is JDBC?",
                "JDBC stands for Java Database Connectivity. It allows Java programs to interact with databases.");

        add("JDBC", "What are the main steps in JDBC?",
                "Obtain a connection, create a statement, execute SQL, process results and close resources.");

        add("JDBC", "Difference between Statement and PreparedStatement?",
                "PreparedStatement supports parameterized SQL and helps prevent SQL injection.");

        add("JDBC", "What is ResultSet?",
                "ResultSet represents data returned by a SQL query.");

        add("JDBC", "What is DriverManager?",
                "DriverManager manages JDBC drivers and helps establish database connections.");
        
     // ADVANCED COLLECTIONS

        add("Collections", "How does HashMap work internally?",
                "HashMap uses hashing to store key-value pairs in buckets. It uses hashCode() to identify a bucket and equals() to compare keys.");

        add("Collections", "What happens when two HashMap keys have the same hash code?",
                "A hash collision occurs. HashMap handles collisions using a linked structure and may use a balanced tree for heavily populated buckets.");

        add("Collections", "What is ConcurrentHashMap?",
                "ConcurrentHashMap is a thread-safe map designed for concurrent access by multiple threads.");

        add("Collections", "Difference between HashSet and TreeSet?",
                "HashSet does not guarantee sorted order. TreeSet stores unique elements in sorted order.");

        add("Collections", "What is the difference between fail-fast and fail-safe iterators?",
                "Fail-fast iterators may throw ConcurrentModificationException when a collection is structurally modified during iteration. Some concurrent collections provide weakly consistent iterators.");

        add("Collections", "What is the difference between Collection and Collections?",
                "Collection is an interface. Collections is a utility class containing static methods for working with collections.");

        add("Collections", "What is PriorityQueue?",
                "PriorityQueue is a queue that orders elements according to their natural ordering or a supplied Comparator.");

        add("Collections", "What is the difference between Queue and Deque?",
                "Queue generally supports insertion at the rear and removal from the front. Deque supports insertion and removal at both ends.");

        // ADVANCED EXCEPTION HANDLING

        add("Exception Handling", "What is a custom exception?",
                "A custom exception is a user-defined exception created by extending Exception or RuntimeException.");

        add("Exception Handling", "What is try-with-resources?",
                "Try-with-resources automatically closes resources that implement AutoCloseable.");

        add("Exception Handling", "Can finally block be skipped?",
                "Yes. For example, if the JVM exits using System.exit() or the process terminates unexpectedly.");

        add("Exception Handling", "What is the exception hierarchy in Java?",
                "Throwable is the superclass of Exception and Error. RuntimeException is a subclass of Exception.");

        // MULTITHREADING ADVANCED

        add("Multithreading", "What is the Runnable interface?",
                "Runnable represents a task that can be executed by a thread. It contains the run() method.");

        add("Multithreading", "What is the Callable interface?",
                "Callable represents a task that can return a result and throw checked exceptions.");

        add("Multithreading", "What is ExecutorService?",
                "ExecutorService manages thread execution using a thread pool and provides methods to submit and manage tasks.");

        add("Multithreading", "What is a thread pool?",
                "A thread pool maintains reusable worker threads to execute multiple tasks efficiently.");

        add("Multithreading", "What is the volatile keyword?",
                "volatile ensures visibility of updates to a variable across threads. It does not make compound operations atomic.");

        add("Multithreading", "What is the synchronized keyword?",
                "synchronized provides mutual exclusion and memory visibility when accessing shared resources.");

        add("Multithreading", "What is the difference between notify() and notifyAll()?",
                "notify() wakes one waiting thread. notifyAll() wakes all threads waiting on the object's monitor.");

        add("Multithreading", "What is thread communication?",
                "Thread communication allows threads to coordinate using methods such as wait(), notify() and notifyAll().");

        // JAVA 8 AND STREAM API

        add("Java 8", "What is a method reference?",
                "A method reference is a shorthand way to refer to an existing method using the :: operator.");

        add("Java 8", "What is the Predicate functional interface?",
                "Predicate represents a condition and provides the test() method that returns a boolean.");

        add("Java 8", "What is the Function functional interface?",
                "Function represents an operation that accepts one input and produces one output.");

        add("Java 8", "What is the Consumer functional interface?",
                "Consumer accepts an input and performs an operation without returning a result.");

        add("Java 8", "What is the Supplier functional interface?",
                "Supplier provides a result without accepting an input.");

        add("Java 8", "What is the difference between findFirst() and findAny()?",
                "findFirst() returns the first element according to encounter order. findAny() may return any element.");

        add("Java 8", "What is the difference between intermediate and terminal stream operations?",
                "Intermediate operations return another stream and are lazy. Terminal operations produce a result or side effect.");

        add("Java 8", "What is reduce() in Stream API?",
                "reduce() combines stream elements into a single result.");

        add("Java 8", "What is the difference between sequential and parallel streams?",
                "Sequential streams process elements in a single pipeline. Parallel streams can process elements concurrently.");

        add("Java 8", "What is the Date and Time API?",
                "The java.time package provides modern date and time classes such as LocalDate, LocalTime and LocalDateTime.");

        // JVM AND MEMORY

        add("JVM", "What are the main memory areas in JVM?",
                "Important JVM runtime memory areas include heap, Java stacks, method area, program counter registers and native method stacks.");

        add("JVM", "What is a memory leak in Java?",
                "A memory leak occurs when objects that are no longer needed remain reachable and cannot be garbage collected.");

        add("JVM", "What is the difference between StackOverflowError and OutOfMemoryError?",
                "StackOverflowError commonly occurs due to excessive method recursion. OutOfMemoryError occurs when the JVM cannot allocate required memory.");

        add("JVM", "What is JIT compiler?",
                "The Just-In-Time compiler improves performance by compiling frequently executed bytecode into native machine code.");

        add("JVM", "What is bytecode?",
                "Bytecode is the intermediate code generated by the Java compiler and executed by the JVM.");

        // JDBC ADVANCED

        add("JDBC", "What is transaction management in JDBC?",
                "Transaction management groups database operations using commit() and rollback().");

        add("JDBC", "What is auto-commit in JDBC?",
                "Auto-commit automatically commits each SQL statement. It can be disabled using setAutoCommit(false).");

        add("JDBC", "What is SQL injection?",
                "SQL injection is an attack where malicious input changes the intended SQL query. PreparedStatement helps prevent it.");

        // JAVA CODING INTERVIEW QUESTIONS

        add("Java Coding", "How do you reverse a string in Java?",
                "One approach is to use StringBuilder and its reverse() method. Another approach is to traverse the string from the last character to the first.");

        add("Java Coding", "How do you check whether a string is a palindrome?",
                "Compare characters from both ends moving toward the centre. If all corresponding characters match, it is a palindrome.");

        add("Java Coding", "How do you find the factorial of a number?",
                "Initialize the result to 1 and multiply it by every integer from 1 through the given number.");

        add("Java Coding", "How do you check whether a number is prime?",
                "Check whether any integer from 2 through the square root of the number divides it evenly.");

        add("Java Coding", "How do you print the Fibonacci series?",
                "Start with 0 and 1. Repeatedly calculate the next number by adding the previous two numbers.");

        add("Java Coding", "How do you find the largest element in an array?",
                "Initialize the largest value with the first element and compare every remaining element with it.");

        add("Java Coding", "How do you find the second largest distinct element in an array?",
                "Track the largest and second-largest distinct values while traversing the array.");

        add("Java Coding", "How do you remove duplicates from an array?",
                "One approach is to insert elements into a Set, which stores only unique values.");

        add("Java Coding", "How do you count vowels in a string?",
                "Traverse each character and increment a counter when it is a, e, i, o or u.");

        add("Java Coding", "How do you check whether two strings are anagrams?",
                "Compare character frequencies in both strings. They are anagrams if all character counts match.");

        add("Java Coding", "How do you find duplicate elements in an array?",
                "Use a HashSet to track visited elements. An element already present is a duplicate.");

        add("Java Coding", "How do you swap two numbers without a third variable?",
                "One arithmetic approach uses addition and subtraction, although it can overflow. A temporary variable is usually clearer and safer.");

        add("Java Coding", "How do you sort an array in Java?",
                "Use Arrays.sort(array) to sort an array in ascending order.");

        add("Java Coding", "How do you find the sum of array elements?",
                "Initialize sum to zero and add every array element using a loop.");

        add("Java Coding", "How do you find the missing number in an array containing numbers from 1 to n?",
                "Calculate n * (n + 1) / 2 and subtract the sum of the array elements, provided there is exactly one missing number and no duplicates.");

        add("Java Coding", "How do you reverse an integer?",
                "Extract digits using remainder by 10 and build the reversed number. Check for integer overflow.");

        add("Java Coding", "How do you find the frequency of each character in a string?",
                "Use a HashMap<Character, Integer> and increment the count for each character.");

        add("Java Coding", "How do you find common elements between two arrays?",
                "Store elements of one array in a Set and check which elements of the second array are present.");

        add("Java Coding", "How do you find the maximum and minimum elements in an array?",
                "Initialize both values with the first element and update them while traversing the array.");

        add("Java Coding", "How do you check whether a number is an Armstrong number?",
                "Calculate the sum of each digit raised to the number of digits and compare it with the original number.");
        

     // SQL INTERVIEW QUESTIONS

        add("SQL", "What is SQL?",
                "SQL stands for Structured Query Language. It is used to manage relational databases.");

        add("SQL", "What are the different types of SQL commands?",
                "DDL, DML, DQL, DCL and TCL.");

        add("SQL", "What is a primary key?",
                "A primary key uniquely identifies each record in a table. It cannot contain NULL values.");

        add("SQL", "What is a foreign key?",
                "A foreign key creates a relationship between tables by referencing a key in another table.");

        add("SQL", "What is a unique key?",
                "A unique constraint ensures that values in a column or combination of columns are unique.");

        add("SQL", "Difference between DELETE, TRUNCATE and DROP?",
                "DELETE removes selected rows, TRUNCATE removes all rows, and DROP removes the table itself.");

        add("SQL", "What is the WHERE clause?",
                "WHERE filters records based on a specified condition.");

        add("SQL", "What is GROUP BY?",
                "GROUP BY groups rows with matching values, commonly for aggregate calculations.");

        add("SQL", "What is HAVING?",
                "HAVING filters groups after GROUP BY.");

        add("SQL", "Difference between WHERE and HAVING?",
                "WHERE filters rows before grouping. HAVING filters groups after grouping.");

        add("SQL", "What are SQL joins?",
                "Joins combine rows from two or more tables based on a related column.");

        add("SQL", "What are the types of joins?",
                "INNER JOIN, LEFT JOIN, RIGHT JOIN and CROSS JOIN. Some databases also support FULL OUTER JOIN.");

        add("SQL", "What is normalization?",
                "Normalization organizes database tables to reduce redundancy and improve data integrity.");

        add("SQL", "What is denormalization?",
                "Denormalization introduces some redundancy to improve read performance in certain situations.");

        add("SQL", "What is a subquery?",
                "A subquery is a query nested inside another SQL query.");

        add("SQL", "What is an index?",
                "An index helps the database retrieve records more efficiently, with additional storage and write costs.");

        add("SQL", "What is a view?",
                "A view is a virtual table based on the result of a SQL query.");

        add("SQL", "What is a stored procedure?",
                "A stored procedure is a named set of SQL statements stored in the database.");

        add("SQL", "What is a transaction?",
                "A transaction is a group of database operations treated as a logical unit of work.");

        add("SQL", "What are ACID properties?",
                "Atomicity, Consistency, Isolation and Durability.");

        add("SQL", "What is the difference between UNION and UNION ALL?",
                "UNION removes duplicate rows, while UNION ALL retains duplicates.");

        add("SQL", "What is the difference between COUNT(*) and COUNT(column)?",
                "COUNT(*) counts rows. COUNT(column) counts non-NULL values in that column.");

        add("SQL", "What is a self join?",
                "A self join joins a table with itself.");

        add("SQL", "What is the difference between CHAR and VARCHAR?",
                "CHAR stores fixed-length character data, while VARCHAR stores variable-length character data.");

        add("SQL", "What is a composite key?",
                "A composite key consists of two or more columns that together uniquely identify a row.");

        // SPRING FRAMEWORK

        add("Spring", "What is the Spring Framework?",
                "Spring is a Java framework used to develop enterprise applications.");

        add("Spring", "What is IoC?",
                "Inversion of Control means the framework manages object creation and dependencies.");

        add("Spring", "What is Dependency Injection?",
                "Dependency Injection supplies the required objects to a class instead of making the class create them.");

        add("Spring", "What is a Spring Bean?",
                "A Spring Bean is an object managed by the Spring IoC container.");

        add("Spring", "What is ApplicationContext?",
                "ApplicationContext is a central Spring container that manages beans and provides additional application services.");

        add("Spring", "What is the difference between @Component and @Service?",
                "@Component marks a Spring-managed component. @Service is a specialization commonly used for service-layer classes.");

        add("Spring", "What is @Repository?",
                "@Repository marks persistence-layer components and supports exception translation.");

        add("Spring", "What is @Controller?",
                "@Controller marks a Spring MVC controller that commonly returns view names.");

        add("Spring", "What is @RestController?",
                "@RestController combines @Controller and @ResponseBody for response-body based endpoints.");

        add("Spring", "What is @Autowired?",
                "@Autowired asks Spring to inject a matching dependency. Constructor injection is generally preferred.");

        add("Spring", "What is @RequestMapping?",
                "@RequestMapping maps web requests to controller classes or methods.");

        add("Spring", "What is @GetMapping?",
                "@GetMapping maps HTTP GET requests to a controller method.");

        add("Spring", "What is @PostMapping?",
                "@PostMapping maps HTTP POST requests to a controller method.");

        add("Spring", "What is @PutMapping?",
                "@PutMapping maps HTTP PUT requests, commonly used for resource updates.");

        add("Spring", "What is @DeleteMapping?",
                "@DeleteMapping maps HTTP DELETE requests.");

        add("Spring", "What is Spring MVC?",
                "Spring MVC is a web framework based on the Model-View-Controller design pattern.");

        add("Spring", "What is Spring Boot?",
                "Spring Boot simplifies Spring application development through auto-configuration and convenient starter dependencies.");

        add("Spring", "What is auto-configuration?",
                "Auto-configuration configures Spring beans based on available dependencies and application settings.");

        add("Spring", "What is application.properties?",
                "It is a configuration file used to define application settings such as database connection and server port.");

        add("Spring", "What is Spring Data JPA?",
                "Spring Data JPA simplifies database access by providing repository abstractions over JPA.");

        add("Spring", "What is the difference between @PathVariable and @RequestParam?",
                "@PathVariable extracts a value from the URL path. @RequestParam extracts a query parameter.");

        add("Spring", "What is @RequestBody?",
                "@RequestBody maps the HTTP request body to a Java object.");

        add("Spring", "What is @ResponseBody?",
                "@ResponseBody writes a method return value directly to the HTTP response body.");

        add("Spring", "What is constructor injection?",
                "Constructor injection provides dependencies through a class constructor.");

        // HIBERNATE AND JPA

        add("Hibernate", "What is Hibernate?",
                "Hibernate is an ORM framework that maps Java objects to relational database tables.");

        add("Hibernate", "What is ORM?",
                "Object Relational Mapping connects object-oriented application models with relational database structures.");

        add("Hibernate", "What is JPA?",
                "Java Persistence API is a specification for object-relational persistence in Java.");

        add("Hibernate", "Difference between Hibernate and JPA?",
                "JPA is a persistence specification. Hibernate is an ORM framework that implements JPA.");

        add("Hibernate", "What is @Entity?",
                "@Entity marks a Java class as a persistent entity.");

        add("Hibernate", "What is @Id?",
                "@Id identifies the primary key field of an entity.");

        add("Hibernate", "What is @GeneratedValue?",
                "@GeneratedValue specifies how primary key values are generated.");

        add("Hibernate", "What is SessionFactory?",
                "SessionFactory is a Hibernate object used to create Session instances.");

        add("Hibernate", "What is an EntityManager?",
                "EntityManager manages entity lifecycle operations in JPA.");

        add("Hibernate", "What is lazy loading?",
                "Lazy loading delays fetching related data until it is accessed.");

        add("Hibernate", "What is eager loading?",
                "Eager loading fetches associated data as part of the initial loading operation.");

        add("Hibernate", "What is the first-level cache?",
                "The first-level cache is associated with a Hibernate Session or JPA persistence context.");

        add("Hibernate", "What is the second-level cache?",
                "The second-level cache can be shared across sessions when configured.");

        add("Hibernate", "What is the difference between save and update?",
                "Hibernate Session save() makes a new object persistent. update() associates an existing detached object with a session. Modern applications commonly use persist() and merge().");

        add("Hibernate", "What is a one-to-one relationship?",
                "A one-to-one relationship associates one record in a table with one record in another table.");

        add("Hibernate", "What is a one-to-many relationship?",
                "A one-to-many relationship associates one parent record with multiple child records.");

        add("Hibernate", "What is many-to-many mapping?",
                "Many-to-many mapping associates multiple records from one entity with multiple records from another entity.");

        add("Hibernate", "What is HQL?",
                "Hibernate Query Language queries entities and their properties rather than database tables directly.");

        add("Hibernate", "What is the N+1 query problem?",
                "It occurs when one query loads a group of entities and additional queries fetch related data for each entity.");

        // REST API

        add("REST API", "What is REST?",
                "REST is an architectural style for designing network-based services.");

        add("REST API", "What is an API?",
                "An API defines how different software systems communicate with each other.");

        add("REST API", "What is a RESTful API?",
                "A RESTful API follows REST architectural principles and commonly exchanges resources using HTTP.");

        add("REST API", "What are HTTP methods?",
                "Common HTTP methods include GET, POST, PUT, PATCH and DELETE.");

        add("REST API", "What is HTTP status code 200?",
                "200 OK indicates that the request succeeded.");

        add("REST API", "What is HTTP status code 201?",
                "201 Created indicates that a request successfully created a resource.");

        add("REST API", "What is HTTP status code 400?",
                "400 Bad Request indicates that the server cannot process the request because of a client-side problem.");

        add("REST API", "What is HTTP status code 401?",
                "401 Unauthorized indicates that valid authentication credentials are missing or invalid.");

        add("REST API", "What is HTTP status code 404?",
                "404 Not Found indicates that the requested resource could not be found.");

        add("REST API", "What is HTTP status code 500?",
                "500 Internal Server Error indicates an unexpected server-side failure.");

        add("REST API", "Difference between PUT and PATCH?",
                "PUT generally replaces a resource representation. PATCH applies partial modifications.");

        add("REST API", "What is JSON?",
                "JSON stands for JavaScript Object Notation. It is a lightweight data-interchange format.");

        add("REST API", "What is Postman?",
                "Postman is a tool used to send API requests and inspect responses.");

        add("REST API", "What is statelessness in REST?",
                "Each request contains the information needed to process it. The server does not rely on stored client session state.");

        add("REST API", "What is API testing?",
                "API testing checks endpoints, request data, response data, status codes and error handling.");
        
        System.out.println("Java question bank initialization completed.");
    }

    private void add(String topic, String question, String answer) {

        boolean exists = repository.findAll().stream()
                .anyMatch(q -> q.getTopic().equalsIgnoreCase(topic)
                        && q.getQuestion().equalsIgnoreCase(question));

        if (!exists) {
            repository.save(new Question(topic, question, answer));
        }
    }
}