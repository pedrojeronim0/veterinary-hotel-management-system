package hva.exceptions;

import java.io.Serial;

public class NoAuthorizationException extends Exception{
    @Serial
    private static final long serialVersionUID = 202410132352L;

    public NoAuthorizationException(String veterinarianId,
                                    String speciesId){
        super(veterinarianId + "," + speciesId);
    }
}