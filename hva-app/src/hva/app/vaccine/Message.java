package hva.app.vaccine;

public interface Message {

    static String wrongVaccine(String vaccineKey, String animalKey) {
        return "The vaccine '" + vaccineKey + "' is not suitable for the animal '" + animalKey + "'.";
    }

}
