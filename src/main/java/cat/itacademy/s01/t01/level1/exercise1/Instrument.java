package cat.itacademy.s01.t01.level1.exercise1;

public abstract class Instrument {
    // Static block
    static {
        System.out.println(">Static block initiated.");
    }

    {
        System.out.println(">Non-static block initiated.");
    }

    private final String name;
    private final double price;
    private static final String staticAtribute = ">>Static atribute called.";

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

    public static String getStaticAtribute(){
        return staticAtribute;
    }

    public abstract void play();
}
