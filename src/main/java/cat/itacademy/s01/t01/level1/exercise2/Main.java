package cat.itacademy.s01.t01.level1.exercise2;

public class Main {
    public static void main(String[] args) {
        System.out.println("Program Started: \n");
        // Static method: can be called without creating an object
        Car.brake();

        // Non-static method: requires an instance
        Car car1 = new Car("i30", 120);

        //Test code
        System.out.println("\n---First object information---\n");
        car1.accelerate();
        Car car2 = new Car("i10", 200);

        System.out.println("\n---First object information (again)---\n");
        car1.accelerate();

        System.out.println("\n---Second object information---\n");
        car2.accelerate();
    }
}

