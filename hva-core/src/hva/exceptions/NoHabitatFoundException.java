package hva.exceptions;

import java.io.Serial;

public class NoHabitatFoundException extends Exception{
    @Serial
    private static final long serialVersionUID = 202410132352L;

    public NoHabitatFoundException(String habitatId){
        super(habitatId);
    }
}
