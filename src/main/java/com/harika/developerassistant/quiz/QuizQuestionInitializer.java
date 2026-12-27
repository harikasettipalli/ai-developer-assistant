package com.harika.developerassistant.quiz;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class QuizQuestionInitializer implements CommandLineRunner {

    private final QuizQuestionRepository repository;

    public QuizQuestionInitializer(QuizQuestionRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {

        // JAVA - EASY
        add("Java", "Easy", "Which keyword is used to create a class?",
                "class", "new", "void", "static", "A", "The class keyword declares a class.");

        add("Java", "Easy", "Which method is the entry point of a Java application?",
                "start()", "main()", "run()", "init()", "B", "The main method starts a Java application.");

        add("Java", "Easy", "Which data type stores true or false?",
                "int", "char", "boolean", "float", "C", "Boolean stores true or false.");

        add("Java", "Easy", "Which operator compares two values for equality?",
                "=", "==", "!=", "++", "B", "The == operator compares primitive values.");

        add("Java", "Easy", "Which keyword creates an object?",
                "class", "this", "new", "super", "C", "The new keyword creates an object.");

        // JAVA - MEDIUM
        add("Java", "Medium", "Which collection does not allow duplicate elements?",
                "ArrayList", "LinkedList", "HashSet", "Vector", "C", "HashSet stores unique elements.");

        add("Java", "Medium", "Which concept allows one method name with different parameters?",
                "Overriding", "Overloading", "Inheritance", "Encapsulation", "B", "Method overloading uses different parameter lists.");

        add("Java", "Medium", "Which exception is unchecked?",
                "IOException", "SQLException", "NullPointerException", "ClassNotFoundException",
                "C", "NullPointerException is a RuntimeException.");

        add("Java", "Medium", "Which interface is the parent of List and Set?",
                "Collection", "Map", "Iterator", "Comparable", "A", "List and Set extend Collection.");

        add("Java", "Medium", "Which keyword prevents method overriding?",
                "static", "final", "abstract", "volatile", "B", "A final method cannot be overridden.");

        // JAVA - HARD
        add("Java", "Hard", "What is the output of System.out.println(10 + 20 + \"Java\")?",
                "Java1020", "1020Java", "30Java", "Java30", "C",
                "Addition happens before string concatenation.");

        add("Java", "Hard", "Which statement about HashMap is correct?",
                "It allows duplicate keys", "It allows one null key",
                "It maintains sorted order", "It is synchronized by default", "B",
                "HashMap allows one null key.");

        add("Java", "Hard", "Which memory area stores objects created using new?",
                "Stack", "Heap", "PC Register", "Method arguments", "B",
                "Objects are allocated in heap memory.");

        add("Java", "Hard", "What does the volatile keyword guarantee?",
                "Atomicity", "Visibility of updates", "Deadlock prevention", "Object immutability", "B",
                "Volatile provides visibility of changes between threads.");

        add("Java", "Hard", "Which functional interface accepts one argument and returns a result?",
                "Consumer", "Supplier", "Function", "Runnable", "C",
                "Function accepts an input and produces an output.");

        // OOP - EASY
        add("OOP", "Easy", "Which OOP concept hides internal implementation?",
                "Inheritance", "Encapsulation", "Polymorphism", "Compilation", "B",
                "Encapsulation protects data using controlled access.");

        add("OOP", "Easy", "Which concept represents acquiring properties from another class?",
                "Abstraction", "Inheritance", "Overloading", "Casting", "B",
                "Inheritance allows a class to acquire features from another class.");

        add("OOP", "Easy", "Which keyword is used for inheritance in Java?",
                "implements", "extends", "inherits", "super", "B",
                "The extends keyword is used for class inheritance.");

        add("OOP", "Easy", "Which concept means one interface with many implementations?",
                "Polymorphism", "Encapsulation", "Compilation", "Association", "A",
                "Polymorphism means many forms.");

        add("OOP", "Easy", "Can an abstract class be instantiated directly?",
                "Yes", "No", "Only once", "Only in main", "B",
                "An abstract class cannot be instantiated directly.");

        // OOP - MEDIUM
        add("OOP", "Medium", "Which feature supports runtime polymorphism?",
                "Method overloading", "Method overriding", "Constructor overloading", "Static methods", "B",
                "Overriding supports runtime method dispatch.");

        add("OOP", "Medium", "Which access modifier provides the widest accessibility?",
                "private", "protected", "default", "public", "D",
                "Public members can be accessed from anywhere.");

        add("OOP", "Medium", "Can a Java class extend multiple classes?",
                "Yes", "No", "Only two", "Only abstract classes", "B",
                "Java does not support multiple class inheritance.");

        add("OOP", "Medium", "Which keyword refers to the current object?",
                "super", "this", "static", "final", "B",
                "this refers to the current object.");

        add("OOP", "Medium", "Which relationship represents an IS-A relationship?",
                "Composition", "Inheritance", "Aggregation", "Dependency", "B",
                "Inheritance represents an IS-A relationship.");

        // OOP - HARD
        add("OOP", "Hard", "What happens when a subclass overrides a static method?",
                "Runtime overriding", "Method hiding", "Compilation error always", "Constructor chaining", "B",
                "Static methods are hidden, not overridden.");

        add("OOP", "Hard", "Which principle recommends depending on abstractions?",
                "Single Responsibility", "Open Closed", "Dependency Inversion", "Interface Segregation", "C",
                "Dependency Inversion recommends depending on abstractions.");

        add("OOP", "Hard", "Which relationship is generally stronger than aggregation?",
                "Association", "Composition", "Dependency", "Inheritance", "B",
                "Composition represents strong ownership.");

        add("OOP", "Hard", "Can a constructor be inherited in Java?",
                "Yes", "No", "Only public constructors", "Only default constructors", "B",
                "Constructors are not inherited.");

        add("OOP", "Hard", "Which principle says a subclass should be usable wherever its parent is expected?",
                "Open Closed", "Liskov Substitution", "Single Responsibility", "Dependency Inversion", "B",
                "This is the Liskov Substitution Principle.");

        // SQL - EASY
        add("SQL", "Easy", "Which SQL command retrieves data?",
                "INSERT", "SELECT", "UPDATE", "DELETE", "B",
                "SELECT retrieves records from a table.");

        add("SQL", "Easy", "Which clause filters rows?",
                "ORDER BY", "GROUP BY", "WHERE", "JOIN", "C",
                "WHERE filters rows.");

        add("SQL", "Easy", "Which command adds a new row?",
                "INSERT", "ALTER", "DROP", "SELECT", "A",
                "INSERT adds records.");

        add("SQL", "Easy", "Which key uniquely identifies each row?",
                "Foreign key", "Primary key", "Duplicate key", "Index only", "B",
                "A primary key uniquely identifies a row.");

        add("SQL", "Easy", "Which function counts rows?",
                "SUM()", "AVG()", "COUNT()", "MAX()", "C",
                "COUNT returns the number of rows.");

        // SQL - MEDIUM
        add("SQL", "Medium", "Which clause filters grouped results?",
                "WHERE", "HAVING", "ORDER BY", "LIMIT", "B",
                "HAVING filters groups after aggregation.");

        add("SQL", "Medium", "Which JOIN returns matching rows from both tables?",
                "LEFT JOIN", "RIGHT JOIN", "INNER JOIN", "CROSS JOIN", "C",
                "INNER JOIN returns matching rows.");

        add("SQL", "Medium", "Which command removes all rows but keeps the table structure?",
                "DROP", "TRUNCATE", "ALTER", "CREATE", "B",
                "TRUNCATE removes table rows.");

        add("SQL", "Medium", "Which normal form removes partial dependencies?",
                "1NF", "2NF", "3NF", "BCNF", "B",
                "Second Normal Form removes partial dependencies.");

        add("SQL", "Medium", "Which operator checks a range of values?",
                "LIKE", "IN", "BETWEEN", "EXISTS", "C",
                "BETWEEN checks an inclusive range.");

        // SQL - HARD
        add("SQL", "Hard", "Which function assigns a unique sequential number to rows?",
                "RANK()", "DENSE_RANK()", "ROW_NUMBER()", "COUNT()", "C",
                "ROW_NUMBER assigns a unique sequential number.");

        add("SQL", "Hard", "Which isolation level prevents dirty reads?",
                "Read Uncommitted", "Read Committed", "None", "All levels allow dirty reads", "B",
                "Read Committed prevents dirty reads.");

        add("SQL", "Hard", "Which clause is used to define a common table expression?",
                "WITH", "HAVING", "UNION", "CASE", "A",
                "WITH defines a common table expression.");

        add("SQL", "Hard", "Which index structure is commonly used by relational databases?",
                "Stack", "Queue", "B-tree", "Linked list", "C",
                "B-tree indexes are commonly used in relational databases.");

        add("SQL", "Hard", "What does ACID stand for in database transactions?",
                "Atomicity, Consistency, Isolation, Durability",
                "Accuracy, Control, Index, Data",
                "Access, Consistency, Integrity, Design",
                "Atomicity, Control, Isolation, Dependency", "A",
                "ACID describes four transaction properties.");

        // SPRING - EASY
        add("Spring", "Easy", "Which annotation marks a Spring Boot application?",
                "@SpringApplication", "@SpringBootApplication", "@EnableJava", "@Boot", "B",
                "@SpringBootApplication is the main application annotation.");

        add("Spring", "Easy", "Which annotation marks a REST controller?",
                "@Service", "@Repository", "@RestController", "@Entity", "C",
                "@RestController handles REST requests.");

        add("Spring", "Easy", "Which annotation maps HTTP GET requests?",
                "@PostMapping", "@GetMapping", "@PutMapping", "@DeleteMapping", "B",
                "@GetMapping maps GET requests.");

        add("Spring", "Easy", "Which annotation is commonly used for dependency injection?",
                "@Autowired", "@Table", "@Column", "@Entity", "A",
                "@Autowired injects dependencies.");

        add("Spring", "Easy", "Which file commonly stores Spring Boot configuration?",
                "index.html", "application.properties", "pom.xml only", "README.txt", "B",
                "application.properties stores application configuration.");

        // SPRING - MEDIUM
        add("Spring", "Medium", "Which annotation marks a service-layer component?",
                "@Controller", "@Service", "@Entity", "@Bean", "B",
                "@Service marks service components.");

        add("Spring", "Medium", "Which annotation maps a request body to a Java object?",
                "@PathVariable", "@RequestParam", "@RequestBody", "@ResponseStatus", "C",
                "@RequestBody binds the request body.");

        add("Spring", "Medium", "Which interface is commonly used for transaction management?",
                "PlatformTransactionManager", "Runnable", "ServletContext", "ApplicationRunner", "A",
                "PlatformTransactionManager manages transactions.");

        add("Spring", "Medium", "What is dependency injection?",
                "Creating database tables", "Providing required dependencies externally",
                "Compiling Java code", "Deleting beans", "B",
                "Dependencies are provided rather than created directly by the dependent class.");

        add("Spring", "Medium", "Which annotation handles exceptions globally in controllers?",
                "@ControllerAdvice", "@Autowired", "@ComponentScan", "@Primary", "A",
                "@ControllerAdvice supports global controller exception handling.");

        // SPRING - HARD
        add("Spring", "Hard", "Which scope creates one bean instance per HTTP request?",
                "singleton", "prototype", "request", "session", "C",
                "Request scope creates a bean per HTTP request.");

        add("Spring", "Hard", "Which annotation enables method-level security?",
                "@EnableMethodSecurity", "@EnableScheduling", "@EnableCaching", "@EnableAsync", "A",
                "@EnableMethodSecurity enables method security.");

        add("Spring", "Hard", "Which mechanism is used to customize bean creation?",
                "BeanPostProcessor", "StringBuilder", "HashMap", "FileReader", "A",
                "BeanPostProcessor allows custom processing of beans.");

        add("Spring", "Hard", "What does Spring AOP primarily support?",
                "Database storage", "Cross-cutting concerns", "HTML rendering only", "Memory allocation", "B",
                "AOP handles concerns such as logging and transactions.");

        add("Spring", "Hard", "Which annotation defines a bean-producing configuration class?",
                "@Configuration", "@Entity", "@Table", "@RequestMapping", "A",
                "@Configuration declares a configuration class.");

        // HIBERNATE - EASY
        add("Hibernate", "Easy", "What is Hibernate?",
                "A web browser", "An ORM framework", "An operating system", "A programming language", "B",
                "Hibernate maps Java objects to database tables.");

        add("Hibernate", "Easy", "Which annotation marks a persistent entity?",
                "@Table", "@Entity", "@Column", "@IdClass", "B",
                "@Entity marks a persistent class.");

        add("Hibernate", "Easy", "Which annotation marks the primary key?",
                "@Column", "@GeneratedValue", "@Id", "@JoinColumn", "C",
                "@Id marks the primary key.");

        add("Hibernate", "Easy", "Which method saves or updates an entity in older Hibernate APIs?",
                "persist()", "merge()", "saveOrUpdate()", "find()", "C",
                "saveOrUpdate is an older Hibernate API method.");

        add("Hibernate", "Easy", "Which language is commonly used for Hibernate queries?",
                "HTML", "HQL", "CSS", "XML only", "B",
                "HQL is Hibernate Query Language.");

        // HIBERNATE - MEDIUM
        add("Hibernate", "Medium", "Which fetch type loads a relationship when accessed?",
                "EAGER", "LAZY", "IMMEDIATE", "STATIC", "B",
                "LAZY fetching delays loading until access.");

        add("Hibernate", "Medium", "Which annotation configures a one-to-many relationship?",
                "@OneToOne", "@ManyToOne", "@OneToMany", "@Embedded", "C",
                "@OneToMany defines one-to-many relationships.");

        add("Hibernate", "Medium", "Which object represents a unit of work in older Hibernate APIs?",
                "Session", "Factory", "Query only", "Dialect", "A",
                "Session manages persistence operations.");

        add("Hibernate", "Medium", "Which annotation configures generated primary-key values?",
                "@Id", "@GeneratedValue", "@Transient", "@Basic", "B",
                "@GeneratedValue configures identifier generation.");

        add("Hibernate", "Medium", "What is the N+1 select problem?",
                "One query only", "Many extra queries for related data",
                "A syntax error", "A connection timeout", "B",
                "It occurs when loading related data triggers many additional queries.");

        // HIBERNATE - HARD
        add("Hibernate", "Hard", "Which cache is associated with a Hibernate Session?",
                "Second-level cache", "First-level cache", "Distributed cache only", "No cache", "B",
                "The first-level cache belongs to the Session.");

        add("Hibernate", "Hard", "Which state describes an object not associated with a Session?",
                "Transient or detached", "Persistent only", "Managed only", "Committed", "A",
                "An object may be transient or detached when not associated with a Session.");

        add("Hibernate", "Hard", "Which strategy can fetch related entities using a join?",
                "JOIN FETCH", "DROP FETCH", "INSERT FETCH", "DELETE FETCH", "A",
                "JOIN FETCH loads related entities in the same query.");

        add("Hibernate", "Hard", "Which annotation marks a field that should not be persisted?",
                "@Column", "@Transient", "@Basic", "@Id", "B",
                "@Transient excludes a field from persistence.");

        add("Hibernate", "Hard", "What does optimistic locking commonly use?",
                "Version field", "Thread sleep", "Static variable", "Database name", "A",
                "A version field detects conflicting updates.");

        // REST API - EASY
        add("REST API", "Easy", "Which HTTP method retrieves a resource?",
                "POST", "GET", "DELETE", "PATCH", "B",
                "GET retrieves a resource.");

        add("REST API", "Easy", "Which HTTP status code means OK?",
                "200", "404", "500", "301", "A",
                "200 indicates success.");

        add("REST API", "Easy", "Which format is commonly used for REST API data?",
                "JSON", "EXE", "MP3", "DLL", "A",
                "JSON is commonly used for API data.");

        add("REST API", "Easy", "Which HTTP method usually creates a resource?",
                "GET", "POST", "DELETE", "HEAD", "B",
                "POST is commonly used to create resources.");

        add("REST API", "Easy", "What does API stand for?",
                "Application Programming Interface",
                "Advanced Program Integration",
                "Application Process Internet",
                "Automated Programming Input", "A",
                "API stands for Application Programming Interface.");

        // REST API - MEDIUM
        add("REST API", "Medium", "Which status code means resource not found?",
                "200", "201", "404", "500", "C",
                "404 means the requested resource was not found.");

        add("REST API", "Medium", "Which HTTP method is commonly used for a full resource replacement?",
                "GET", "PUT", "HEAD", "OPTIONS", "B",
                "PUT commonly replaces a resource representation.");

        add("REST API", "Medium", "Which status code indicates a resource was created?",
                "200", "201", "204", "400", "B",
                "201 indicates resource creation.");

        add("REST API", "Medium", "What does statelessness mean in REST?",
                "Server stores every client session",
                "Each request contains the information needed to process it",
                "Requests cannot contain data",
                "Only GET requests are allowed", "B",
                "Each request is processed independently.");

        add("REST API", "Medium", "Which HTTP header commonly specifies the request body format?",
                "Content-Type", "Host", "Date", "Connection", "A",
                "Content-Type describes the media type of the request body.");

        // REST API - HARD
        add("REST API", "Hard", "Which status code means the server accepted a request for processing?",
                "202", "400", "401", "503", "A",
                "202 Accepted means processing has been accepted but may not be complete.");

        add("REST API", "Hard", "Which HTTP method is generally idempotent?",
                "POST", "PUT", "CONNECT", "PATCH always", "B",
                "PUT is designed to be idempotent.");

        add("REST API", "Hard", "What is content negotiation in HTTP?",
                "Choosing response representation using request headers",
                "Encrypting database passwords",
                "Creating a new server",
                "Deleting API endpoints", "A",
                "Clients and servers negotiate a suitable representation.");

        add("REST API", "Hard", "Which status code indicates an unauthorized request due to missing or invalid authentication?",
                "200", "301", "401", "204", "C",
                "401 indicates an authentication challenge.");

        add("REST API", "Hard", "Which status code indicates the server cannot currently handle the request?",
                "201", "204", "503", "302", "C",
                "503 Service Unavailable indicates temporary server unavailability.");
        
     // ================= JAVA - EASY (15 MORE) =================
        add("Java","Easy","Which keyword declares a constant variable?","static","final","const","fixed","B","final prevents reassignment.");
        add("Java","Easy","Which type stores a single character?","String","int","char","boolean","C","char stores one character.");
        add("Java","Easy","Which operator performs remainder division?","+","/","%","*","C","% returns the remainder.");
        add("Java","Easy","Which loop executes at least once?","for","while","do-while","enhanced for","C","do-while checks its condition after execution.");
        add("Java","Easy","Which keyword exits a loop?","stop","break","exit","return","B","break terminates the loop.");
        add("Java","Easy","Which keyword skips the current iteration?","continue","break","skip","pass","A","continue moves to the next iteration.");
        add("Java","Easy","Which method returns a string's length?","size()","count()","length()","getSize()","C","String provides length().");
        add("Java","Easy","Which package contains Scanner?","java.io","java.util","java.lang","java.sql","B","Scanner belongs to java.util.");
        add("Java","Easy","Which keyword handles exceptions?","try","check","error","catching","A","try contains code that may throw exceptions.");
        add("Java","Easy","Which keyword creates a subclass?","implements","extends","inherits","super","B","extends establishes class inheritance.");
        add("Java","Easy","Which value represents no object reference?","0","false","null","empty","C","null represents no object reference.");
        add("Java","Easy","Which method converts a string to an integer?","Integer.parseInt()","String.toInt()","parse.Integer()","int.value()","A","Integer.parseInt converts numeric text.");
        add("Java","Easy","Which keyword declares a method without a body in an abstract class?","final","static","abstract","private","C","abstract methods have no implementation.");
        add("Java","Easy","Which symbol ends a Java statement?","Colon", "Semicolon", "Period", "Comma", "B","A semicolon terminates a statement.");
        add("Java","Easy","Which keyword refers to a parent class object?","this","super","parent","base","B","super refers to the superclass.");


        // ================= JAVA - MEDIUM (15 MORE) =================
        add("Java","Medium","Which collection maintains insertion order and allows duplicates?","HashSet","ArrayList","TreeSet","HashMap","B","ArrayList maintains insertion order and allows duplicates.");
        add("Java","Medium","Which map maintains insertion order?","HashMap","TreeMap","LinkedHashMap","Hashtable","C","LinkedHashMap maintains insertion order.");
        add("Java","Medium","Which keyword is used to explicitly throw an exception?","throws","throw","try","catch","B","throw explicitly throws an exception.");
        add("Java","Medium","Which interface is used to define natural ordering?","Comparator","Runnable","Comparable","Serializable","C","Comparable defines compareTo.");
        add("Java","Medium","Which method starts a new thread?","run()","start()","execute()","begin()","B","start creates a new execution path.");
        add("Java","Medium","Which class is immutable?","StringBuilder","StringBuffer","String","ArrayList","C","String objects cannot be modified.");
        add("Java","Medium","Which block executes whether an exception occurs or not in normal completion?","catch","finally","throw","throws","B","finally normally executes after try/catch.");
        add("Java","Medium","Which keyword prevents a variable from being serialized?","static","final","transient","volatile","C","transient fields are skipped by default serialization.");
        add("Java","Medium","Which stream reads primitive data types?","DataInputStream","FileWriter","PrintWriter","BufferedWriter","A","DataInputStream reads primitive values.");
        add("Java","Medium","Which method checks whether two strings have equal contents?","==","equals()","compare()","same()","B","equals compares string contents.");
        add("Java","Medium","Which interface represents a task with no return value?","Callable","Runnable","Function","Supplier","B","Runnable has a void run method.");
        add("Java","Medium","Which collection sorts elements by natural ordering?","HashSet","TreeSet","LinkedHashSet","ArrayList","B","TreeSet maintains sorted order.");
        add("Java","Medium","What does the synchronized keyword provide?","Compilation","Mutual exclusion","Garbage collection","Serialization","B","Synchronization controls concurrent access.");
        add("Java","Medium","Which method is called when an object is created?","main()","constructor","finalize()","start()","B","A constructor initializes a new object.");
        add("Java","Medium","Which Java feature allows behavior to be passed as an argument?","Lambda expressions","Packages","Constructors","Primitive types","A","Lambdas represent functional behavior.");

        // ================= JAVA - HARD (15 MORE) =================
        add("Java","Hard","Which statement about Java generics is correct?","They use primitive type arguments","They are checked mainly at compile time","They remove all casts at runtime","They create a separate class for every type","B","Generics provide compile-time type safety.");
        add("Java","Hard","What is the result of integer division 7 / 2?","3.5","4","3","2","C","Integer division truncates the fractional part.");
        add("Java","Hard","Which method is used to compare two objects for logical equality?","hashCode()","equals()","toString()","getClass()","B","equals defines logical equality.");
        add("Java","Hard","What is required when equals is overridden?","Override finalize","Override hashCode consistently","Make class abstract","Implement Runnable","B","Equal objects must have equal hash codes.");
        add("Java","Hard","Which executor method submits a Callable task and returns a Future?","execute()","submit()","start()","run()","B","submit returns a Future for the task.");
        add("Java","Hard","Which class provides a resizable array of characters?","String","StringBuilder","Character","StringTokenizer","B","StringBuilder is mutable and resizable.");
        add("Java","Hard","Which operation can cause a ConcurrentModificationException?","Iterating and structurally modifying an ArrayList directly","Reading an array","Creating a String","Calling size()","A","Structural modification during fail-fast iteration can trigger it.");
        add("Java","Hard","Which garbage collector concept identifies unreachable objects?","Reference tracing","Method overloading","Class loading","Thread scheduling","A","Garbage collectors identify unreachable objects.");
        add("Java","Hard","What does the diamond operator infer?","Method return type","Generic type arguments","Access modifier","Thread priority","B","The compiler infers generic type arguments.");
        add("Java","Hard","Which class is the superclass of all Java classes?","Main","Object","ClassLoader","System","B","Object is the root class.");
        add("Java","Hard","Which lock allows the same thread to acquire it repeatedly?","Non-reentrant lock","ReentrantLock","Read-only lock","No lock","B","ReentrantLock supports reentrant acquisition.");
        add("Java","Hard","What does Optional help reduce?","Compilation time","Null-related handling errors","Thread creation","Database indexes","B","Optional represents a potentially absent value.");
        add("Java","Hard","Which operation creates an immutable list in modern Java?","List.of()","new ArrayList()","Arrays.copyOf()","Collections.sort()","A","List.of creates an unmodifiable list.");
        add("Java","Hard","Which keyword ensures a variable's updates are visible across threads?","transient","volatile","native","strictfp","B","volatile provides visibility guarantees.");
        add("Java","Hard","Which exception is thrown when an array index is invalid?","IOException","ArrayIndexOutOfBoundsException","SQLException","ClassNotFoundException","B","Invalid array indexes cause this exception.");

        // ================= OOP - EASY (15 MORE) =================
        add("OOP","Easy","Which concept combines data and methods?","Encapsulation","Compilation","Iteration","Casting","A","Encapsulation bundles data and methods.");
        add("OOP","Easy","Which OOP concept hides unnecessary implementation details?","Inheritance","Abstraction","Overloading","Association","B","Abstraction exposes essential behavior.");
        add("OOP","Easy","Which relationship represents a HAS-A relationship?","Inheritance","Composition","Overriding","Polymorphism","B","Composition represents a HAS-A relationship.");
        add("OOP","Easy","Which member belongs to the class rather than each object?","Instance variable","Local variable","Static variable","Parameter","C","Static members belong to the class.");
        add("OOP","Easy","Which method has the same name as its class?","Main method","Constructor","Getter","Setter","B","A constructor shares the class name.");
        add("OOP","Easy","Which concept allows different objects to respond differently to the same call?","Polymorphism","Encapsulation","Compilation","Initialization","A","Polymorphism supports multiple forms.");
        add("OOP","Easy","Which access modifier restricts access to the same class?","public","protected","private","default","C","private restricts access to the declaring class.");
        add("OOP","Easy","Which keyword implements an interface?","extends","implements","interface","abstract","B","A class uses implements for interfaces.");
        add("OOP","Easy","Can an interface contain abstract methods?","Yes","No","Only constructors","Only private fields","A","Interfaces can declare abstract methods.");
        add("OOP","Easy","Which relationship represents a weaker HAS-A relationship?","Aggregation","Inheritance","Overriding","Casting","A","Aggregation represents a weaker ownership relationship.");
        add("OOP","Easy","Which feature allows the same method name with different parameters?","Overloading","Overriding","Hiding","Abstraction","A","Overloading uses different parameter lists.");
        add("OOP","Easy","Which feature allows a subclass to redefine a parent method?","Overloading","Overriding","Encapsulation","Composition","B","Overriding changes inherited method behavior.");
        add("OOP","Easy","Which keyword prevents class inheritance?","abstract","static","final","protected","C","A final class cannot be extended.");
        add("OOP","Easy","What is an object?","A blueprint","An instance of a class","A package","An interface only","B","An object is an instance of a class.");
        add("OOP","Easy","Which principle focuses on one responsibility per class?","Single Responsibility","Open Closed","Liskov Substitution","Dependency Inversion","A","Single Responsibility assigns one reason to change.");

        // ================= OOP - MEDIUM (15 MORE) =================
        add("OOP","Medium","Which members are inherited by a subclass but not directly accessible by name?","Public fields","Private fields","Protected fields","Default fields in same package","B","Private superclass members are not directly accessible in subclasses.");
        add("OOP","Medium","Can an abstract class have a constructor?","Yes","No","Only private","Only static","A","Abstract classes can define constructors.");
        add("OOP","Medium","Can an interface extend another interface?","Yes","No","Only one method","Only if final","A","Interfaces can extend other interfaces.");
        add("OOP","Medium","Which principle encourages extending behavior without modifying existing code?","Single Responsibility","Open Closed","Liskov Substitution","Interface Segregation","B","Open Closed supports extension without modification.");
        add("OOP","Medium","Which principle discourages forcing clients to depend on unused methods?","Dependency Inversion","Interface Segregation","Open Closed","Single Responsibility","B","Interface Segregation favors smaller focused interfaces.");
        add("OOP","Medium","Which relationship is commonly implemented using object fields?","Association","Compilation","Overloading","Casting","A","Association connects objects through references.");
        add("OOP","Medium","Which method cannot be overridden because it is private?","public method","private method","protected method","abstract method","B","Private methods are not inherited for overriding.");
        add("OOP","Medium","Which keyword invokes a superclass constructor?","this","super","extends","parent","B","super() invokes a superclass constructor.");
        add("OOP","Medium","What is dynamic method dispatch?","Compile-time method selection","Runtime selection of overridden method","Constructor chaining","Variable initialization","B","Runtime type determines the overridden method implementation.");
        add("OOP","Medium","Which is true about a final reference variable?","Referenced object is always immutable","Reference cannot be reassigned","Object cannot be accessed","It must be null","B","The reference cannot point to another object.");
        add("OOP","Medium","Which concept supports substituting subclass objects for superclass references?","Liskov Substitution","Encapsulation","Composition","Overloading","A","Subtypes should be usable as their base types.");
        add("OOP","Medium","Can a Java class implement multiple interfaces?","Yes","No","Only two","Only functional interfaces","A","A class can implement multiple interfaces.");
        add("OOP","Medium","Which constructor is called first in a subclass construction chain?","Subclass constructor","Superclass constructor","Main method","Finalize method","B","Superclass construction occurs before subclass initialization.");
        add("OOP","Medium","What is constructor overloading?","Multiple constructors with different parameter lists","Overriding a constructor","Inheriting constructors","Making constructors static","A","Constructors can have different parameter lists.");
        add("OOP","Medium","Which principle states high-level modules should not depend on low-level modules?","Open Closed","Dependency Inversion","Single Responsibility","Liskov Substitution","B","Dependency Inversion separates modules through abstractions.");

        // ================= OOP - HARD (15 MORE) =================
        add("OOP","Hard","Can a final method be overloaded?","Yes","No","Only in subclasses","Only if static","A","Final prevents overriding, not overloading.");
        add("OOP","Hard","Which method resolution is determined at compile time for overloaded methods?","Overloading","Overriding","Dynamic dispatch","Late binding","A","Overload selection uses compile-time types.");
        add("OOP","Hard","What happens if a subclass constructor does not explicitly call super()?","No superclass constructor runs","Compiler inserts a no-argument super() call if available","Subclass cannot compile","Object is skipped","B","The compiler inserts an implicit no-argument super() call.");
        add("OOP","Hard","Can an abstract class implement an interface without implementing all its methods?","Yes","No","Only with static methods","Only if final","A","An abstract class may leave methods unimplemented.");
        add("OOP","Hard","Which is true about covariant return types?","Override may return a subtype","Override must return void","Override must return Object","Return types must always differ","A","An overriding method may return a more specific subtype.");
        add("OOP","Hard","Which members are not inherited by subclasses?","Public methods","Protected methods","Constructors","Accessible fields","C","Constructors are not inherited.");
        add("OOP","Hard","Which principle is violated by a class handling unrelated responsibilities?","Single Responsibility","Liskov Substitution","Open Closed","Dependency Inversion","A","Unrelated responsibilities create multiple reasons to change.");
        add("OOP","Hard","What is the result of casting a superclass reference to an incompatible subclass at runtime?","Null","ClassCastException","IOException","No error","B","An incompatible downcast throws ClassCastException.");
        add("OOP","Hard","Which type of polymorphism is method overriding?","Runtime","Compile-time","Static only","No polymorphism","A","Overriding is resolved through runtime dispatch.");
        add("OOP","Hard","Can a class be both abstract and final?","Yes","No","Only if it has no methods","Only if it implements an interface","B","Abstract requires extension while final prohibits it.");
        add("OOP","Hard","Which Java feature resolves a default-method conflict from two interfaces?","Explicit override","Constructor chaining","Garbage collection","Method hiding only","A","The implementing class can explicitly override the conflicting method.");
        add("OOP","Hard","What does composition imply about lifecycle ownership?","Part usually belongs to whole","Part must be static","Part is always shared","Part cannot have methods","A","Composition models strong whole-part ownership.");
        add("OOP","Hard","Which binding is associated with overridden instance methods?","Dynamic binding","Static binding","Early binding only","No binding","A","Overridden instance methods use runtime dispatch.");
        add("OOP","Hard","Can an interface have static methods?","Yes","No","Only constructors","Only fields","A","Interfaces can declare static methods.");
        add("OOP","Hard","Which principle helps keep subclasses behaviorally compatible with base classes?","Liskov Substitution","Interface Segregation","Open Closed","Single Responsibility","A","Liskov Substitution requires valid subtype behavior.");

        // ================= SQL - EASY (15 MORE) =================
        add("SQL","Easy","Which command changes existing rows?","INSERT","UPDATE","CREATE","SELECT","B","UPDATE modifies existing records.");
        add("SQL","Easy","Which command removes selected rows?","DELETE","ALTER","CREATE","GRANT","A","DELETE removes rows.");
        add("SQL","Easy","Which clause sorts query results?","GROUP BY","ORDER BY","WHERE","HAVING","B","ORDER BY sorts results.");
        add("SQL","Easy","Which constraint prevents NULL values?","UNIQUE","NOT NULL","CHECK","DEFAULT","B","NOT NULL disallows NULL values.");
        add("SQL","Easy","Which aggregate function returns the largest value?","MIN()","MAX()","SUM()","COUNT()","B","MAX returns the largest value.");
        add("SQL","Easy","Which aggregate function returns the average?","AVG()","SUM()","COUNT()","MIN()","A","AVG calculates the average.");
        add("SQL","Easy","Which command creates a table?","MAKE TABLE","CREATE TABLE","INSERT TABLE","NEW TABLE","B","CREATE TABLE defines a table.");
        add("SQL","Easy","Which command modifies table structure?","UPDATE","ALTER","SELECT","DELETE","B","ALTER changes table structure.");
        add("SQL","Easy","Which condition checks for NULL?","= NULL","IS NULL","== NULL","EQUAL NULL","B","IS NULL checks for NULL values.");
        add("SQL","Easy","Which operator combines two conditions when both must be true?","OR","AND","NOT","LIKE","B","AND requires both conditions to be true.");
        add("SQL","Easy","Which keyword removes duplicate result rows?","UNIQUE","DISTINCT","DIFFERENT","ONLY","B","DISTINCT removes duplicate rows.");
        add("SQL","Easy","Which constraint references another table's key?","PRIMARY KEY","FOREIGN KEY","CHECK","DEFAULT","B","A foreign key references another table.");
        add("SQL","Easy","Which wildcard matches any sequence in LIKE?","_","%","*","?","B","% matches zero or more characters.");
        add("SQL","Easy","Which command deletes a table definition?","DELETE","TRUNCATE","DROP","REMOVE ROW","C","DROP removes the table.");
        add("SQL","Easy","Which keyword combines query results and removes duplicates?","UNION","JOIN","ORDER","WHERE","A","UNION combines and removes duplicate rows.");

        // ================= SQL - MEDIUM (15 MORE) =================
        add("SQL","Medium","Which JOIN returns all rows from the left table and matching right rows?","INNER JOIN","LEFT JOIN","CROSS JOIN","SELF JOIN","B","LEFT JOIN preserves all left-table rows.");
        add("SQL","Medium","Which JOIN returns all rows from the right table?","RIGHT JOIN","INNER JOIN","CROSS JOIN","NATURAL JOIN","A","RIGHT JOIN preserves all right-table rows.");
        add("SQL","Medium","Which command gives a user database privileges?","GRANT","REVOKE","COMMIT","ROLLBACK","A","GRANT assigns privileges.");
        add("SQL","Medium","Which command removes granted privileges?","GRANT","REVOKE","SAVEPOINT","UPDATE","B","REVOKE removes privileges.");
        add("SQL","Medium","Which transaction command makes changes permanent?","ROLLBACK","COMMIT","SAVEPOINT","LOCK","B","COMMIT saves transaction changes.");
        add("SQL","Medium","Which transaction command undoes uncommitted changes?","COMMIT","ROLLBACK","GRANT","CREATE","B","ROLLBACK reverses uncommitted changes.");
        add("SQL","Medium","Which clause groups rows with the same values?","ORDER BY","GROUP BY","WHERE","LIMIT","B","GROUP BY forms groups.");
        add("SQL","Medium","Which operator tests membership in a list?","BETWEEN","IN","LIKE","IS","B","IN checks membership in a set.");
        add("SQL","Medium","Which normal form removes transitive dependencies?","1NF","2NF","3NF","No normal form","C","Third Normal Form addresses transitive dependencies.");
        add("SQL","Medium","Which function returns the current date in standard SQL?","CURRENT_DATE","DATE_NOW()","TODAY()","GET_DAY()","A","CURRENT_DATE returns the current date.");
        add("SQL","Medium","What does COUNT(column) ignore?","Zero values","Negative values","NULL values","Duplicate values","C","COUNT(column) excludes NULL values.");
        add("SQL","Medium","Which set operator returns rows present in both query results?","UNION","INTERSECT","EXCEPT","CROSS JOIN","B","INTERSECT returns common rows.");
        add("SQL","Medium","Which constraint validates a condition on column values?","CHECK","DEFAULT","INDEX","VIEW","A","CHECK enforces a Boolean condition.");
        add("SQL","Medium","Which database object stores a query as a virtual table?","Trigger","View","Index","Sequence","B","A view is a stored query.");
        add("SQL","Medium","Which join matches a table with itself?","SELF JOIN","CROSS JOIN","FULL JOIN","RIGHT JOIN","A","A self join relates rows within one table.");

        // ================= SQL - HARD (15 MORE) =================
        add("SQL","Hard","Which window function gives equal ranks to ties and leaves gaps?","ROW_NUMBER()","RANK()","DENSE_RANK()","NTILE()","B","RANK assigns equal ranks with gaps.");
        add("SQL","Hard","Which window function gives equal ranks to ties without gaps?","RANK()","DENSE_RANK()","ROW_NUMBER()","LAG()","B","DENSE_RANK does not leave gaps.");
        add("SQL","Hard","Which function accesses a previous row's value?","LEAD()","LAG()","FIRST_VALUE()","NTILE()","B","LAG accesses a preceding row.");
        add("SQL","Hard","Which function accesses a subsequent row's value?","LAG()","LEAD()","RANK()","COUNT()","B","LEAD accesses a following row.");
        add("SQL","Hard","Which SQL feature allows a query to refer to its own result?","Recursive CTE","Trigger","Index","Constraint","A","Recursive CTEs can reference their own results.");
        add("SQL","Hard","Which isolation anomaly involves reading data later rolled back?","Dirty read","Phantom read","Lost update","Non-repeatable read","A","Dirty reads expose uncommitted changes.");
        add("SQL","Hard","Which isolation anomaly returns different values for the same row in one transaction?","Dirty read","Non-repeatable read","Phantom read","Write skew only","B","A non-repeatable read changes a previously read row.");
        add("SQL","Hard","Which index can efficiently support equality and range searches?","B-tree","Hash only","Heap only","Bitmap always","A","B-tree indexes support ordered range searches.");
        add("SQL","Hard","Which clause defines a window for an analytic function?","OVER","HAVING","WHERE","VALUES","A","OVER defines the window specification.");
        add("SQL","Hard","Which SQL expression provides conditional logic?","CASE","LOOP","SWITCH","WHEN ONLY","A","CASE evaluates conditional branches.");
        add("SQL","Hard","Which command establishes a transaction savepoint?","SAVEPOINT","CHECKPOINT","COMMIT","GRANT","A","SAVEPOINT marks a point for partial rollback.");
        add("SQL","Hard","What does a correlated subquery reference?","Only constants","Columns from the outer query","Only indexes","Only stored procedures","B","A correlated subquery refers to outer-query columns.");
        add("SQL","Hard","Which clause filters rows before grouping?","HAVING","WHERE","ORDER BY","WINDOW","B","WHERE filters individual rows before grouping.");
        add("SQL","Hard","Which clause filters groups after aggregation?","WHERE","HAVING","FROM","JOIN","B","HAVING filters grouped results.");
        add("SQL","Hard","What is a deadlock in database transactions?","A missing index","Transactions waiting on each other's locks","A syntax error","A committed transaction","B","Circular lock waits can cause a deadlock.");

        // ================= SPRING - EASY (15 MORE) =================
        add("Spring","Easy","Which annotation marks a Spring-managed component?","@Component","@Table","@Column","@EntityManager","A","@Component registers a component.");
        add("Spring","Easy","Which annotation maps a URL path to a controller method?","@RequestMapping","@Autowired","@Bean","@Primary","A","@RequestMapping maps request paths.");
        add("Spring","Easy","Which annotation maps POST requests?","@GetMapping","@PostMapping","@DeleteMapping","@PathVariable","B","@PostMapping maps POST requests.");
        add("Spring","Easy","Which annotation maps PUT requests?","@PutMapping","@GetMapping","@RequestBody","@Service","A","@PutMapping maps PUT requests.");
        add("Spring","Easy","Which annotation maps DELETE requests?","@DeleteMapping","@PostMapping","@Bean","@Repository","A","@DeleteMapping maps DELETE requests.");
        add("Spring","Easy","Which annotation injects a configuration value?","@Value","@Entity","@Id","@JoinColumn","A","@Value injects property values.");
        add("Spring","Easy","Which annotation declares a bean method?","@Bean","@Table","@Column","@RestController","A","@Bean registers a method's return value.");
        add("Spring","Easy","Which annotation marks a persistence repository?","@Repository","@Service","@Controller","@Scope","A","@Repository marks data access components.");
        add("Spring","Easy","Which file commonly declares Maven dependencies?","pom.xml","index.html","application.log","README.md","A","pom.xml defines Maven project dependencies.");
        add("Spring","Easy","Which server is commonly embedded by default in Spring Boot web apps?","Tomcat","IIS","Apache HTTP Server","Nginx","A","Spring Boot commonly uses embedded Tomcat.");
        add("Spring","Easy","Which annotation reads a URL path variable?","@PathVariable","@RequestBody","@Autowired","@Bean","A","@PathVariable binds a path segment.");
        add("Spring","Easy","Which annotation reads a query parameter?","@RequestParam","@PathVariable","@Entity","@Transactional","A","@RequestParam binds query parameters.");
        add("Spring","Easy","Which annotation marks a controller returning response data directly?","@RestController","@Repository","@Configuration","@Bean","A","@RestController combines controller and response body behavior.");
        add("Spring","Easy","Which annotation enables scheduled tasks?","@EnableScheduling","@EnableWeb","@EnableSQL","@EnableMVCOnly","A","@EnableScheduling enables scheduling support.");
        add("Spring","Easy","Which annotation enables caching support?","@EnableCaching","@EnableTransactionsOnly","@EnableBeans","@EnableServlet","A","@EnableCaching enables cache annotations.");

        // ================= SPRING - MEDIUM (15 MORE) =================
        add("Spring","Medium","Which annotation defines a transaction boundary?","@Transactional","@Autowired","@RequestMapping","@ComponentScan","A","@Transactional declares transaction behavior.");
        add("Spring","Medium","Which annotation scans components in packages?","@ComponentScan","@Bean","@Value","@Primary","A","@ComponentScan discovers components.");
        add("Spring","Medium","Which annotation selects a preferred bean when multiple candidates exist?","@Primary","@QualifierOnly","@Scope","@Lazy","A","@Primary marks a preferred candidate.");
        add("Spring","Medium","Which annotation selects a specific bean by name or qualifier?","@Qualifier","@Primary","@Value","@Profile","A","@Qualifier narrows dependency selection.");
        add("Spring","Medium","Which interface runs code after application startup?","CommandLineRunner","Runnable only","Serializable","Comparable","A","CommandLineRunner executes after startup.");
        add("Spring","Medium","Which annotation activates profile-specific configuration?","@Profile","@Bean","@Entity","@RequestBody","A","@Profile limits beans to selected profiles.");
        add("Spring","Medium","Which annotation binds properties to a typed configuration class?","@ConfigurationProperties","@ValueOnly","@Table","@JoinColumn","A","@ConfigurationProperties binds external properties.");
        add("Spring","Medium","Which annotation handles validation before controller method execution?","@Valid","@Bean","@Scope","@Primary","A","@Valid triggers bean validation.");
        add("Spring","Medium","Which annotation maps exceptions to a response status?","@ResponseStatus","@RequestParam","@Autowired","@Service","A","@ResponseStatus sets an HTTP response status.");
        add("Spring","Medium","Which interface provides access to the application context?","ApplicationContext","List","Runnable","HttpSession only","A","ApplicationContext represents the Spring container.");
        add("Spring","Medium","Which annotation enables asynchronous method execution?","@EnableAsync","@EnableScheduling","@EnableCaching","@EnableMVC","A","@EnableAsync activates async execution.");
        add("Spring","Medium","Which annotation marks a method for asynchronous execution?","@Async","@Scheduled","@Bean","@Value","A","@Async executes method calls asynchronously.");
        add("Spring","Medium","Which annotation schedules a method?","@Scheduled","@Async","@Primary","@Repository","A","@Scheduled configures scheduled execution.");
        add("Spring","Medium","Which Spring abstraction simplifies JDBC operations?","JdbcTemplate","RestTemplate","StringTemplate","HtmlTemplate","A","JdbcTemplate simplifies JDBC access.");
        add("Spring","Medium","Which annotation enables Spring MVC configuration customization?","@EnableWebMvc","@EnableCaching","@EnableAsync","@EnableScheduling","A","@EnableWebMvc enables MVC configuration.");

        // ================= SPRING - HARD (15 MORE) =================
        add("Spring","Hard","Which bean scope is the default in Spring?","prototype","singleton","request","session","B","Singleton is the default bean scope.");
        add("Spring","Hard","What is circular dependency?","Two beans depend on each other","A bean has no methods","A bean is final","A missing package","A","Circular dependencies form a dependency cycle.");
        add("Spring","Hard","Which lifecycle callback runs after dependency injection?","@PostConstruct","@PreDestroy","@Bean","@Value","A","@PostConstruct runs after initialization.");
        add("Spring","Hard","Which callback runs before a bean is destroyed?","@PostConstruct","@PreDestroy","@Autowired","@Primary","B","@PreDestroy runs before destruction.");
        add("Spring","Hard","Which interface can customize bean instances before initialization callbacks?","BeanPostProcessor","Runnable","Comparator","ServletRequest","A","BeanPostProcessor modifies beans around initialization.");
        add("Spring","Hard","Which proxy approach can Spring AOP use for interface-based beans?","JDK dynamic proxy","Only database trigger","Only reflection-free calls","Only native image","A","JDK proxies implement interfaces.");
        add("Spring","Hard","Which propagation starts a new transaction if one exists?","REQUIRED","REQUIRES_NEW","SUPPORTS","MANDATORY","B","REQUIRES_NEW suspends the existing transaction.");
        add("Spring","Hard","Which propagation joins an existing transaction or creates one?","REQUIRED","NEVER","NOT_SUPPORTED","MANDATORY","A","REQUIRED is the common default propagation.");
        add("Spring","Hard","Which isolation level is generally the strongest standard transaction isolation?","READ_UNCOMMITTED","READ_COMMITTED","REPEATABLE_READ","SERIALIZABLE","D","SERIALIZABLE provides the strictest standard isolation.");
        add("Spring","Hard","What is the purpose of Spring Boot auto-configuration?","Automatically configure based on classpath and settings","Generate Java source every request","Replace the JVM","Remove all dependencies","A","Auto-configuration applies suitable configurations.");
        add("Spring","Hard","Which actuator endpoint commonly reports application health?","/actuator/health","/actuator/start","/health/all","/spring/status","A","The health endpoint reports application health.");
        add("Spring","Hard","Which annotation can exclude a configuration class from auto-configuration?","@SpringBootApplication(exclude=...)","@Autowired","@Entity","@RequestBody","A","The exclude attribute excludes auto-configurations.");
        add("Spring","Hard","Which mechanism is commonly used to externalize secrets and settings?","Environment properties","Hard-coded constants","HTML comments","Java package names","A","External configuration separates settings from code.");
        add("Spring","Hard","Which transaction behavior rolls back by default for unchecked exceptions?","RuntimeException","IOException","SQLException always","All checked exceptions","A","Spring defaults to rollback for unchecked exceptions.");
        add("Spring","Hard","What does the ApplicationContext manage?","Spring beans and application services","Only SQL tables","Only HTML pages","Only Java threads","A","The context manages beans and application infrastructure.");

        // ================= HIBERNATE - EASY (15 MORE) =================
        add("Hibernate","Easy","Which annotation maps a class to a table name?","@Table","@Column","@Id","@Transient","A","@Table specifies the database table.");
        add("Hibernate","Easy","Which annotation maps a field to a column?","@Entity","@Column","@Id","@OneToMany","B","@Column maps a field to a column.");
        add("Hibernate","Easy","Which annotation configures automatic ID generation?","@GeneratedValue","@Transient","@Basic","@Embedded","A","@GeneratedValue configures ID generation.");
        add("Hibernate","Easy","Which annotation maps a many-to-one relationship?","@OneToMany","@ManyToOne","@OneToOne","@Embedded","B","@ManyToOne maps many records to one.");
        add("Hibernate","Easy","Which annotation maps a one-to-one relationship?","@OneToOne","@ManyToMany","@ManyToOne","@Transient","A","@OneToOne defines one-to-one association.");
        add("Hibernate","Easy","Which annotation maps a many-to-many relationship?","@OneToOne","@ManyToMany","@OneToMany","@Id","B","@ManyToMany defines many-to-many association.");
        add("Hibernate","Easy","Which annotation excludes a field from persistence?","@Column","@Transient","@Id","@Table","B","@Transient excludes a field.");
        add("Hibernate","Easy","Which object creates Hibernate sessions?","SessionFactory","Session","Transaction","Query","A","SessionFactory creates Session instances.");
        add("Hibernate","Easy","Which object represents a database transaction?","Transaction","SessionFactory","Entity","Dialect","A","Transaction controls database work.");
        add("Hibernate","Easy","Which language is object-oriented and used for Hibernate queries?","HQL","HTML","CSS","XML","A","HQL queries entity objects.");
        add("Hibernate","Easy","Which annotation marks an embedded object?","@Embedded","@Transient","@GeneratedValue","@Table","A","@Embedded maps an embeddable type.");
        add("Hibernate","Easy","Which annotation marks a class as embeddable?","@Embeddable","@EntityManager","@JoinTable","@Version","A","@Embeddable defines a reusable value type.");
        add("Hibernate","Easy","Which annotation specifies a join column?","@JoinColumn","@ColumnList","@Foreign","@JoinValue","A","@JoinColumn maps a relationship column.");
        add("Hibernate","Easy","Which annotation marks a version field for optimistic locking?","@Version","@Id","@Basic","@Lob","A","@Version supports optimistic locking.");
        add("Hibernate","Easy","Which method retrieves an entity by identifier in JPA?","find()","save()","flush()","clear()","A","EntityManager.find retrieves by primary key.");

        // ================= HIBERNATE - MEDIUM (15 MORE) =================
        add("Hibernate","Medium","Which fetch type loads related data immediately?","LAZY","EAGER","DEFERRED","MANUAL","B","EAGER loads the relationship immediately.");
        add("Hibernate","Medium","Which JPA interface manages entity persistence?","EntityManager","SessionFactory only","ConnectionPool","ServletContext","A","EntityManager manages entity lifecycle.");
        add("Hibernate","Medium","Which method synchronizes persistence-context changes with the database?","flush()","clear()","close()","detach()","A","flush synchronizes pending changes.");
        add("Hibernate","Medium","Which method removes an entity from the persistence context?","persist()","detach()","merge()","refresh()","B","detach removes an entity from the context.");
        add("Hibernate","Medium","Which method copies detached state into a managed entity?","merge()","remove()","clear()","close()","A","merge copies state into a managed instance.");
        add("Hibernate","Medium","Which annotation defines the owning side's join table?","@JoinTable","@Transient","@Version","@Basic","A","@JoinTable configures join-table mapping.");
        add("Hibernate","Medium","Which annotation defines cascading persistence operations?","cascade attribute","fetch attribute","name attribute","length attribute","A","Cascade settings propagate operations.");
        add("Hibernate","Medium","Which annotation identifies the inverse side of a bidirectional relationship?","mappedBy","cascade","optional","targetEntity","A","mappedBy identifies the owning-side property.");
        add("Hibernate","Medium","Which state describes an entity associated with a persistence context?","Transient","Managed","Removed only","Unknown","B","Managed entities are tracked by the context.");
        add("Hibernate","Medium","Which query language operates on entity names and properties?","HQL","SQL only","HTML","JPQL is unrelated","A","HQL uses entity-oriented queries.");
        add("Hibernate","Medium","Which method reloads an entity's state from the database?","refresh()","merge()","persist()","detach()","A","refresh replaces in-memory state with database state.");
        add("Hibernate","Medium","Which annotation marks a large object field?","@Lob","@Id","@Version","@Transient","A","@Lob maps large object data.");
        add("Hibernate","Medium","Which strategy generates IDs using a database sequence?","SEQUENCE","IDENTITY only","TABLE only","NONE","A","SEQUENCE uses a database sequence.");
        add("Hibernate","Medium","Which JPA operation marks an entity for deletion?","remove()","persist()","merge()","refresh()","A","remove marks a managed entity for removal.");
        add("Hibernate","Medium","Which feature batches multiple SQL statements?","JDBC batching","Lazy loading","Dirty checking only","Entity naming","A","Batching reduces database round trips.");

        // ================= HIBERNATE - HARD (15 MORE) =================
        add("Hibernate","Hard","What is dirty checking?","Detecting changes to managed entities","Deleting detached entities","Creating indexes","Opening connections","A","Hibernate tracks changes to managed objects.");
        add("Hibernate","Hard","What is the persistence context?","A set of managed entity instances","A database backup","A SQL index","A connection URL","A","It tracks managed entities and their state.");
        add("Hibernate","Hard","Which cache is shared across sessions when configured?","First-level cache","Second-level cache","Local variable cache","JVM stack cache","B","Second-level cache is shared across sessions.");
        add("Hibernate","Hard","Which query cache stores query result information when enabled?","Query cache","First-level cache only","JDBC cache","Thread cache","A","The query cache stores query result data.");
        add("Hibernate","Hard","What can cause LazyInitializationException?","Accessing an uninitialized lazy association after its session is closed","Calling size on an array","Creating a new entity","Using a primary key","A","The required session is no longer available.");
        add("Hibernate","Hard","Which locking strategy uses database locks?","Pessimistic locking","Optimistic locking","No locking","Version-only validation","A","Pessimistic locking obtains database locks.");
        add("Hibernate","Hard","Which locking strategy commonly checks a version column?","Optimistic locking","Pessimistic locking","Table creation","Lazy loading","A","Optimistic locking detects concurrent updates.");
        add("Hibernate","Hard","Which annotation can define a composite primary key class?","@IdClass","@Transient","@Lob","@Basic","A","@IdClass maps composite identifiers.");
        add("Hibernate","Hard","Which annotation marks a composite key object embedded in an entity?","@EmbeddedId","@GeneratedValue","@Version","@OrderBy","A","@EmbeddedId maps a composite key object.");
        add("Hibernate","Hard","What is the owning side of a bidirectional association responsible for?","Managing the relationship's foreign-key updates","Creating the JVM","Defining all entity constructors","Starting transactions only","A","The owning side controls relationship updates.");
        add("Hibernate","Hard","Which inheritance strategy stores a whole hierarchy in one table?","SINGLE_TABLE","JOINED","TABLE_PER_CLASS","MAPPED_SUPERCLASS only","A","SINGLE_TABLE uses one table for the hierarchy.");
        add("Hibernate","Hard","Which inheritance strategy uses a table for each class in the hierarchy?","SINGLE_TABLE","JOINED","TABLE_PER_CLASS","NONE","C","TABLE_PER_CLASS creates a table per concrete class.");
        add("Hibernate","Hard","What is the purpose of a Hibernate dialect?","Adapting SQL generation to a database","Encrypting entity fields","Creating Java packages","Managing HTTP requests","A","Dialects adapt generated SQL to database differences.");
        add("Hibernate","Hard","Which operation can detach all managed entities from a persistence context?","clear()","flush()","persist()","refresh()","A","clear detaches all managed entities.");
        add("Hibernate","Hard","What does orphanRemoval do in a relationship?","Removes a child entity when it is disassociated","Deletes every parent table","Disables lazy loading","Creates a composite key","A","Orphan removal deletes disassociated child entities.");

        // ================= REST API - EASY (15 MORE) =================
        add("REST API","Easy","Which status code indicates a successful creation?","200","201","400","500","B","201 Created indicates successful creation.");
        add("REST API","Easy","Which status code means no response body is returned successfully?","204","301","401","503","A","204 No Content indicates success without content.");
        add("REST API","Easy","Which status code indicates a bad client request?","200","400","500","302","B","400 indicates a bad request.");
        add("REST API","Easy","Which status code indicates an internal server error?","201","301","500","204","C","500 indicates a server error.");
        add("REST API","Easy","Which HTTP method is intended to remove a resource?","GET","POST","DELETE","OPTIONS","C","DELETE requests resource removal.");
        add("REST API","Easy","Which HTTP method retrieves response headers and status without the response body?","HEAD","POST","PATCH","CONNECT","A","HEAD is similar to GET without the response body.");
        add("REST API","Easy","Which HTTP method partially updates a resource?","PATCH","HEAD","TRACE","OPTIONS","A","PATCH applies partial modifications.");
        add("REST API","Easy","Which header commonly carries a bearer token?","Authorization","Content-Length","Accept-Language","Host","A","Authorization carries credentials.");
        add("REST API","Easy","Which header tells the server accepted response formats?","Accept","Content-Length","Origin only","Date","A","Accept describes acceptable response media types.");
        add("REST API","Easy","Which format uses key-value pairs and arrays?","JSON","JPEG","MP3","ZIP","A","JSON supports objects and arrays.");
        add("REST API","Easy","What does URL stand for?","Uniform Resource Locator","Universal Request Link","Unified Response Language","User Resource List","A","URL stands for Uniform Resource Locator.");
        add("REST API","Easy","Which status code commonly redirects permanently?","301","200","400","500","A","301 indicates a permanent redirect.");
        add("REST API","Easy","Which status code indicates authentication is required or invalid?","401","201","204","302","A","401 indicates an authentication challenge.");
        add("REST API","Easy","Which status code indicates access is forbidden?","403","200","201","304","A","403 indicates the server refuses access.");
        add("REST API","Easy","Which HTTP protocol version introduced multiplexed streams over one connection?","HTTP/1.0","HTTP/1.1","HTTP/2","FTP","C","HTTP/2 introduced stream multiplexing.");

        // ================= REST API - MEDIUM (15 MORE) =================
        add("REST API","Medium","Which method is safe and idempotent?","GET","POST","PATCH","CONNECT","A","GET is safe and idempotent.");
        add("REST API","Medium","Which method is idempotent by HTTP semantics?","POST","PUT","CONNECT","TRACE with side effects","B","PUT is defined as idempotent.");
        add("REST API","Medium","Which status code indicates a request is valid but cannot be processed due to a conflict?","409","200","301","503","A","409 indicates a conflict.");
        add("REST API","Medium","Which status code indicates the client sent too many requests?","429","201","204","302","A","429 indicates rate limiting.");
        add("REST API","Medium","Which status code indicates the server requires a precondition?","428","200","301","404","A","428 indicates Precondition Required.");
        add("REST API","Medium","Which header can carry an entity version for conditional requests?","ETag","Host","User-Agent","Accept-Language","A","ETag identifies a resource representation.");
        add("REST API","Medium","Which request header can prevent updates when a resource version changed?","If-Match","Content-Type","Accept","Cache-Control only","A","If-Match supports conditional requests.");
        add("REST API","Medium","Which HTTP status code indicates a not-modified cached representation?","304","200","201","500","A","304 indicates the cached representation remains valid.");
        add("REST API","Medium","What is pagination used for?","Dividing large result sets into smaller pages","Encrypting requests","Removing authentication","Changing HTTP methods","A","Pagination limits each response to a manageable subset.");
        add("REST API","Medium","What is the purpose of API versioning?","Managing changes to API contracts","Speeding up CPU clocks","Replacing JSON","Disabling HTTP","A","Versioning supports controlled API evolution.");
        add("REST API","Medium","Which HTTP header helps specify caching behavior?","Cache-Control","Host","Origin","Connection","A","Cache-Control defines caching directives.");
        add("REST API","Medium","Which property should a REST resource URI identify?","A resource","A Java method only","A database password","A server thread","A","URIs identify resources.");
        add("REST API","Medium","Which HTTP method is generally not safe because it changes server state?","GET","POST","HEAD","OPTIONS","B","POST can create or change server state.");
        add("REST API","Medium","What is CORS used for?","Controlling cross-origin browser access","Compressing JSON","Encrypting passwords","Database normalization","A","CORS controls cross-origin browser requests.");
        add("REST API","Medium","Which status code indicates a request was accepted but processing is incomplete?","202","201","204","404","A","202 Accepted indicates deferred processing.");

        // ================= REST API - HARD (15 MORE) =================
        add("REST API","Hard","Which HTTP method is both safe and idempotent?","GET","POST","PATCH","CONNECT","A","GET is safe and idempotent.");
        add("REST API","Hard","What is the key purpose of an idempotency key for POST requests?","Prevent duplicate processing on retries","Encrypt request data","Increase response size","Disable caching","A","An idempotency key helps avoid duplicate operations.");
        add("REST API","Hard","Which status code indicates a failed conditional request?","412","200","201","301","A","412 means Precondition Failed.");
        add("REST API","Hard","Which status code indicates a range request cannot be satisfied?","416","202","204","302","A","416 means Range Not Satisfiable.");
        add("REST API","Hard","Which status code indicates an unsupported media type?","415","401","404","503","A","415 means Unsupported Media Type.");
        add("REST API","Hard","What does HATEOAS provide in REST?","Links describing available next actions","Database passwords","A fixed server port","Automatic SQL generation","A","Hypermedia links guide client interactions.");
        add("REST API","Hard","Which content type identifies JSON?","application/json","text/html","image/png","application/xml only","A","application/json identifies JSON data.");
        add("REST API","Hard","What is the purpose of a reverse proxy before an API service?","Forward requests and provide intermediary capabilities","Compile Java classes","Replace HTTP status codes","Store entity objects only","A","Reverse proxies can route and manage incoming traffic.");
        add("REST API","Hard","Which security practice helps prevent replay of captured requests?","Nonce or timestamp validation","Disabling status codes","Using GET for all operations","Removing TLS","A","Nonces and timestamps can limit replay attacks.");
        add("REST API","Hard","Which protocol provides encryption for HTTP communication?","TLS","FTP","DNS","SMTP","A","TLS secures HTTP connections.");
        add("REST API","Hard","Which response header can advertise supported methods?","Allow","Host","ETag","Date","A","Allow lists methods supported by a resource.");
        add("REST API","Hard","What does the Vary response header indicate?","Which request headers affect representation selection","The server's CPU usage","The API version only","The database schema","A","Vary identifies headers used for representation selection.");
        add("REST API","Hard","Which status code is commonly used when a server is acting as a gateway and receives an invalid upstream response?","502","200","201","204","A","502 Bad Gateway indicates an invalid upstream response.");
        add("REST API","Hard","Which status code indicates a gateway timed out waiting for an upstream server?","504","301","400","401","A","504 Gateway Timeout indicates an upstream timeout.");
        add("REST API","Hard","What is the purpose of rate limiting?","Restricting request frequency","Changing resource identifiers","Disabling authentication","Removing response headers","A","Rate limiting controls request volume.");
        
    }

    private void add(
            String topic,
            String difficulty,
            String question,
            String a,
            String b,
            String c,
            String d,
            String answer,
            String explanation) {

        boolean exists =
                repository.existsByTopicIgnoreCaseAndDifficultyIgnoreCaseAndQuestionIgnoreCase(
                        topic, difficulty, question);

        if (!exists) {
            QuizQuestion quizQuestion = new QuizQuestion(
                    topic,
                    difficulty,
                    question,
                    a,
                    b,
                    c,
                    d,
                    answer,
                    explanation
            );

            repository.save(quizQuestion);
        }
    }
}