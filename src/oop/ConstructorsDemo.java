package oop;

// CONSTRUCTORS
// Special methods that initialize a new object. Java supports
// constructor overloading (multiple constructors, different params)
// and constructor chaining via this(...).
class Student {
    String name;
    int age;
    String course;

    // No-arg (default) constructor
    Student() {
        this("Unknown", 0, "Undeclared"); // chains to the 3-arg constructor
    }

    // Overloaded constructor - name only
    Student(String name) {
        this(name, 18, "Undeclared");
    }

    // Overloaded constructor - all fields
    Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    void printInfo() {
        System.out.println(name + ", age " + age + ", studying " + course);
    }
}

public class ConstructorsDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Amina");
        Student s3 = new Student("James", 22, "Computer Science");

        s1.printInfo();
        s2.printInfo();
        s3.printInfo();
    }
}
