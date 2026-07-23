package oop;

// INHERITANCE + POLYMORPHISM
// Benz and Volvo extend (inherit from) Car and each override carHoot().
// At runtime, Java calls the actual subclass's version even when the
// reference type is the parent Car - that's runtime polymorphism.
public class Car {
    public void carHoot() {
        System.out.println("vuum vuuum");
    }
}

class Benz extends Car {
    @Override
    public void carHoot() {
        System.out.println("pii pip");
    }
}

class Volvo extends Car {
    @Override
    public void carHoot() {
        System.out.println("poom poom");
    }
}

class CarMain {
    public static void main(String[] args) {
        Car myCar = new Car();
        Car myBenz = new Benz();   // parent reference, child object
        Car myVolvo = new Volvo();

        myCar.carHoot();    // vuum vuuum
        myBenz.carHoot();   // pii pip
        myVolvo.carHoot();  // poom poom

        // Polymorphism in action: same loop, different behaviour per object
        Car[] fleet = { new Car(), new Benz(), new Volvo() };
        for (Car car : fleet) {
            car.carHoot();
        }
    }
}
