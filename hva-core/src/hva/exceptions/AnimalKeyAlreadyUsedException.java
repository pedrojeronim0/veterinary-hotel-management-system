package hva.exceptions;

import java.io.Serial;

public class AnimalKeyAlreadyUsedException extends Exception{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    public AnimalKeyAlreadyUsedException(String animalId){
        super(animalId);
    }
}
