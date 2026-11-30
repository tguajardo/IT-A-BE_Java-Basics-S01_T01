package cat.itacademy.s01.t01.level1.exercise1;

public class StringInstrument extends Instrument {
    public StringInstrument(String name, double price) {
        super(name, price);
    }

    @Override
    public void play() {
        System.out.println("\"Està sonant un instrument de corda\"");
    }
}
