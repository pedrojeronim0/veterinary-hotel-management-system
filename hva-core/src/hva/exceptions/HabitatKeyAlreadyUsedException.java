package hva.exceptions;

import java.io.Serial;

public class HabitatKeyAlreadyUsedException extends Exception{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    public HabitatKeyAlreadyUsedException(String habitatId){
        super(habitatId);
    }
}
