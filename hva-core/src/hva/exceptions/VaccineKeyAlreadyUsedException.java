package hva.exceptions;

import java.io.Serial;

public class VaccineKeyAlreadyUsedException extends Exception{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    public VaccineKeyAlreadyUsedException(String message){
        super(message);
    }
}
