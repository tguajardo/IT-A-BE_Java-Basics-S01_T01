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
    private static final String staticAttribute = ">>Static attribute called.";

    public Instrument(String name, double price){
        this.name = name;
        this.price = price;
    }

    public static String getStaticAttribute(){
        return staticAttribute;
    }

    public abstract void play();
}
