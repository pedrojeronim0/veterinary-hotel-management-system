package hva.exceptions;

import java.io.Serial;

public class NoAnimalFoundException extends Exception{
    @Serial
    private static final long serialVersionUID = 202410132352L;

    public NoAnimalFoundException(String animalId){
        super(animalId);
    }
}