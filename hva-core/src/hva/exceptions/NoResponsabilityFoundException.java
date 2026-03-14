package hva.exceptions;

import java.io.Serial;

public class NoResponsabilityFoundException extends Exception{
    @Serial
    private static final long serialVersionUID = 202410142338L;

    public NoResponsabilityFoundException(String employeeId,
                                          String responsabilityId){
        super(employeeId + "," + responsabilityId);
    }
}
