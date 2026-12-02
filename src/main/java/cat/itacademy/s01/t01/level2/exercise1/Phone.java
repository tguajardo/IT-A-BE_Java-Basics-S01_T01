package cat.itacademy.s01.t01.level2.exercise1;

public class Phone {
    private String brand;
    private String model;

    public Phone(String brand, String model){
        this.brand = brand;
        this.model = model;
    }

    public void makeCall(int numberPhone){
        System.out.println("Calling: " + numberPhone);
    }

}
