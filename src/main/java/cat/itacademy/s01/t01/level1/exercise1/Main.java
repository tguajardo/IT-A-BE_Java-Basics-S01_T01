package cat.itacademy.s01.t01.level1.exercise1;

public class Main {
    public static void main(String[] args) {
        Instrument guitar = new StringInstrument("Guitar", 100);
        Instrument flute = new WindInstrument("flute", 50);
        Instrument drums = new PercussionInstrument("Drume", 500);

        guitar.play();
        flute.play();
        drums.play();
    }
}
