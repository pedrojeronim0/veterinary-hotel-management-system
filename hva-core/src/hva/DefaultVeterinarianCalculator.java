package hva;

import java.io.Serial;
import java.io.Serializable;

public class DefaultVeterinarianCalculator implements VeterinarianCalculator,
                                                      Serializable{
    @Serial
    private static final long serialVersionUID = 202410212342L;

    public int calculateSatisfaction(Veterinarian veterinarian){
        float work = 0;

        for(Species species : veterinarian.getSpecies()){
            int numberOfVeterinarians = species.numberOfVeterinarians();
            
            if(numberOfVeterinarians > 0)
                work += species.population()/species.numberOfVeterinarians();
            else
                work += species.population();
        }

        return Math.round(20 - work);
    }
}
