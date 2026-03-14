package hva.exceptions;

import java.io.Serial;

public class NoEmployeeFoundException extends Exception{
    @Serial
    private static final long serialVersionUID = 202410142338L;

    public NoEmployeeFoundException(String employeeId){
        super(employeeId);
    }
}
