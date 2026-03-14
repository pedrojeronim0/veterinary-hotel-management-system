package hva.app.employee;

public interface Prompt {
    static String employeeKey() {
        return "Unique employee identifier: ";
    }

    static String employeeName() {
        return "Employee name: ";
    }

    static String employeeType() {
        return "Employee type? (VET or TRT) ";
    }

    static String responsibilityKey() {
        return "Unique responsibility identifier: ";
    }
}