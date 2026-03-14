package hva.exceptions;

import java.io.Serial;

public class WrongVaccineException extends Exception{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    public WrongVaccineException(String vaccineId, String animalId){
        super(vaccineId + "," + animalId);
    }
}