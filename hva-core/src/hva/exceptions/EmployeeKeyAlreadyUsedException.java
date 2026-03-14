package hva.exceptions;

import java.io.Serial;

public class EmployeeKeyAlreadyUsedException extends Exception{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    public EmployeeKeyAlreadyUsedException(String employeeId){
        super(employeeId);
    }
}
