package cat.itacademy.s01.t01.level1.exercise1;

public class Main {
    public static void main(String[] args) {

        System.out.println("Program Started: ");

        // Change this value to check both ways a class can be loaded.
        boolean loadViaStaticMember = false;

        if (loadViaStaticMember) {

            //Access a static member initializes the class
            System.out.println(Instrument.getStaticAttribute());

        }else{

            //Creating the first object initializes the object class.
            System.out.println("First object.");
            Instrument guitar = new StringInstrument("Guitar", 100);

            //Class already loaded, static block will NOT execute again.
            System.out.println("Second object.");
            Instrument flute = new WindInstrument("flute", 50);
            System.out.println("Third object.");
            Instrument drums = new PercussionInstrument("Drume", 500);

            guitar.play();
            flute.play();
            drums.play();
        }
    }
}
