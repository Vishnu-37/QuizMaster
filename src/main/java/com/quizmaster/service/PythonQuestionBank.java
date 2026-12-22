package com.quizmaster.service;

import com.quizmaster.model.QuizQuestion;
import java.util.ArrayList;
import java.util.List;

public class PythonQuestionBank {

    private static final List<QuizQuestion> questions = new ArrayList<>();

    private static void add(int round, String question,
            String a, String b, String c, String d,
            String answer, String explanation) {

        String difficulty;

        if (round <= 5)
            difficulty = "BEGINNER";
        else if (round <= 10)
            difficulty = "INTERMEDIATE";
        else if (round <= 15)
            difficulty = "ADVANCED";
        else
            difficulty = "EXPERT";

        questions.add(new QuizQuestion(
                question,
                List.of(a, b, c, d),
                answer,
                explanation,
                difficulty,
                "Python",
                round));
    }

    public static List<QuizQuestion> load() {

        if (!questions.isEmpty()) {
            return new ArrayList<>(questions);
        }

        // ROUND 1 - PYTHON BASICS

        add(1, "Which keyword is used to define a function?",
                "func", "def", "function", "define",
                "def", "The def keyword defines a function.");

        add(1, "Which symbol starts a comment in Python?",
                "//", "#", "/*", "--",
                "#", "The hash symbol starts a single-line comment.");

        add(1, "Which function displays output?",
                "input()", "print()", "display()", "show()",
                "print()", "The print() function displays output.");

        add(1, "Which extension is used for Python files?",
                ".java", ".py", ".python", ".pt",
                ".py", "Python source files normally use the .py extension.");

        add(1, "Who created Python?",
                "James Gosling", "Dennis Ritchie", "Guido van Rossum", "Bjarne Stroustrup",
                "Guido van Rossum", "Guido van Rossum created Python.");

        // ROUND 2 - VARIABLES AND DATA TYPES

        add(2, "Which data type stores True or False?",
                "int", "str", "bool", "float",
                "bool", "The bool type stores True or False.");

        add(2, "Which function identifies an object's type?",
                "type()", "typeof()", "check()", "datatype()",
                "type()", "The type() function returns an object's type.");

        add(2, "Which data type stores decimal numbers?",
                "int", "float", "str", "bool",
                "float", "The float type represents floating-point numbers.");

        add(2, "Which assignment is valid in Python?",
                "2name = 5", "name = 5", "class = 5", "name-value = 5",
                "name = 5", "Variable names cannot start with digits or use reserved keywords.");

        add(2, "Which value represents the absence of a value?",
                "0", "False", "None", "Empty",
                "None", "None represents the absence of a value.");

        // ROUND 3 - OPERATORS AND EXPRESSIONS

        add(3, "What is the result of 10 // 3?",
                "3.33", "3", "1", "4",
                "3", "The // operator performs floor division.");

        add(3, "Which operator calculates a power?",
                "^", "**", "//", "%",
                "**", "The ** operator performs exponentiation.");

        add(3, "Which operator checks equality?",
                "=", "==", "!=", "===",
                "==", "The == operator compares two values.");

        add(3, "What is the result of 10 % 4?",
                "1", "2", "3", "4",
                "2", "The modulus operator returns the remainder.");

        add(3, "Which operator represents logical AND?",
                "&", "and", "&&", "AND",
                "and", "Python uses the and keyword for logical AND.");

        // ROUND 4 - CONDITIONAL STATEMENTS

        add(4, "Which keyword checks a condition?",
                "if", "check", "when", "condition",
                "if", "The if statement executes code when a condition is true.");

        add(4, "Which keyword provides an alternative condition?",
                "otherwise", "elif", "else if", "elseif",
                "elif", "The elif keyword checks another condition.");

        add(4, "Which keyword handles the final alternative branch?",
                "elif", "finally", "else", "default",
                "else", "The else block executes when preceding conditions are false.");

        add(4, "What is the output of bool(0)?",
                "True", "False", "None", "0",
                "False", "Zero is a falsy value in Python.");

        add(4, "Which operator checks whether a value belongs to a sequence?",
                "is", "in", "==", "has",
                "in", "The in operator checks membership.");

        // ROUND 5 - LOOPS

        add(5, "Which loop iterates over a sequence?",
                "repeat", "for", "loop", "foreach",
                "for", "The for loop iterates over iterable objects.");

        add(5, "Which loop repeats while a condition is true?",
                "for", "while", "repeat", "do",
                "while", "A while loop continues while its condition remains true.");

        add(5, "Which keyword terminates a loop?",
                "stop", "break", "exit", "skip",
                "break", "The break statement terminates the nearest loop.");

        add(5, "Which keyword skips the current iteration?",
                "pass", "break", "continue", "skip",
                "continue", "The continue statement moves to the next iteration.");

        add(5, "What does range(5) generate?",
                "1 to 5", "0 to 4", "0 to 5", "1 to 4",
                "0 to 4", "range(5) generates integers from 0 through 4.");

        // ROUND 6 - FUNCTIONS

        add(6, "Which keyword returns a value from a function?",
                "send", "return", "output", "yield",
                "return", "The return statement sends a result to the caller.");

        add(6, "What is a parameter?",
                "A function name", "A variable in a function definition",
                "A loop", "A module",
                "A variable in a function definition",
                "Parameters receive values passed to a function.");

        add(6, "Which syntax defines a function with no parameters?",
                "def test:", "def test():", "function test()", "test def()",
                "def test():", "A function definition uses def followed by parentheses and a colon.");

        add(6, "What is a lambda function?",
                "A named class", "An anonymous function",
                "A loop", "A module",
                "An anonymous function", "Lambda expressions create small anonymous functions.");

        add(6, "What does a function return if no return statement is used?",
                "0", "False", "None", "Empty string",
                "None", "Python functions return None by default.");

        // ROUND 7 - LISTS AND TUPLES

        add(7, "Which brackets create a list?",
                "()", "{}", "[]", "<>",
                "[]", "Square brackets create a list.");

        add(7, "Which collection is immutable?",
                "List", "Tuple", "Set", "Dictionary",
                "Tuple", "Tuples cannot be modified after creation.");

        add(7, "Which method adds an element to a list?",
                "add()", "append()", "insertEnd()", "push()",
                "append()", "append() adds an element to the end of a list.");

        add(7, "What is the index of the first list element?",
                "1", "0", "-1", "2",
                "0", "Python sequences use zero-based indexing.");

        add(7, "Which method sorts a list in place?",
                "sort()", "sortedIn()", "order()", "arrange()",
                "sort()", "The list sort() method sorts the list in place.");

        // ROUND 8 - STRINGS

        add(8, "Which method converts a string to uppercase?",
                "upper()", "uppercase()", "toUpper()", "capitalizeAll()",
                "upper()", "upper() returns an uppercase version of a string.");

        add(8, "Which method removes surrounding whitespace?",
                "delete()", "strip()", "trim()", "remove()",
                "strip()", "strip() removes leading and trailing whitespace.");

        add(8, "Which operator joins two strings?",
                "*", "+", "&", "%",
                "+", "The + operator concatenates strings.");

        add(8, "Which notation accesses the last character?",
                "text[0]", "text[-1]", "text[1]", "text[last]",
                "text[-1]", "Negative index -1 accesses the last element.");

        add(8, "Which method splits a string into a list?",
                "divide()", "split()", "separate()", "partitionAll()",
                "split()", "split() divides a string into a list of substrings.");

        // ROUND 9 - DICTIONARIES AND SETS

        add(9, "Which structure stores key-value pairs?",
                "List", "Tuple", "Dictionary", "Set",
                "Dictionary", "A dictionary stores values associated with unique keys.");

        add(9, "Which method returns dictionary keys?",
                "values()", "keys()", "items()", "getkeys()",
                "keys()", "The keys() method returns a view of dictionary keys.");

        add(9, "Which collection stores unique elements?",
                "List", "Tuple", "Set", "String",
                "Set", "A set contains unique elements.");

        add(9, "Which method removes an item from a set?",
                "remove()", "delete()", "erase()", "discardAll()",
                "remove()", "remove() removes a specified element from a set.");

        add(9, "How do you access dictionary value using key 'name'?",
                "dict.name", "dict['name']", "dict(name)", "dict->name",
                "dict['name']", "Square brackets access dictionary values by key.");

        // ROUND 10 - MODULES AND PACKAGES

        add(10, "Which keyword imports a module?",
                "include", "import", "using", "require",
                "import", "The import keyword makes module functionality available.");

        add(10, "Which module provides mathematical functions?",
                "random", "math", "os", "sys",
                "math", "The math module provides mathematical functions.");

        add(10, "Which module generates random numbers?",
                "math", "random", "time", "statistics",
                "random", "The random module provides random number generation.");

        add(10, "Which statement imports only sqrt from math?",
                "import math.sqrt", "from math import sqrt",
                "include sqrt", "using math.sqrt",
                "from math import sqrt",
                "This syntax imports a specific name from a module.");

        add(10, "What is __name__ equal to when a file runs directly?",
                "'module'", "'main'", "'__main__'", "'Python'",
                "'__main__'", "Python sets __name__ to __main__ for the directly executed module.");

        // ROUND 11 - OBJECT ORIENTED PROGRAMMING

        add(11, "Which keyword defines a class?",
                "object", "class", "struct", "define",
                "class", "The class keyword defines a class.");

        add(11, "Which method initializes an instance?",
                "__start__", "__init__", "__main__", "__create__",
                "__init__", "__init__ is commonly used to initialize new instances.");

        add(11, "What does self represent?",
                "Parent class", "Current instance", "Module", "Global variable",
                "Current instance", "self refers to the current instance by convention.");

        add(11, "Which syntax creates an object?",
                "obj = Class()", "obj = new Class",
                "Class.create", "object Class",
                "obj = Class()", "Calling the class creates an instance.");

        add(11, "Which concept hides internal implementation details?",
                "Abstraction", "Iteration", "Compilation", "Importing",
                "Abstraction", "Abstraction exposes essential features while hiding implementation details.");

        // ROUND 12 - INHERITANCE AND POLYMORPHISM

        add(12, "How does a class inherit from Parent?",
                "class Child extends Parent:",
                "class Child(Parent):",
                "inherit Child Parent",
                "class Child -> Parent:",
                "class Child(Parent):",
                "A parent class is specified inside the child's parentheses.");

        add(12, "Which function checks whether an object belongs to a class?",
                "typecheck()", "isinstance()", "checktype()", "belongs()",
                "isinstance()", "isinstance() checks an object's type or inheritance relationship.");

        add(12, "What is method overriding?",
                "Deleting a method", "Redefining inherited method behavior",
                "Creating a variable", "Importing a class",
                "Redefining inherited method behavior",
                "A subclass can provide its own implementation of an inherited method.");

        add(12, "Which built-in function calls a parent implementation?",
                "parent()", "base()", "super()", "inherit()",
                "super()", "super() provides access to parent-class behavior.");

        add(12, "Can Python classes inherit from multiple classes?",
                "Yes", "No", "Only two", "Only abstract classes",
                "Yes", "Python supports multiple inheritance.");

        // ROUND 13 - EXCEPTION HANDLING

        add(13, "Which block contains code that may raise an exception?",
                "catch", "try", "except", "finally",
                "try", "The try block contains code to monitor for exceptions.");

        add(13, "Which block handles an exception?",
                "except", "finally", "else", "raise",
                "except", "The except block handles matching exceptions.");

        add(13, "Which keyword explicitly raises an exception?",
                "throw", "raise", "error", "except",
                "raise", "Python uses raise to trigger an exception.");

        add(13, "Which block normally executes regardless of an exception?",
                "else", "except", "finally", "raise",
                "finally", "The finally block is used for cleanup.");

        add(13, "Which exception occurs when dividing an integer by zero?",
                "ValueError", "ZeroDivisionError", "TypeError", "IndexError",
                "ZeroDivisionError", "Division by zero raises ZeroDivisionError.");

        // ROUND 14 - FILE HANDLING

        add(14, "Which function opens a file?",
                "file()", "open()", "readfile()", "load()",
                "open()", "The open() function opens a file.");

        add(14, "Which mode opens a file for reading?",
                "'w'", "'a'", "'r'", "'x'",
                "'r'", "The r mode opens a file for reading.");

        add(14, "Which mode appends data to a file?",
                "'r'", "'w'", "'a'", "'x'",
                "'a'", "The a mode appends data to an existing file.");

        add(14, "Which method reads the entire file content?",
                "read()", "write()", "append()", "close()",
                "read()", "The read() method reads file content.");

        add(14, "Why use the with statement when opening files?",
                "Faster execution", "Automatic resource cleanup",
                "Automatic encryption", "Create directories",
                "Automatic resource cleanup",
                "The with statement ensures the file is closed when the block exits.");

        // ROUND 15 - ITERATORS AND GENERATORS

        add(15, "Which keyword creates a generator function?",
                "return", "yield", "generate", "iterator",
                "yield", "yield produces values from a generator.");

        add(15, "Which function obtains an iterator from an iterable?",
                "next()", "iter()", "range()", "map()",
                "iter()", "iter() returns an iterator.");

        add(15, "Which function retrieves the next iterator value?",
                "iter()", "next()", "first()", "advance()",
                "next()", "next() retrieves the next item from an iterator.");

        add(15, "What is a generator expression?",
                "A class declaration", "A lazy iterator expression",
                "A dictionary key", "A file mode",
                "A lazy iterator expression",
                "Generator expressions produce values lazily.");

        add(15, "Which built-in function combines iterables element by element?",
                "zip()", "join()", "merge()", "combine()",
                "zip()", "zip() pairs elements from multiple iterables.");

        // ROUND 16 - DECORATORS AND ADVANCED FUNCTIONS

        add(16, "Which symbol is used to apply a decorator?",
                "#", "@", "$", "&",
                "@", "The @ syntax applies a decorator to a function or class.");

        add(16, "What is a closure?",
                "A loop", "A function retaining access to enclosing variables",
                "A package", "A class constructor",
                "A function retaining access to enclosing variables",
                "A closure remembers variables from its enclosing scope.");

        add(16, "Which keyword allows assignment to a global variable?",
                "local", "global", "outer", "public",
                "global", "The global keyword declares that a name refers to a module-level variable.");

        add(16, "Which keyword refers to a variable in an enclosing function scope?",
                "global", "nonlocal", "outer", "parent",
                "nonlocal", "nonlocal allows reassignment in an enclosing function scope.");

        add(16, "What does functools.wraps preserve?",
                "Database records", "Wrapped function metadata",
                "Thread locks", "File permissions",
                "Wrapped function metadata",
                "functools.wraps preserves metadata such as name and documentation.");

        // ROUND 17 - COMPREHENSIONS AND FUNCTIONAL PROGRAMMING

        add(17, "Which syntax creates a list comprehension?",
                "[x for x in items]", "{x for x in items}",
                "(x: items)", "list[x in items]",
                "[x for x in items]",
                "List comprehensions build lists using an expression and iteration.");

        add(17, "Which built-in function applies a function to iterable elements?",
                "filter()", "map()", "reduce()", "zip()",
                "map()", "map() applies a function to each item.");

        add(17, "Which built-in function selects elements matching a condition?",
                "map()", "filter()", "zip()", "sum()",
                "filter()", "filter() retains elements for which a function returns true.");

        add(17, "Which module provides reduce()?",
                "math", "functools", "itertools", "collections",
                "functools", "reduce() is provided by the functools module.");

        add(17, "Which syntax creates a set comprehension?",
                "[x for x in items]", "{x for x in items}",
                "(x for x in items)", "dict(x for x in items)",
                "{x for x in items}",
                "Curly braces with an expression create a set comprehension.");

        // ROUND 18 - CONCURRENCY AND ASYNCHRONOUS PROGRAMMING

        add(18, "Which module provides thread support?",
                "threading", "asyncio", "multiprocessing", "socket",
                "threading", "The threading module provides thread-based concurrency.");

        add(18, "Which module provides process-based parallelism?",
                "threading", "multiprocessing", "time", "queue",
                "multiprocessing", "The multiprocessing module supports separate processes.");

        add(18, "Which keyword defines a coroutine function?",
                "async", "await", "yield", "coroutine",
                "async", "async def defines a coroutine function.");

        add(18, "Which keyword waits for an asynchronous operation?",
                "async", "await", "waitfor", "yield",
                "await", "await pauses a coroutine until an awaitable completes.");

        add(18, "Which standard library module provides an event loop framework?",
                "threading", "asyncio", "random", "logging",
                "asyncio", "asyncio supports asynchronous programming and event loops.");

        // ROUND 19 - DATA STRUCTURES AND PERFORMANCE

        add(19, "Which structure provides efficient key lookup?",
                "List", "Dictionary", "Tuple", "String",
                "Dictionary", "Dictionaries generally provide average constant-time key lookup.");

        add(19, "Which module provides deque?",
                "array", "collections", "queueing", "itertools",
                "collections", "collections.deque supports efficient operations at both ends.");

        add(19, "Which module provides tools for efficient iteration?",
                "itertools", "math", "os", "pathlib",
                "itertools", "itertools provides efficient iterator-building tools.");

        add(19, "What is the usual average time complexity of dictionary lookup?",
                "O(n)", "O(log n)", "O(1)", "O(n squared)",
                "O(1)", "Dictionary lookup is average O(1), though worst cases can differ.");

        add(19, "Which module helps measure execution time of small code snippets?",
                "timeit", "datetime", "calendar", "profileonly",
                "timeit", "timeit is designed to measure execution time.");

        // ROUND 20 - PYTHON EXPERT CHALLENGE

        add(20, "What does the Global Interpreter Lock traditionally control in CPython?",
                "Memory allocation only", "Execution of Python bytecode by threads",
                "Database connections", "File permissions",
                "Execution of Python bytecode by threads",
                "The traditional CPython GIL allows only one thread at a time to execute Python bytecode.");

        add(20, "Which special method defines the string representation for developers?",
                "__str__", "__repr__", "__name__", "__format__",
                "__repr__", "__repr__ aims to provide an unambiguous developer-oriented representation.");

        add(20, "Which special method enables the len() function?",
                "__size__", "__length__", "__len__", "__count__",
                "__len__", "len() calls an object's __len__ method.");

        add(20, "Which protocol method returns an iterator?",
                "__next__", "__iter__", "__call__", "__enter__",
                "__iter__", "An iterable implements __iter__ to return an iterator.");

        add(20, "Which standard library module supports structural pattern matching helpers?",
                "typing", "inspect", "dataclasses", "re",
                "typing",
                "The typing module provides typing-related constructs and helpers; structural pattern matching itself uses the match statement.");

        return new ArrayList<>(questions);
    }
}