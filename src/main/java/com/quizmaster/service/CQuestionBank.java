package com.quizmaster.service;

import com.quizmaster.model.QuizQuestion;
import java.util.ArrayList;
import java.util.List;

public class CQuestionBank {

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
                question, List.of(a, b, c, d),
                answer, explanation, difficulty, "C", round));
    }

    public static List<QuizQuestion> load() {

        if (!questions.isEmpty()) {
            return new ArrayList<>(questions);
        }

        // ROUND 1 - C BASICS

        add(1, "Who developed the C programming language?",
                "James Gosling", "Dennis Ritchie", "Bjarne Stroustrup", "Guido van Rossum",
                "Dennis Ritchie", "Dennis Ritchie developed C at Bell Labs.");

        add(1, "Which function is the usual entry point of a C program?",
                "start()", "main()", "run()", "init()",
                "main()", "Execution of a hosted C program begins in main().");

        add(1, "Which symbol ends a C statement?",
                ".", ":", ";", ",",
                ";", "A semicolon terminates most C statements.");

        add(1, "Which header provides printf()?",
                "stdlib.h", "stdio.h", "string.h", "math.h",
                "stdio.h", "The standard input/output header declares printf().");

        add(1, "Which extension is commonly used for C source files?",
                ".java", ".cpp", ".c", ".py",
                ".c", "C source files commonly use the .c extension.");

        // ROUND 2 - DATA TYPES AND VARIABLES

        add(2, "Which data type stores whole numbers?",
                "float", "int", "char", "double",
                "int", "The int type represents integer values.");

        add(2, "Which data type stores a single character?",
                "char", "string", "int", "double",
                "char", "The char type represents a character.");

        add(2, "Which format specifier is commonly used for int in printf()?",
                "%f", "%c", "%d", "%s",
                "%d", "%d is the standard conversion specifier for int.");

        add(2, "Which keyword declares a variable that cannot be modified through that name?",
                "static", "const", "extern", "register",
                "const", "The const qualifier prevents modification through the qualified identifier.");

        add(2, "Which data type generally provides double precision floating-point values?",
                "int", "char", "double", "short",
                "double", "The double type provides double-precision floating-point representation.");

        // ROUND 3 - OPERATORS

        add(3, "What is the result of 10 % 3?",
                "0", "1", "2", "3",
                "1", "The modulus operator returns the remainder.");

        add(3, "Which operator performs logical AND?",
                "&", "||", "&&", "!",
                "&&", "The && operator performs logical AND.");

        add(3, "Which operator checks equality?",
                "=", "==", "!=", "===",
                "==", "The == operator checks whether two values are equal.");

        add(3, "What is the result of 5 + 3 * 2?",
                "16", "13", "11", "10",
                "11", "Multiplication has higher precedence than addition.");

        add(3, "Which operator increases a variable by one?",
                "--", "++", "+=", "**",
                "++", "The increment operator increases its operand by one.");

        // ROUND 4 - CONDITIONAL STATEMENTS

        add(4, "Which statement executes code based on a condition?",
                "if", "repeat", "loop", "define",
                "if", "The if statement executes a block when its condition is true.");

        add(4, "Which statement selects among multiple cases?",
                "for", "switch", "while", "goto",
                "switch", "The switch statement selects a matching case.");

        add(4, "Which keyword provides an alternative branch?",
                "then", "else", "otherwise", "case",
                "else", "The else branch executes when the if condition is false.");

        add(4, "Which keyword exits a switch statement?",
                "continue", "return", "break", "skip",
                "break", "The break statement exits the switch.");

        add(4, "Which operator represents logical OR?",
                "&&", "||", "&", "!",
                "||", "The || operator performs logical OR.");

        // ROUND 5 - LOOPS

        add(5, "Which loop is suitable when the iteration count is known?",
                "for", "while", "do-while", "switch",
                "for", "A for loop is commonly used for count-controlled iteration.");

        add(5, "Which loop executes its body at least once?",
                "for", "while", "do-while", "nested for",
                "do-while", "The do-while condition is checked after the loop body.");

        add(5, "Which keyword terminates a loop?",
                "continue", "break", "pass", "skip",
                "break", "break immediately exits the nearest loop.");

        add(5, "Which keyword skips the remaining statements in the current iteration?",
                "break", "continue", "return", "exit",
                "continue", "continue moves execution to the next iteration.");

        add(5, "What is the output of a loop that runs for i = 0 to i < 3?",
                "Two iterations", "Three iterations", "Four iterations", "Five iterations",
                "Three iterations", "The values 0, 1, and 2 produce three iterations.");

        // ROUND 6 - FUNCTIONS

        add(6, "Which keyword is used to return a value from a function?",
                "send", "return", "yield", "output",
                "return", "return sends a value to the calling function.");

        add(6, "What is a function prototype?",
                "Function call", "Function declaration", "Loop declaration", "Variable definition",
                "Function declaration", "A prototype declares a function's name, return type, and parameters.");

        add(6, "Which return type indicates no value is returned?",
                "null", "empty", "void", "none",
                "void", "void indicates that a function returns no value.");

        add(6, "Which symbol separates function parameters?",
                ";", ":", ",", ".",
                ",", "Commas separate function parameters.");

        add(6, "What is recursion?",
                "A function calling itself", "A loop declaration",
                "A variable assignment", "A header file",
                "A function calling itself", "Recursion occurs when a function calls itself.");

        // ROUND 7 - ARRAYS

        add(7, "What is the first index of a C array?",
                "1", "0", "-1", "2",
                "0", "C arrays use zero-based indexing.");

        add(7, "How do you declare an array of 10 integers?",
                "int a(10);", "int a[10];", "array int a;", "int[10] a;",
                "int a[10];", "Square brackets specify the array size.");

        add(7, "What happens when an array is accessed outside its bounds?",
                "Automatic resizing", "Undefined behavior",
                "Always returns zero", "Compilation always fails",
                "Undefined behavior", "Out-of-bounds array access causes undefined behavior.");

        add(7, "Which operator accesses an array element?",
                ".", "->", "[]", "::",
                "[]", "Square brackets access array elements.");

        add(7, "What is the size of char in C?",
                "Always 2 bytes", "Exactly 4 bytes", "Exactly 1 byte", "Always 8 bytes",
                "Exactly 1 byte", "sizeof(char) is defined to be 1 C byte.");

        // ROUND 8 - STRINGS

        add(8, "Which header declares common string functions?",
                "stdio.h", "string.h", "math.h", "ctype.h",
                "string.h", "The string.h header declares functions such as strlen and strcpy.");

        add(8, "Which function returns a string's length excluding the null terminator?",
                "sizeof()", "strlen()", "strsize()", "length()",
                "strlen()", "strlen() counts characters before the terminating null character.");

        add(8, "Which character terminates a C string?",
                "' '", "'\\0'", "'\\n'", "'\\t'",
                "'\\0'", "A C string ends with a null character.");

        add(8, "Which function copies one string into another?",
                "strcat()", "strcmp()", "strcpy()", "strlen()",
                "strcpy()", "strcpy() copies the source string into the destination.");

        add(8, "Which function compares two strings?",
                "strcmp()", "strcpy()", "strcat()", "strlen()",
                "strcmp()", "strcmp() compares strings lexicographically.");

        // ROUND 9 - POINTERS

        add(9, "Which operator obtains the address of a variable?",
                "*", "&", "->", "%",
                "&", "The address-of operator is &.");

        add(9, "Which operator dereferences a pointer?",
                "&", "*", "->", "%",
                "*", "The unary * operator accesses the object pointed to.");

        add(9, "What is a NULL pointer?",
                "Pointer to integer zero only", "Pointer that points to no object",
                "Pointer to a string", "Pointer to a function",
                "Pointer that points to no object",
                "A null pointer is guaranteed not to point to an object or function.");

        add(9, "Which operator accesses a structure member through a pointer?",
                ".", "->", "::", "&",
                "->", "The arrow operator accesses a member through a structure pointer.");

        add(9, "What is a pointer variable?",
                "Variable storing an address", "Variable storing only characters",
                "Loop counter", "Function name",
                "Variable storing an address", "A pointer stores the address of an object or function.");

        // ROUND 10 - STORAGE CLASSES

        add(10, "Which storage-class specifier gives a local variable static storage duration?",
                "auto", "static", "register", "extern",
                "static", "A static local variable retains its value between function calls.");

        add(10, "Which keyword declares an object or function defined elsewhere?",
                "static", "extern", "auto", "register",
                "extern", "extern declares an identifier with external linkage in appropriate contexts.");

        add(10, "Which storage-class specifier suggests register storage?",
                "auto", "register", "extern", "typedef",
                "register", "register is a storage-class specifier that suggests register storage.");

        add(10, "What is the default initial value of a static-duration integer object?",
                "Indeterminate", "1", "0", "-1",
                "0", "Objects with static storage duration are zero-initialized by default.");

        add(10, "Which keyword creates a type alias?",
                "define", "typedef", "alias", "using",
                "typedef", "typedef introduces an alias for a type.");

        // ROUND 11 - STRUCTURES AND UNIONS

        add(11, "Which keyword defines a structure?",
                "class", "struct", "uniontype", "record",
                "struct", "The struct keyword defines a structure type.");

        add(11, "Which keyword defines a union?",
                "struct", "union", "enum", "typedef",
                "union", "A union allows its members to share storage.");

        add(11, "How are structure members accessed through a structure variable?",
                "->", ".", "::", "&",
                ".", "The dot operator accesses structure members directly.");

        add(11, "Which keyword defines an enumeration?",
                "enum", "struct", "union", "typedef",
                "enum", "The enum keyword defines an enumeration type.");

        add(11, "What is a key property of a union?",
                "Every member has separate storage",
                "Members share the same storage",
                "It cannot contain integers",
                "It automatically allocates arrays",
                "Members share the same storage",
                "Union members overlap in memory.");

        // ROUND 12 - DYNAMIC MEMORY ALLOCATION

        add(12, "Which function allocates uninitialized memory?",
                "calloc()", "malloc()", "free()", "realloc()",
                "malloc()", "malloc() allocates a block of uninitialized storage.");

        add(12, "Which function allocates zero-initialized memory?",
                "malloc()", "calloc()", "realloc()", "free()",
                "calloc()", "calloc() allocates storage and initializes its bytes to zero.");

        add(12, "Which function releases dynamically allocated memory?",
                "delete()", "remove()", "free()", "clear()",
                "free()", "free() releases memory previously allocated by an allocation function.");

        add(12, "Which function changes the size of an allocated block?",
                "malloc()", "calloc()", "realloc()", "release()",
                "realloc()", "realloc() attempts to resize an allocated memory block.");

        add(12, "Which header declares malloc() and free()?",
                "stdio.h", "stdlib.h", "string.h", "memory.h",
                "stdlib.h", "The standard library header declares dynamic memory functions.");

        // ROUND 13 - FILE HANDLING

        add(13, "Which function opens a file?",
                "openfile()", "fopen()", "fileopen()", "readfile()",
                "fopen()", "fopen() opens a file and returns a FILE pointer.");

        add(13, "Which function closes an open file?",
                "close()", "fclose()", "endfile()", "stopfile()",
                "fclose()", "fclose() closes a stream.");

        add(13, "Which function writes formatted output to a file?",
                "scanf()", "fprintf()", "fread()", "fopen()",
                "fprintf()", "fprintf() writes formatted output to a stream.");

        add(13, "Which function reads formatted input from a file?",
                "fscanf()", "fprintf()", "fwrite()", "puts()",
                "fscanf()", "fscanf() reads formatted input from a stream.");

        add(13, "Which mode opens a file for appending?",
                "\"r\"", "\"w\"", "\"a\"", "\"x\"",
                "\"a\"", "The a mode opens a file for appending.");

        // ROUND 14 - PREPROCESSOR

        add(14, "Which symbol begins a preprocessor directive?",
                "@", "#", "$", "%",
                "#", "Preprocessor directives begin with #.");

        add(14, "Which directive includes a header file?",
                "#define", "#include", "#ifdef", "#pragma",
                "#include", "#include requests inclusion of a header or source file.");

        add(14, "Which directive defines a macro?",
                "#include", "#define", "#undefine", "#macro",
                "#define", "#define creates a macro.");

        add(14, "Which directive conditionally compiles code if a macro is defined?",
                "#ifdef", "#include", "#error", "#line",
                "#ifdef", "#ifdef checks whether a macro is defined.");

        add(14, "Which directive ends a conditional compilation block?",
                "#end", "#endif", "#stop", "#close",
                "#endif", "#endif closes an #if, #ifdef, or #ifndef block.");

        // ROUND 15 - BITWISE OPERATIONS

        add(15, "Which operator performs bitwise AND?",
                "&&", "&", "||", "|",
                "&", "The & operator performs bitwise AND.");

        add(15, "Which operator performs bitwise XOR?",
                "&", "|", "^", "~",
                "^", "The ^ operator performs bitwise exclusive OR.");

        add(15, "Which operator performs bitwise complement?",
                "!", "~", "^", "&",
                "~", "The ~ operator inverts each bit.");

        add(15, "What does the left shift operator do?",
                "Shifts bits left", "Shifts bits right",
                "Inverts bits", "Compares bits",
                "Shifts bits left", "The << operator shifts bits toward higher positions.");

        add(15, "Which operator performs bitwise OR?",
                "||", "|", "&", "^",
                "|", "The | operator performs bitwise OR.");

        // ROUND 16 - ADVANCED C CONCEPTS

        add(16, "Which keyword declares a pointer whose pointed-to value cannot be changed through it?",
                "volatile", "const", "static", "extern",
                "const", "A pointer to const prevents modification through that pointer.");

        add(16, "Which qualifier indicates that a value may change unexpectedly outside ordinary program flow?",
                "const", "volatile", "static", "register",
                "volatile", "volatile tells the compiler that accesses must respect externally observable changes.");

        add(16, "Which standard type represents an unsigned integer capable of holding object sizes?",
                "int", "size_t", "float", "short",
                "size_t", "size_t is the unsigned integer type used for object sizes.");

        add(16, "Which header defines size_t?",
                "stdio.h", "stddef.h", "math.h", "time.h",
                "stddef.h", "stddef.h defines size_t and other common definitions.");

        add(16, "What does the sizeof operator return?",
                "Number of bits", "Size in bytes", "Memory address", "Number of elements always",
                "Size in bytes", "sizeof returns the size of an object or type in C bytes.");

        // ROUND 17 - FUNCTION POINTERS AND ADVANCED POINTERS

        add(17, "What can a function pointer store?",
                "A function address", "A string only", "An integer only", "A file name",
                "A function address", "A function pointer can point to a function with a compatible type.");

        add(17, "Which declaration represents a pointer to int?",
                "int p;", "int *p;", "pointer int p;", "int &p;",
                "int *p;", "int *p declares p as a pointer to int.");

        add(17, "What does a void pointer represent?",
                "Pointer to any object type", "Pointer to functions only",
                "Pointer to characters only", "Invalid pointer",
                "Pointer to any object type",
                "void pointers can hold addresses of objects and must be converted before dereferencing.");

        add(17, "Which standard function can convert a string to a long integer?",
                "atoi()", "strtol()", "strlen()", "strcmp()",
                "strtol()", "strtol() provides more robust string-to-integer conversion.");

        add(17, "What does a dangling pointer refer to?",
                "A valid array", "An object whose lifetime has ended",
                "A function parameter", "A constant",
                "An object whose lifetime has ended",
                "A dangling pointer refers to an object that no longer exists.");

        // ROUND 18 - DATA STRUCTURES AND ALGORITHMS

        add(18, "Which data structure follows FIFO?",
                "Stack", "Queue", "Tree", "Graph",
                "Queue", "A queue follows First In, First Out.");

        add(18, "Which data structure follows LIFO?",
                "Queue", "Stack", "Graph", "Linked list",
                "Stack", "A stack follows Last In, First Out.");

        add(18, "Which structure consists of nodes connected by links?",
                "Array", "Linked list", "Primitive", "Variable",
                "Linked list", "A linked list stores nodes connected using pointers.");

        add(18, "Which algorithm repeatedly divides a sorted search space in half?",
                "Linear search", "Binary search", "Bubble sort", "Selection sort",
                "Binary search", "Binary search halves the search interval at each step.");

        add(18, "Which sorting algorithm repeatedly compares adjacent elements?",
                "Merge sort", "Bubble sort", "Quick sort", "Heap sort",
                "Bubble sort", "Bubble sort swaps adjacent elements when they are out of order.");

        // ROUND 19 - MEMORY AND PORTABILITY

        add(19, "What is undefined behavior in C?",
                "Behavior guaranteed by the standard",
                "Behavior for which the standard imposes no requirements",
                "A compiler warning only",
                "A syntax error",
                "Behavior for which the standard imposes no requirements",
                "Undefined behavior means the C standard imposes no requirements on the behavior.");

        add(19, "Which function checks whether a character is alphabetic?",
                "isdigit()", "isalpha()", "tolower()", "strlen()",
                "isalpha()", "isalpha() checks whether a character is alphabetic.");

        add(19, "Which header declares character classification functions?",
                "ctype.h", "stdio.h", "stdlib.h", "string.h",
                "ctype.h", "ctype.h declares character classification and conversion functions.");

        add(19, "Which function copies memory between non-overlapping regions?",
                "memset()", "memcpy()", "strcmp()", "strcat()",
                "memcpy()", "memcpy() copies a specified number of bytes between memory regions.");

        add(19, "Which function safely handles overlapping memory regions?",
                "memcpy()", "memmove()", "memset()", "memcmp()",
                "memmove()", "memmove() supports overlapping source and destination regions.");

        // ROUND 20 - C EXPERT CHALLENGE

        add(20, "Which C standard introduced variable-length arrays?",
                "C89", "C99", "C90", "C17",
                "C99",
                "Variable-length arrays were introduced in C99, though support varies in later implementations.");

        add(20, "Which function registers a function to run at normal program termination?",
                "exit()", "atexit()", "abort()", "system()",
                "atexit()", "atexit() registers a function to be called during normal termination.");

        add(20, "Which function compares two memory blocks byte by byte?",
                "memcpy()", "memcmp()", "memmove()", "memset()",
                "memcmp()", "memcmp() compares two memory areas.");

        add(20, "Which keyword indicates that a function does not accept unspecified arguments in a prototype?",
                "void", "static", "extern", "register",
                "void", "In a function prototype, void inside parentheses indicates no parameters.");

        add(20, "Which header declares the offsetof macro?",
                "stdlib.h", "stddef.h", "stdio.h", "limits.h",
                "stddef.h", "stddef.h declares offsetof for structure member offsets.");

        return new ArrayList<>(questions);
    }
}