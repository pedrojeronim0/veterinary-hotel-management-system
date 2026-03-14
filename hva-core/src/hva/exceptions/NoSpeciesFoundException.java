package hva.exceptions;

import java.io.Serial;

public class NoSpeciesFoundException extends Exception{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    public NoSpeciesFoundException(String speciesId){
        super(speciesId);
    }
}
