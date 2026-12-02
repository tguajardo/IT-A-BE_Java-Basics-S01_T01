package cat.itacademy.s01.t01.level1.exercise2;

public class Car {
    private static final String brand = "Hyundai";
    private static String model;
    private final int power;

    public Car(/*String brand, */String model, int power){
        //this.brand = brand; Can't be implemented as is static final.
        this.model = model;
        this.power = power;
    }
}
