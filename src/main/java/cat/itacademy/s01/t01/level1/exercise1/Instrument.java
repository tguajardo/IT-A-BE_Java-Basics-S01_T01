package cat.itacademy.s01.t01.level1.exercise1;

public abstract class Instrument {
    private final String name;
    private final double price;

    public Instrument(String name, double price){
        this.name = name;
        this.price = price;
    }

    public String getName(){
        return name;
    }

    public double getPrice(){
        return price;
    }
    
    public abstract void play();
}
