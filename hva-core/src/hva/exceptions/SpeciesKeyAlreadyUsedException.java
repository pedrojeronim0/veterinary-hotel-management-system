package hva.exceptions;

import java.io.Serial;

public class SpeciesKeyAlreadyUsedException extends Exception{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    public SpeciesKeyAlreadyUsedException(String message){
        super(message);
    }
}
