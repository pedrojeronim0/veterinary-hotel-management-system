package hva.exceptions;

import java.io.Serial;

public class NoVeterinarianFoundException extends Exception{
    @Serial
    private static final long serialVersionUID = 202410142338L;

    public NoVeterinarianFoundException(String veterinarianId){
        super(veterinarianId);
    }
}
