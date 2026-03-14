package hva.app.animal;

public interface Prompt {
    static String animalKey() {
        return "Unique animal identifier: ";
    }

    static String animalName() {
        return "Animal name: ";
    }

    static String speciesKey() {
        return "Unique species identifier: ";
    }

    static String speciesKeys() {
        return "List of species identifiers: ";
    }

    static String speciesName() {
        return "Nome da espécie: ";
    }
}