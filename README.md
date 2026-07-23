# Java Fundamentals — Code Samples

A set of small, self-contained, runnable Java programs covering core language
and API topics for assessment/review purposes.

## Structure

```
src/
  strings/
    StringImmutableDemo.java     - String (immutable): length, toUpperCase,
                                    toLowerCase, indexOf, charAt, trim, concat,
                                    substring, split, equals, contains, etc.
    StringBuilderDemo.java       - StringBuilder (mutable): append, insert,
                                    replace, delete, reverse, charAt,
                                    setCharAt, substring, deleteCharAt, toString
  operators/
    OperatorsDemo.java           - arithmetic, relational, logical operators
  oop/
    Car.java                     - inheritance & polymorphism (Car/Benz/Volvo)
    EncapsulationDemo.java       - private fields + public getters/setters
    AbstractionDemo.java         - abstract class Shape / Circle / Rectangle
    ConstructorsDemo.java        - default, overloaded & chained constructors
    OverloadingOverridingDemo.java - method overloading vs overriding
  controlflow/
    IfElseSwitchDemo.java        - if / else if / else, switch statement + expression
    LoopsDemo.java                - for, for-each, while, do-while
    BreakContinueDemo.java        - break, continue, labeled break
  collections/
    ArraysDemo.java               - fixed-size arrays (1D & 2D)
    ArrayListDemo.java            - resizable list, duplicates allowed
    HashSetDemo.java              - unique, unordered elements
    HashMapDemo.java              - key-value pairs
  exceptions/
    TryCatchFinallyDemo.java      - try / catch / finally, multiple catches
    CustomExceptionDemo.java      - custom checked exception + handling
  io/
    FileStreamsDemo.java          - FileOutputStream / FileInputStream (byte I/O)
    BufferedReaderWriterDemo.java - BufferedWriter / BufferedReader (text I/O)
```

## How to compile & run

Each file has its own `main` method and can be run independently.

```bash
# Compile everything into an out/ folder
javac -d out $(find src -name "*.java")

# Run any individual demo, e.g.:
java -cp out strings.StringImmutableDemo
java -cp out oop.CarMain
java -cp out collections.HashMapDemo
```

All 19 demos have been compiled and executed successfully with OpenJDK 21.

## Topics covered

- String vs StringBuilder (immutability vs mutability)
- Arithmetic, relational, and logical operators
- Classes, objects, encapsulation, abstraction, inheritance, polymorphism
- Constructors and constructor overloading/chaining
- Method overloading vs method overriding
- if-else, switch (statement + expression)
- for, while, do-while loops
- break, continue, labeled break
- Arrays, ArrayList, HashSet, HashMap
- try/catch/finally, custom exceptions, exception handling
- FileInputStream, FileOutputStream, BufferedReader, BufferedWriter
