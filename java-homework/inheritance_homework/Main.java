package inheritance_homework;

class Parent {
    public void showMessage() {
        System.out.println("Hello Parent class");
    }
}

class Child extends Parent {
    @Override
    public void showMessage() {
        super.showMessage();
        System.out.println("Hello Child class");
    }
}

class SuperClass {
    String message = "Hello SuperClass class";
}

class SubClass extends SuperClass {
    String message = "Hello SubClass class";

    public void printMessage() {
        System.out.println(super.message);
        System.out.println(message);
    }
}

class Car {
    private int passengerCount;
    private char engineType;

    public Car(int passengerCount, char engineType) {
        setPassengerCount(passengerCount);
        setEngineType(engineType);
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public void setPassengerCount(int passengerCount) {
        if (passengerCount >= 2) {
            this.passengerCount = passengerCount;
        } else {
            this.passengerCount = 2;
        }
    }

    public char getEngineType() {
        return engineType;
    }

    public void setEngineType(char engineType) {
        if ((engineType >= 'a' && engineType <= 'z') ||
                (engineType >= 'A' && engineType <= 'Z')) {
            this.engineType = engineType;
        } else {
            this.engineType = 'A';
        }
    }
}

class Truck extends Car {
    private int capacity = 0;

    public Truck(int passengerCount, char engineType) {
        super(passengerCount, engineType);
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}

public class Main {
    public static void main(String[] args) {
        Child child = new Child();
        child.showMessage();

        SubClass sub = new SubClass();
        sub.printMessage();

        Truck truck = new Truck(4, 'B');

        System.out.println(truck.getPassengerCount());
        System.out.println(truck.getEngineType());
        System.out.println(truck.getCapacity());

        truck.setCapacity(5000);
        System.out.println(truck.getCapacity());
    }
}