package hva.app.main;

public interface Message {
    static String fileNotFound() {
        return "File does not exist.";
    }

    static String fileNotFound(String filename) {
        return "File '" + filename + "' does not exist.";
    }
}