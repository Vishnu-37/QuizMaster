
package com.quizmaster.service;

import com.quizmaster.model.QuizQuestion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CppQuestionBank {

    private static final List<QuizQuestion> questions = new ArrayList<>();

    public static List<QuizQuestion> load() {

        if (!questions.isEmpty()) {
            return new ArrayList<>(questions);
        }

        // ROUND 1 - C++ BASICS
        add(1, "Which language is C++ based on?",
                "C", "Python", "Java", "JavaScript",
                "C", "C++ evolved from the C programming language.");

        add(1, "Who developed C++?",
                "Dennis Ritchie", "Bjarne Stroustrup", "James Gosling", "Guido van Rossum",
                "Bjarne Stroustrup", "Bjarne Stroustrup created C++.");

        add(1, "Which symbol ends most C++ statements?",
                ".", ";", ":", ",",
                ";", "A semicolon terminates most statements.");

        add(1, "Which header is commonly used for cout?",
                "<stdio.h>", "<iostream>", "<string>", "<math.h>",
                "<iostream>", "iostream provides standard input and output streams.");

        add(1, "Which function is the usual entry point?",
                "start()", "main()", "run()", "begin()",
                "main()", "Execution normally begins in main().");

        // ROUND 2 - VARIABLES AND DATA TYPES
        add(2, "Which type stores whole numbers?",
                "int", "float", "char", "bool",
                "int", "int stores integer values.");

        add(2, "Which type stores a single character?",
                "string", "char", "double", "bool",
                "char", "char represents a character.");

        add(2, "Which type stores true or false?",
                "int", "char", "bool", "float",
                "bool", "bool stores Boolean values.");

        add(2, "Which type generally provides more precision than float?",
                "char", "double", "bool", "short",
                "double", "double typically has greater precision than float.");

        add(2, "Which keyword declares a constant?",
                "var", "const", "static", "final",
                "const", "const prevents modification through that name.");

        // ROUND 3 - OPERATORS
        add(3, "Which operator performs addition?",
                "+", "-", "*", "/",
                "+", "The plus operator performs addition.");

        add(3, "What is the result of 10 % 3?",
                "1", "2", "3", "0",
                "1", "The remainder of 10 divided by 3 is 1.");

        add(3, "Which operator checks equality?",
                "=", "==", "!=", ">",
                "==", "The equality operator is ==.");

        add(3, "Which operator represents logical AND?",
                "&", "||", "&&", "!",
                "&&", "&& performs logical AND.");

        add(3, "What does ++ do?",
                "Decreases by one", "Increases by one", "Multiplies by two", "Divides by two",
                "Increases by one", "The increment operator increases a value by one.");

        // ROUND 4 - CONDITIONALS
        add(4, "Which statement checks a condition?",
                "if", "include", "using", "class",
                "if", "The if statement executes code when a condition is true.");

        add(4, "Which keyword provides an alternative condition?",
                "else", "break", "continue", "return",
                "else", "else handles the alternative branch.");

        add(4, "Which statement selects among multiple cases?",
                "for", "switch", "while", "do",
                "switch", "switch selects a matching case.");

        add(4, "Which keyword exits a switch case?",
                "skip", "stop", "break", "exit",
                "break", "break exits the switch statement.");

        add(4, "Which operator is used for a conditional expression?",
                "?:", "::", "->", "&&",
                "?:", "The conditional operator is also called the ternary operator.");

        // ROUND 5 - LOOPS
        add(5, "Which loop is commonly used when iterations are counted?",
                "if", "for", "switch", "class",
                "for", "A for loop is useful for counted iteration.");

        add(5, "Which loop checks its condition before execution?",
                "do-while", "while", "Both always execute once", "None",
                "while", "A while loop checks its condition before its body.");

        add(5, "Which loop executes its body at least once?",
                "for", "while", "do-while", "if",
                "do-while", "A do-while loop checks its condition after execution.");

        add(5, "Which keyword skips the current iteration?",
                "break", "continue", "return", "stop",
                "continue", "continue moves to the next iteration.");

        add(5, "Which keyword terminates a loop?",
                "continue", "break", "case", "const",
                "break", "break terminates the loop.");

        // ROUND 6 - FUNCTIONS
        add(6, "Which keyword specifies a function return type?",
                "void", "int", "Both can specify return types", "return",
                "Both can specify return types", "Functions can return int, void, and other types.");

        add(6, "What does void indicate?",
                "Returns an integer", "Returns a character", "Returns no value", "Creates a variable",
                "Returns no value", "void indicates that a function returns no value.");

        add(6, "What is function overloading?",
                "Deleting functions", "Same name with different parameter lists", "Calling a function twice",
                "Hiding functions",
                "Same name with different parameter lists",
                "Overloaded functions share a name but differ in parameters.");

        add(6, "Which keyword sends a value back from a function?",
                "break", "return", "continue", "using",
                "return", "return ends a function and may provide a value.");

        add(6, "What is recursion?",
                "A loop only", "A function calling itself", "A class declaration", "A header file",
                "A function calling itself", "Recursion occurs when a function calls itself.");

        // ROUND 7 - ARRAYS
        add(7, "What is the first index of a C++ array?",
                "1", "-1", "0", "2",
                "0", "Array indexing begins at zero.");

        add(7, "Which declaration creates an integer array of size 5?",
                "int a;", "int a[5];", "array int a;", "int[5] a;",
                "int a[5];", "int a[5] declares five integer elements.");

        add(7, "How many elements are in int a[10]?",
                "9", "10", "11", "5",
                "10", "The array has ten elements.");

        add(7, "Which header provides std::array?",
                "<vector>", "<array>", "<list>", "<map>",
                "<array>", "The array header provides std::array.");

        add(7, "Which container can resize dynamically?",
                "Built-in array", "std::vector", "int", "char",
                "std::vector", "std::vector can grow and shrink dynamically.");

        // ROUND 8 - STRINGS
        add(8, "Which header provides std::string?",
                "<string>", "<iostream>", "<cmath>", "<array>",
                "<string>", "The string header provides std::string.");

        add(8, "Which function returns string length?",
                "sizeOf()", "length()", "count()", "measure()",
                "length()", "std::string::length returns the number of characters.");

        add(8, "Which operator joins two strings?",
                "+", "-", "/", "%",
                "+", "The plus operator concatenates strings.");

        add(8, "Which method clears a string?",
                "remove()", "clear()", "delete()", "empty()",
                "clear()", "clear removes all characters from a string.");

        add(8, "Which method checks whether a string is empty?",
                "empty()", "clear()", "eraseAll()", "sizeOf()",
                "empty()", "empty returns true when the string has no characters.");

        // ROUND 9 - POINTERS
        add(9, "Which symbol declares a pointer?",
                "&", "*", "#", "%",
                "*", "The asterisk is used in pointer declarations.");

        add(9, "Which operator obtains an object's address?",
                "*", "&", "->", "::",
                "&", "The address-of operator is &.");

        add(9, "What is nullptr?",
                "An integer", "A null pointer value", "A character", "A loop",
                "A null pointer value", "nullptr represents a null pointer.");

        add(9, "Which operator accesses a member through a pointer?",
                ".", "->", "::", "%",
                "->", "The arrow operator accesses members through a pointer.");

        add(9, "What does dereferencing a pointer do?",
                "Gets the pointed-to value", "Deletes the variable", "Creates a class", "Ends a program",
                "Gets the pointed-to value", "Dereferencing accesses the object pointed to.");

        // ROUND 10 - OBJECT ORIENTED PROGRAMMING
        add(10, "Which keyword declares a class?",
                "object", "class", "structs", "define",
                "class", "The class keyword declares a class.");

        add(10, "Which keyword creates an object?",
                "newclass", "class", "No special keyword is required for an automatic object", "object",
                "No special keyword is required for an automatic object",
                "An automatic object can be declared using its class type.");

        add(10, "What is encapsulation?",
                "Combining data and methods with controlled access", "Deleting objects", "Repeating code",
                "Sorting values",
                "Combining data and methods with controlled access",
                "Encapsulation groups data and operations while controlling access.");

        add(10, "Which access specifier allows public access?",
                "private", "protected", "public", "hidden",
                "public", "public members are accessible wherever access rules permit.");

        add(10, "What is a constructor?",
                "A special member function for initialization", "A loop", "A header", "An operator",
                "A special member function for initialization", "A constructor initializes objects.");

        // ROUND 11 - INHERITANCE AND POLYMORPHISM
        add(11, "What is inheritance?",
                "Creating a class from another class", "Deleting a class", "Creating a loop", "Sorting objects",
                "Creating a class from another class", "Inheritance allows a derived class to reuse a base class.");

        add(11, "Which symbol separates a derived class from its base class?",
                ":", ";", ",", ".",
                ":", "A colon introduces the base class list.");

        add(11, "What is polymorphism?",
                "One interface with different implementations", "Only one variable", "Deleting methods", "A data type",
                "One interface with different implementations", "Polymorphism allows different forms of behavior.");

        add(11, "Which keyword supports runtime polymorphism?",
                "virtual", "static", "const", "friend",
                "virtual", "virtual enables dynamic dispatch when used appropriately.");

        add(11, "Which function is called when an object is destroyed?",
                "Constructor", "Destructor", "Main", "Operator",
                "Destructor", "A destructor performs object cleanup.");

        // ROUND 12 - CONSTRUCTORS AND OPERATORS
        add(12, "Can constructors be overloaded?",
                "Yes", "No", "Only once", "Only in templates",
                "Yes", "A class can have multiple constructors with different parameter lists.");

        add(12, "Which symbol identifies a destructor?",
                "~", "#", "@", "%",
                "~", "A destructor name begins with a tilde.");

        add(12, "What is operator overloading?",
                "Giving an operator behavior for user-defined types", "Removing an operator",
                "Changing compiler settings", "Creating loops",
                "Giving an operator behavior for user-defined types",
                "Operator overloading defines operator behavior for class or enumeration types.");

        add(12, "Which keyword prevents an overriding virtual function from being overridden further?",
                "final", "friend", "mutable", "extern",
                "final", "final prevents further overriding.");

        add(12, "What is a copy constructor used for?",
                "Initializing an object from another object of the same class", "Deleting an object", "Sorting arrays",
                "Reading files",
                "Initializing an object from another object of the same class",
                "A copy constructor initializes from another object.");

        // ROUND 13 - STL CONTAINERS
        add(13, "Which STL container stores unique sorted keys?",
                "vector", "set", "queue", "stack",
                "set", "std::set stores unique sorted keys.");

        add(13, "Which container stores key-value pairs?",
                "map", "vector", "stack", "array",
                "map", "std::map stores key-value pairs.");

        add(13, "Which container follows FIFO order?",
                "stack", "queue", "set", "map",
                "queue", "A queue follows first-in, first-out.");

        add(13, "Which container follows LIFO order?",
                "queue", "stack", "vector", "map",
                "stack", "A stack follows last-in, first-out.");

        add(13, "Which header provides std::vector?",
                "<vector>", "<map>", "<queue>", "<stack>",
                "<vector>", "The vector header provides std::vector.");

        // ROUND 14 - STL ALGORITHMS AND ITERATORS
        add(14, "Which header provides std::sort?",
                "<algorithm>", "<iostream>", "<string>", "<fstream>",
                "<algorithm>", "The algorithm header provides std::sort.");

        add(14, "Which function finds an element in a range?",
                "std::find", "std::sort", "std::swap", "std::copy_if",
                "std::find", "std::find searches a range for a value.");

        add(14, "What does an iterator represent?",
                "A way to access elements in a range", "A class constructor", "A file", "A loop condition",
                "A way to access elements in a range", "Iterators provide a common way to traverse ranges.");

        add(14, "Which function reverses a range?",
                "std::reverse", "std::sort", "std::find", "std::count",
                "std::reverse", "std::reverse reverses the order of elements in a range.");

        add(14, "Which algorithm counts matching values?",
                "std::count", "std::sort", "std::merge", "std::rotate",
                "std::count", "std::count counts matching elements.");

        // ROUND 15 - EXCEPTION HANDLING
        add(15, "Which keyword begins exception handling?",
                "try", "catch", "throw", "finally",
                "try", "The try block contains code that may throw exceptions.");

        add(15, "Which keyword handles an exception?",
                "try", "catch", "throw", "error",
                "catch", "A catch block handles a matching exception.");

        add(15, "Which keyword throws an exception?",
                "raise", "throw", "catch", "error",
                "throw", "throw signals an exception.");

        add(15, "Which standard exception indicates an invalid argument?",
                "std::invalid_argument", "std::bad_alloc", "std::out_of_range", "std::length_error",
                "std::invalid_argument", "std::invalid_argument represents an invalid argument.");

        add(15, "Which header declares standard exception classes?",
                "<stdexcept>", "<iostream>", "<array>", "<cstring>",
                "<stdexcept>", "stdexcept provides several standard exception types.");

        // ROUND 16 - FILE HANDLING
        add(16, "Which header provides file streams?",
                "<fstream>", "<iostream>", "<string>", "<vector>",
                "<fstream>", "fstream provides file stream classes.");

        add(16, "Which class is used to read from a file?",
                "ofstream", "ifstream", "iostream", "stringstream",
                "ifstream", "ifstream is used for file input.");

        add(16, "Which class is used to write to a file?",
                "ifstream", "ofstream", "istream", "cin",
                "ofstream", "ofstream is used for file output.");

        add(16, "Which method checks whether a stream is open?",
                "is_open()", "opened()", "check()", "exists()",
                "is_open()", "is_open checks whether the file stream is associated with an open file.");

        add(16, "Which function closes a file stream?",
                "finish()", "close()", "stop()", "end()",
                "close()", "close closes the associated file.");

        // ROUND 17 - TEMPLATES AND MODERN C++
        add(17, "Which keyword declares a template?",
                "template", "generic", "typename", "define",
                "template", "The template keyword introduces a template declaration.");

        add(17, "Which keyword can introduce a type template parameter?",
                "typename", "className", "type", "structType",
                "typename", "typename introduces a type template parameter.");

        add(17, "Which keyword creates a type alias?",
                "typedef", "alias", "rename", "using",
                "using", "using can declare a type alias.");

        add(17, "Which feature automatically deduces a variable's type?",
                "auto", "static", "extern", "register",
                "auto", "auto enables type deduction.");

        add(17, "Which pointer type expresses exclusive ownership?",
                "std::weak_ptr", "std::unique_ptr", "std::shared_ptr", "void*",
                "std::unique_ptr", "unique_ptr represents exclusive ownership.");

        // ROUND 18 - MEMORY AND SMART POINTERS
        add(18, "Which operator allocates a single object dynamically?",
                "malloc", "new", "create", "alloc",
                "new", "new allocates and initializes an object.");

        add(18, "Which operator releases memory allocated by scalar new?",
                "free", "delete", "remove", "clear",
                "delete", "delete releases an object allocated with scalar new.");

        add(18, "Which smart pointer uses reference counting for shared ownership?",
                "std::unique_ptr", "std::shared_ptr", "std::weak_ptr", "std::auto_ptr",
                "std::shared_ptr", "shared_ptr manages shared ownership with reference counting.");

        add(18, "Which smart pointer does not own the object it observes?",
                "std::shared_ptr", "std::unique_ptr", "std::weak_ptr", "std::vector",
                "std::weak_ptr", "weak_ptr observes an object managed by shared_ptr.");

        add(18, "What does RAII associate resource lifetime with?",
                "Object lifetime", "Loop lifetime", "Compiler version", "File name",
                "Object lifetime", "RAII ties resource management to object lifetime.");

        // ROUND 19 - ADVANCED C++
        add(19, "Which keyword explicitly requests an overriding function?",
                "override", "virtual", "final", "friend",
                "override", "override asks the compiler to verify that a virtual function is overridden.");

        add(19, "Which cast is intended for well-defined conversions between related class pointers?",
                "static_cast", "reinterpret_cast", "const_cast", "dynamic_cast",
                "dynamic_cast", "dynamic_cast supports checked conversions in polymorphic class hierarchies.");

        add(19, "Which keyword declares a compile-time constant expression?",
                "constexpr", "const", "static", "volatile",
                "constexpr", "constexpr enables constant expressions when requirements are met.");

        add(19, "Which feature allows a lambda to capture local variables?",
                "Capture clause", "Inheritance clause", "Namespace clause", "Template clause",
                "Capture clause", "The lambda capture clause specifies captured variables.");

        add(19, "Which standard library facility represents an optional value?",
                "std::optional", "std::vector", "std::thread", "std::tuple",
                "std::optional", "std::optional represents a value that may be absent.");

        // ROUND 20 - EXPERT CHALLENGE
        add(20, "Which C++ feature provides compile-time polymorphism?",
                "Templates", "Virtual functions", "Dynamic casting", "Runtime type identification",
                "Templates", "Templates provide compile-time generic programming.");

        add(20, "Which keyword prevents a function from throwing exceptions?",
                "noexcept", "throw", "catch", "final",
                "noexcept", "noexcept declares that a function does not throw exceptions.");

        add(20, "Which standard facility can launch asynchronous work?",
                "std::async", "std::sort", "std::find", "std::array",
                "std::async", "std::async can run a function asynchronously.");

        add(20, "Which header provides std::variant?",
                "<variant>", "<optional>", "<tuple>", "<any>",
                "<variant>", "The variant header provides std::variant.");

        add(20, "Which feature enables compile-time branching in templates?",
                "if constexpr", "switch constexpr", "static loop", "const switch",
                "if constexpr", "if constexpr discards non-selected branches during compile-time evaluation.");

        return new ArrayList<>(questions);
    }

    private static void add(
            int round,
            String question,
            String option1,
            String option2,
            String option3,
            String option4,
            String correctAnswer,
            String explanation) {

        List<String> options = Arrays.asList(
                option1,
                option2,
                option3,
                option4);

        QuizQuestion quizQuestion = new QuizQuestion(
                question,
                options,
                correctAnswer,
                explanation,
                getDifficulty(round),
                "C++",
                round);

        questions.add(quizQuestion);
    }

    private static String getDifficulty(int round) {

        if (round <= 5) {
            return "Beginner";
        }

        if (round <= 10) {
            return "Intermediate";
        }

        if (round <= 15) {
            return "Advanced";
        }

        return "Expert";
    }
}
