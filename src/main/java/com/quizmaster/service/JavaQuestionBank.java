package com.quizmaster.service;

import com.quizmaster.model.QuizQuestion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JavaQuestionBank {

    private static final List<QuizQuestion> questions = new ArrayList<>();

    private static void add(
            int round,
            String question,
            String a,
            String b,
            String c,
            String d,
            String answer,
            String explanation) {

        String difficulty;

        if (round <= 5) {
            difficulty = "BEGINNER";
        } else if (round <= 10) {
            difficulty = "INTERMEDIATE";
        } else if (round <= 15) {
            difficulty = "ADVANCED";
        } else {
            difficulty = "EXPERT";
        }

        questions.add(new QuizQuestion(
                question,
                Arrays.asList(a, b, c, d),
                answer,
                explanation,
                difficulty,
                "Java",
                round));
    }

    public static List<QuizQuestion> load() {

        if (!questions.isEmpty()) {
            return new ArrayList<>(questions);
        }

        // ROUND 1 - JAVA FUNDAMENTALS

        add(1, "Who developed Java?",
                "James Gosling", "Dennis Ritchie", "Bjarne Stroustrup", "Guido van Rossum",
                "James Gosling", "James Gosling led the development of Java at Sun Microsystems.");

        add(1, "Which keyword is used to define a class in Java?",
                "class", "Class", "define", "struct",
                "class", "The class keyword declares a class in Java.");

        add(1, "Which method is the entry point of a standard Java application?",
                "start()", "main()", "run()", "execute()",
                "main()", "The main method is the standard entry point of a Java application.");

        add(1, "Which extension is used for Java source files?",
                ".class", ".java", ".js", ".jar",
                ".java", "Java source files use the .java extension.");

        add(1, "Which company originally developed Java?",
                "Microsoft", "Sun Microsystems", "Google", "IBM",
                "Sun Microsystems", "Java was originally developed by Sun Microsystems.");

        // ROUND 2 - DATA TYPES AND VARIABLES

        add(2, "Which of the following is a primitive data type in Java?",
                "String", "Integer", "int", "ArrayList",
                "int", "int is a primitive data type in Java.");

        add(2, "What is the size of an int in Java?",
                "8 bits", "16 bits", "32 bits", "64 bits",
                "32 bits", "An int occupies 32 bits in Java.");

        add(2, "Which data type stores true or false values?",
                "int", "boolean", "char", "double",
                "boolean", "The boolean type stores true or false.");

        add(2, "Which keyword declares a constant variable in Java?",
                "static", "final", "const", "constant",
                "final", "The final keyword prevents reassignment of a variable.");

        add(2, "Which is the correct declaration of a character variable?",
                "char grade = 'A';", "character grade = 'A';", "String grade = 'A';", "char grade = \"A\";",
                "char grade = 'A';", "A char variable uses single quotes around a character.");

        // ROUND 3 - OPERATORS

        add(3, "Which operator is used for multiplication?",
                "+", "-", "*", "/",
                "*", "The * operator performs multiplication.");

        add(3, "What is the result of 10 % 3?",
                "0", "1", "2", "3",
                "1", "The modulus operator returns the remainder.");

        add(3, "Which operator checks equality between two values?",
                "=", "==", "!=", "===",
                "==", "The == operator checks equality.");

        add(3, "Which operator represents logical AND?",
                "||", "!", "&&", "&",
                "&&", "The && operator performs logical AND.");

        add(3, "What is the result of 5 + 2 * 3?",
                "21", "11", "15", "13",
                "11", "Multiplication has higher precedence than addition.");

        // ROUND 4 - CONDITIONAL STATEMENTS

        add(4, "Which statement is used for decision-making?",
                "if", "import", "package", "break",
                "if", "The if statement executes code based on a condition.");

        add(4, "Which keyword provides an alternative when an if condition is false?",
                "when", "else", "otherwise", "default",
                "else", "The else block runs when the if condition is false.");

        add(4, "Which statement is useful for selecting among multiple cases?",
                "for", "switch", "while", "continue",
                "switch", "The switch statement selects a matching case.");

        add(4, "Which keyword terminates a switch case?",
                "stop", "exit", "break", "return",
                "break", "The break statement exits the switch case.");

        add(4, "Which operator is called the conditional or ternary operator?",
                "?:", "::", "??", "->",
                "?:", "The ?: operator evaluates a condition and selects one of two values.");

        // ROUND 5 - LOOPS

        add(5, "Which loop executes at least once?",
                "for", "while", "do-while", "enhanced for",
                "do-while", "A do-while loop checks its condition after executing the body.");

        add(5, "Which loop is commonly used when the number of iterations is known?",
                "for", "while", "do-while", "switch",
                "for", "A for loop is commonly used for a known number of iterations.");

        add(5, "Which keyword skips the current loop iteration?",
                "break", "continue", "return", "skip",
                "continue", "The continue keyword moves to the next iteration.");

        add(5, "Which keyword immediately exits a loop?",
                "continue", "next", "break", "pass",
                "break", "The break keyword terminates the loop.");

        add(5, "What is the output of for(int i=0; i<3; i++) System.out.print(i);?",
                "123", "012", "0123", "321",
                "012", "The loop prints 0, then 1, then 2.");

        // ROUND 6 - METHODS

        add(6, "Which keyword is used to return a value from a method?",
                "give", "return", "send", "value",
                "return", "The return keyword sends a value back to the caller.");

        add(6, "What is method overloading?",
                "Using multiple classes", "Same method name with different parameters",
                "Using multiple packages", "Creating multiple objects",
                "Same method name with different parameters",
                "Method overloading allows methods to share a name but have different parameter lists.");

        add(6, "Which keyword is used to pass arguments to a method?",
                "No special keyword is required", "argument", "parameter", "pass",
                "No special keyword is required",
                "Arguments are supplied directly when calling a method.");

        add(6, "What is the return type of a method that returns nothing?",
                "null", "empty", "void", "none",
                "void", "The void keyword indicates that a method does not return a value.");

        add(6, "Can a Java method call another method?",
                "Yes", "No", "Only static methods", "Only private methods",
                "Yes", "Java methods can call other accessible methods.");

        // ROUND 7 - ARRAYS

        add(7, "How do you declare an integer array?",
                "int arr[];", "array int arr;", "int arr();", "Integer arr{};",
                "int arr[];", "int arr[]; is a valid Java array declaration.");

        add(7, "What is the index of the first element in a Java array?",
                "1", "-1", "0", "Depends on the array",
                "0", "Java arrays use zero-based indexing.");

        add(7, "Which property gives the size of an array?",
                "size()", "length", "count()", "capacity",
                "length", "An array uses the length property.");

        add(7, "What happens when an array is accessed using an invalid index?",
                "It returns null", "ArrayIndexOutOfBoundsException",
                "It returns zero", "The array grows automatically",
                "ArrayIndexOutOfBoundsException",
                "An invalid array index causes an ArrayIndexOutOfBoundsException.");

        add(7, "Which is a valid way to create an array of five integers?",
                "int[] a = new int[5];", "int a = new int(5);",
                "array a = 5;", "int[5] a;",
                "int[] a = new int[5];",
                "The new int[5] expression creates an integer array of length five.");

        // ROUND 8 - STRINGS

        add(8, "Which class represents an immutable sequence of characters?",
                "String", "StringBuilder", "StringBuffer", "Character",
                "String", "String objects are immutable in Java.");

        add(8, "Which method returns the length of a String?",
                "size()", "length()", "count()", "getSize()",
                "length()", "The length() method returns the number of characters.");

        add(8, "Which method compares the contents of two strings?",
                "==", "compare()", "equals()", "same()",
                "equals()", "The equals() method compares string contents.");

        add(8, "Which class allows mutable strings?",
                "String", "StringBuilder", "Integer", "Character",
                "StringBuilder", "StringBuilder allows modification without creating a new string for every change.");

        add(8, "Which method converts a string to uppercase?",
                "upper()", "toUpperCase()", "uppercase()", "makeUpper()",
                "toUpperCase()", "The toUpperCase() method converts letters to uppercase.");

        // ROUND 9 - OBJECT-ORIENTED PROGRAMMING

        add(9, "Which concept combines data and methods into a single unit?",
                "Inheritance", "Encapsulation", "Polymorphism", "Abstraction",
                "Encapsulation", "Encapsulation bundles data and related methods inside a class.");

        add(9, "Which keyword creates an object?",
                "class", "new", "this", "object",
                "new", "The new keyword creates an object.");

        add(9, "Which concept allows one class to acquire another class's properties?",
                "Encapsulation", "Inheritance", "Compilation", "Overloading",
                "Inheritance", "Inheritance allows a class to reuse members of another class.");

        add(9, "Which keyword refers to the current object?",
                "super", "self", "this", "current",
                "this", "The this keyword refers to the current object.");

        add(9, "What is a constructor?",
                "A method that destroys objects", "A special member used to initialize objects",
                "A package", "A loop",
                "A special member used to initialize objects",
                "A constructor initializes an object when it is created.");

        // ROUND 10 - INHERITANCE AND POLYMORPHISM

        add(10, "Which keyword is used for class inheritance?",
                "implements", "extends", "inherits", "super",
                "extends", "A Java class uses extends to inherit another class.");

        add(10, "Which keyword calls a parent class constructor?",
                "this", "parent", "super", "base",
                "super", "The super keyword can invoke a superclass constructor.");

        add(10, "What is method overriding?",
                "Defining a method with different parameters",
                "Redefining an inherited method in a subclass",
                "Deleting a method", "Creating a constructor",
                "Redefining an inherited method in a subclass",
                "Overriding provides a subclass-specific implementation of an inherited method.");

        add(10, "Which annotation indicates that a method overrides a superclass method?",
                "@Inherited", "@Override", "@Overload", "@Super",
                "@Override", "The Override annotation identifies an overriding method.");

        add(10, "Which feature allows the same reference type to represent different object forms?",
                "Polymorphism", "Compilation", "Iteration", "Serialization",
                "Polymorphism",
                "Polymorphism allows one reference type to work with different object implementations.");

        // ROUND 11 - ABSTRACT CLASSES AND INTERFACES

        add(11, "Which keyword declares an abstract class?",
                "virtual", "abstract", "interface", "static",
                "abstract", "The abstract keyword declares an abstract class or method.");

        add(11, "Which keyword is used when a class implements an interface?",
                "extends", "implements", "inherits", "interface",
                "implements", "A class uses implements to provide an interface implementation.");

        add(11, "Can an interface contain abstract methods?",
                "Yes", "No", "Only constructors", "Only private fields",
                "Yes", "Interfaces can declare abstract methods.");

        add(11, "Can an abstract class have a constructor?",
                "Yes", "No", "Only private constructors", "Only static constructors",
                "Yes", "An abstract class can have constructors used during subclass initialization.");

        add(11, "Which access level allows access only within the same class?",
                "public", "protected", "private", "default",
                "private", "Private members are accessible only within their declaring class.");

        // ROUND 12 - EXCEPTION HANDLING

        add(12, "Which block handles an exception?",
                "try", "catch", "throw", "final",
                "catch", "The catch block handles exceptions thrown from the associated try block.");

        add(12, "Which block normally executes whether an exception occurs or not?",
                "catch", "finally", "throw", "throws",
                "finally", "The finally block is generally used for cleanup.");

        add(12, "Which keyword explicitly throws an exception?",
                "throws", "throw", "catch", "exception",
                "throw", "The throw keyword explicitly throws an exception object.");

        add(12, "Which is an unchecked exception?",
                "IOException", "SQLException", "NullPointerException", "ClassNotFoundException",
                "NullPointerException", "NullPointerException is a runtime, unchecked exception.");

        add(12, "Which superclass is the root of Java's exception hierarchy?",
                "Exception", "Throwable", "RuntimeException", "Error",
                "Throwable", "Throwable is the top-level superclass for exceptions and errors.");

        // ROUND 13 - COLLECTIONS FRAMEWORK

        add(13, "Which collection does not allow duplicate elements?",
                "List", "Set", "ArrayList", "LinkedList",
                "Set", "A Set does not allow duplicate elements.");

        add(13, "Which collection maintains insertion order and allows duplicates?",
                "Set", "List", "TreeSet", "HashSet",
                "List", "A List maintains element order and allows duplicates.");

        add(13, "Which class implements a resizable array?",
                "HashMap", "ArrayList", "HashSet", "TreeMap",
                "ArrayList", "ArrayList is a resizable-array implementation of List.");

        add(13, "Which interface stores key-value pairs?",
                "List", "Set", "Map", "Queue",
                "Map", "The Map interface stores mappings between keys and values.");

        add(13, "Which collection follows the FIFO principle?",
                "Stack", "Queue", "Set", "Map",
                "Queue", "A queue generally follows First In, First Out.");

        // ROUND 14 - GENERICS AND WRAPPER CLASSES

        add(14, "What is the main purpose of generics?",
                "Improve type safety", "Increase screen resolution",
                "Replace classes", "Create database tables",
                "Improve type safety", "Generics provide compile-time type checking for parameterized types.");

        add(14, "Which wrapper class corresponds to primitive int?",
                "Double", "Integer", "Character", "Long",
                "Integer", "Integer is the wrapper class for int.");

        add(14, "What is autoboxing?",
                "Converting an object into a string",
                "Automatic conversion of a primitive to its wrapper object",
                "Deleting an object", "Creating an array",
                "Automatic conversion of a primitive to its wrapper object",
                "Autoboxing automatically converts a primitive value into its wrapper type.");

        add(14, "Which symbol is commonly used to declare a generic type parameter?",
                "#", "@", "T", "$",
                "T", "T is a conventional name for a generic type parameter.");

        add(14, "Which class represents an optional value that may be absent?",
                "Optional", "Nullable", "MaybeValue", "Empty",
                "Optional", "Optional represents a value that may or may not be present.");

        // ROUND 15 - MULTITHREADING

        add(15, "Which method starts a new thread?",
                "run()", "start()", "execute()", "begin()",
                "start()", "Calling start() schedules a new thread to execute its run method.");

        add(15, "Which interface can be implemented to define a task for a thread?",
                "Runnable", "Serializable", "Comparable", "Cloneable",
                "Runnable", "Runnable defines a task through its run() method.");

        add(15, "Which method pauses the current thread temporarily?",
                "wait()", "sleep()", "stop()", "pause()",
                "sleep()", "Thread.sleep() pauses the current thread for a specified duration.");

        add(15, "What does synchronization help prevent?",
                "Compilation", "Race conditions", "Garbage collection", "Inheritance",
                "Race conditions", "Synchronization controls access to shared resources.");

        add(15, "Which method waits for another thread to finish?",
                "sleep()", "join()", "waitFor()", "finish()",
                "join()", "The join() method waits for a thread to terminate.");

        // ROUND 16 - FILE HANDLING AND I/O

        add(16, "Which package provides many basic input and output classes?",
                "java.util", "java.io", "java.net", "java.sql",
                "java.io", "The java.io package provides traditional input and output classes.");

        add(16, "Which class can read character data from a file?",
                "FileReader", "FileOutputStream", "PrintWriter", "File",
                "FileReader", "FileReader reads character data from a file.");

        add(16, "Which class is commonly used to write character data to a file?",
                "FileReader", "FileWriter", "Scanner", "InputStream",
                "FileWriter", "FileWriter writes character data to a file.");

        add(16, "Which interface represents a resource that can be closed?",
                "Runnable", "AutoCloseable", "Serializable", "Comparable",
                "AutoCloseable", "AutoCloseable allows resources to be closed automatically with try-with-resources.");

        add(16, "Which keyword is used to import a package or class?",
                "include", "using", "import", "package",
                "import", "The import statement makes types available by their simple names.");

        // ROUND 17 - JAVA 8 FEATURES

        add(17, "Which feature was introduced in Java 8?",
                "Lambda expressions", "Modules", "Records", "Virtual threads",
                "Lambda expressions", "Lambda expressions were introduced in Java 8.");

        add(17, "Which symbol is used in a lambda expression?",
                "->", "::", "=>", "<-",
                "->", "The arrow operator separates lambda parameters from the body.");

        add(17, "Which interface represents a function that accepts one argument and returns a result?",
                "Consumer", "Supplier", "Function", "Runnable",
                "Function", "Function<T,R> accepts a value of type T and produces a result of type R.");

        add(17, "Which method reference syntax uses a double colon?",
                "object->method", "object::method", "object.method()", "object#method",
                "object::method", "The double-colon operator is used for method references.");

        add(17, "Which Stream operation transforms each element?",
                "filter()", "map()", "count()", "forEach()",
                "map()", "The map operation transforms stream elements.");

        // ROUND 18 - ADVANCED JAVA

        add(18, "What is reflection in Java?",
                "Changing source code automatically",
                "Inspecting classes and members at runtime",
                "Creating database indexes", "Running a loop backward",
                "Inspecting classes and members at runtime",
                "Reflection allows inspection and interaction with classes at runtime.");

        add(18, "Which class is commonly used to load a class dynamically by name?",
                "Object", "ClassLoader", "Thread", "Runtime",
                "ClassLoader", "ClassLoader loads Java classes dynamically.");

        add(18, "What is serialization?",
                "Converting an object into a byte stream",
                "Converting a string into an integer",
                "Deleting an object", "Compiling a class",
                "Converting an object into a byte stream",
                "Serialization converts an object's state into a byte stream.");

        add(18, "Which interface traditionally marks a class as serializable?",
                "Runnable", "Serializable", "Cloneable", "Comparable",
                "Serializable", "The Serializable interface marks a class as supporting Java serialization.");

        add(18, "Which keyword prevents a field from being serialized by default?",
                "static", "final", "transient", "volatile",
                "transient", "Transient fields are skipped by default Java serialization.");

        // ROUND 19 - JVM AND MEMORY MANAGEMENT

        add(19, "What does JVM stand for?",
                "Java Variable Machine", "Java Virtual Machine",
                "Java Verified Module", "Joint Virtual Memory",
                "Java Virtual Machine", "JVM stands for Java Virtual Machine.");

        add(19, "Which memory area stores objects created at runtime?",
                "Stack", "Heap", "Method parameters", "CPU register",
                "Heap", "Objects are generally allocated in the heap.");

        add(19, "What is garbage collection?",
                "Manual deletion of source files",
                "Automatic reclamation of memory from unreachable objects",
                "Compilation of classes", "Thread scheduling",
                "Automatic reclamation of memory from unreachable objects",
                "Garbage collection reclaims memory occupied by objects that are no longer reachable.");

        add(19, "Which keyword can prevent a variable from being cached across threads?",
                "transient", "volatile", "native", "strictfp",
                "volatile", "Volatile provides visibility guarantees for reads and writes of a field across threads.");

        add(19, "Which tool converts Java source code into bytecode?",
                "java", "javac", "javadoc", "jar",
                "javac", "The javac compiler converts Java source files into bytecode.");

        // ROUND 20 - EXPERT JAVA

        add(20, "Which Java feature allows a class to be declared as a record?",
                "A compact way to declare data-carrier classes",
                "A replacement for interfaces",
                "A thread management feature",
                "A database connection feature",
                "A compact way to declare data-carrier classes",
                "Records provide a concise syntax for classes primarily used to carry data.");

        add(20, "Which keyword is used to define a sealed class?",
                "restricted", "sealed", "finalized", "locked",
                "sealed", "The sealed keyword restricts which classes may extend or implement a type.");

        add(20, "Which feature allows pattern matching in a switch expression in modern Java?",
                "Pattern matching for switch",
                "Method overloading",
                "Array cloning",
                "Serialization",
                "Pattern matching for switch",
                "Modern Java supports pattern matching in switch constructs.");

        add(20, "Which interface is the parent of all Java interfaces and classes?",
                "Class", "Object", "Base", "Root",
                "Object",
                "Every Java class ultimately inherits from Object. Interfaces do not extend Object directly.");

        add(20, "What is the main purpose of the Java module system?",
                "To organize code into named modules with explicit dependencies",
                "To replace the JVM",
                "To remove packages",
                "To eliminate classes",
                "To organize code into named modules with explicit dependencies",
                "The Java Platform Module System organizes applications into modules with explicit dependencies and exports.");

        return new ArrayList<>(questions);
    }
}