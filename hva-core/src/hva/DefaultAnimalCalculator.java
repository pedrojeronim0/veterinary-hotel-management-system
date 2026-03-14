package hva;

import java.io.Serial;
import java.io.Serializable;

public class DefaultAnimalCalculator implements AnimalCalculator,
                                                Serializable{
    @Serial
    private static final long serialVersionUID = 202410212342L;

    public int calculateSatisfaction(Animal animal){
        Habitat habitat = animal.getHabitat();
        int equals = habitat.numberOfSameSpecie(animal);
        int population = habitat.population();

        return Math.round(20
                          + 3*equals
                          - 2*(population - equals - 1)
                          + (float) habitat.getArea()/population
                          + habitat.adequation(animal));
    }
}
