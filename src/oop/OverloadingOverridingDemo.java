package oop;

// METHOD OVERLOADING: same method name, different parameter lists,
// resolved at COMPILE time (same class or via inheritance).
class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

// METHOD OVERRIDING: subclass redefines a parent method with the SAME
// signature, resolved at RUNTIME based on the actual object type.
class Animal {
    void makeSound() {
        System.out.println("Some generic animal sound");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Woof!");
    }
}

class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("Meow!");
    }
}

public class OverloadingOverridingDemo {
    public static void main(String[] args) {
        // Overloading
        Calculator calc = new Calculator();
        System.out.println("add(int,int)        : " + calc.add(2, 3));
        System.out.println("add(double,double)   : " + calc.add(2.5, 3.5));
        System.out.println("add(int,int,int)     : " + calc.add(1, 2, 3));

        // Overriding
        Animal a = new Animal();
        Animal dog = new Dog();
        Animal cat = new Cat();
        a.makeSound();
        dog.makeSound();
        cat.makeSound();
    }
}
