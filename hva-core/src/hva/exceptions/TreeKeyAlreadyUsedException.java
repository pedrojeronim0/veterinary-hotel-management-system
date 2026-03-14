package hva.exceptions;

import java.io.Serial;

public class TreeKeyAlreadyUsedException extends Exception{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    public TreeKeyAlreadyUsedException(String message){
        super(message);
    }
}
