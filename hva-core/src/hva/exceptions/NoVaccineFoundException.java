package hva.exceptions;

import java.io.Serial;

public class NoVaccineFoundException extends Exception{
    @Serial
    private static final long serialVersionUID = 202410132352L;

    public NoVaccineFoundException(String vaccineId){
        super(vaccineId);
    }
}
