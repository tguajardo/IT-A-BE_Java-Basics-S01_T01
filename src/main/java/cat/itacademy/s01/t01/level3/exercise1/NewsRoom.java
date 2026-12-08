package cat.itacademy.s01.t01.level3.exercise1;

import java.util.ArrayList;

public class NewsRoom {

    private ArrayList<Writer> writers = new ArrayList<>();

    public ArrayList<Writer> getWriters(){
        return this.writers;
    }

    public boolean addWriter(String name, String dni) {
        if (!Writer.isValidDni(dni)) {
            return false;
        }
        dni = dni.trim().toUpperCase();
        final String normalizedDni = dni;

        boolean exists = writers.stream()
                .anyMatch(writer -> writer.getDni().equals(normalizedDni));
        if (exists) {
            return false;
        }

        writers.add(new Writer(name, dni));
        return true;
    }

    public boolean removeWriter(String dni){
        if (!Writer.isValidDni(dni)) {
            return false;
        }

        return writers.removeIf(writer -> dni.equalsIgnoreCase(writer.getDni()));
    }

    public static Writer findWriterByDni(String dni, ArrayList<Writer> writers) {
        for (Writer writer : writers)
            if (writer.getDni().equals(dni)) {
                return writer;

            }
        return null;
    }
}

