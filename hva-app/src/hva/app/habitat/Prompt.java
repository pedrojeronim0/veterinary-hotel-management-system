package hva.app.habitat;

public interface Prompt {

    static String habitatKey() {
        return "Unique habitat identifier: ";
    }

    static String habitatName() {
        return "Habitat name: ";
    }

    static String habitatArea() {
        return "Habitat area: ";
    }

    static String habitatInfluence() {
        return "Influence (positive, negative, neutral: POS, NEG, NEU): ";
    }

    static String treeKey() {
        return "Unique tree identifier: ";
    }

    static String treeName() {
        return "Tree name: ";
    }

    static String treeAge() {
        return "Tree age: ";
    }


    static String treeDifficulty() {
        return "Tree cleaning difficulty: ";
    }

    static String treeType() {
        return "Tree type: (DECIDUOUS or EVERGREEN) ";
    }

    static String treeState() {
        return "A nova situação biológica passa a ser: ";
    }

}