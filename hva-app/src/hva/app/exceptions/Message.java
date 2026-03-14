package hva.app.exceptions;

public interface Message {
    static String problemOpeningFile(Exception cause) {
        return "Problem opening file: " + cause.getMessage();
    }

    static String unknownAnimalKey(String key) {
        return "Animal '" + key + "' does not exist.";
    }

    static String duplicateAnimalKey(String key) {
        return "Animal '" + key + "' already exists.";
    }

    static String unknownSpeciesKey(String key) {
        return "Species '" + key + "' does not exist.";
    }

    static String unknownEmployeeKey(String key) {
        return "Employee '" + key + "' does not exist.";
    }

    static String unknownVeterinarianKey(String key) {
        return "Veterinarian '" + key + "' does not exist.";
    }

    static String duplicateEmployeeKey(String key) {
        return "Employee '" + key + "' already exists.";
    }

    static String unknownHabitatKey(String key) {
        return "Habitat '" + key + "' does not exist.";
    }

    static String duplicateHabitatKey(String key) {
        return "Habitat '" + key + "' already exists.";
    }

    static String unknownTreeKey(String key) {
        return "Tree '" + key + "' does not exist.";
    }

    static String duplicateTreeKey(String key) {
        return "Tree '" + key + "' already exists.";
    }

    static String unknownVaccineKey(String key) {
        return "Vaccine '" + key + "' does not exist.";
    }

    static String duplicateVaccineKey(String key) {
        return "Vaccine '" + key + "' already exists.";
    }

    static String notAuthorized(String vetKey, String speciesKey) {
        return "Veterinarian '" + vetKey + "' cannot administer vaccines to species '" + speciesKey + "'.";
    }

    static String noResponsibility(String employeeKey, String responsibilityKey) {
        return "Responsibility (habitat or species) '" + responsibilityKey +
            "' not assigned to employee '" + employeeKey + "'.";
    }
}
