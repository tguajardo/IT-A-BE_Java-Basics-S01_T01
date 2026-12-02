package cat.itacademy.s01.t01.level1.exercise2;

public class Car {
    private static final String brand = "Hyundai";
    private static String model;
    private final int power;

    public Car(/*String brand, */String model, int power){
        //this.brand = brand; Can't be implemented as is static final.
        Car.model = model;
        this.power = power;
    }

    public static void brake() {
        System.out.println("The vehicle is braking");
        System.out.println("Brand:"+Car.brand);
        System.out.println("Model:" + Car.model);
        // Cant call non-static attribute from static method
        //System.out.println("Power:" + this.power);
    }

    public void accelerate() {
        System.out.println("The vehicle is accelerating");
        System.out.println("Brand:" + Car.brand);
        System.out.println("Model:" + Car.model);
        System.out.println("Power:" + this.power);
    }
}
