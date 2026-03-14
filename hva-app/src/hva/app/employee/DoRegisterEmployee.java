package hva.app.employee;

import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;

import pt.tecnico.uilib.menus.CommandException;
import hva.app.exceptions.DuplicateEmployeeKeyException;
import hva.exceptions.EmployeeKeyAlreadyUsedException;
import hva.exceptions.UnrecognizedEntryException;

class DoRegisterEmployee extends Command<Hotel>{

    DoRegisterEmployee(Hotel receiver){
        super(Label.REGISTER_EMPLOYEE, receiver);
    }

    @Override
    protected final void execute() throws CommandException{
        String employeeId = Form.requestString(Prompt.employeeKey());
        String employeeName = Form.requestString(Prompt.employeeName());
        String employeeType;

        do{
            employeeType = Form.requestString(Prompt.employeeType());
        }while(!employeeType.equals("VET")
               && !employeeType.equals("TRT"));

        try{
            switch(employeeType){
                case "VET" -> _receiver.registerVeterinarian("VETERINÁRIO",
                                                             employeeId,
                                                             employeeName);
                case "TRT" -> _receiver.registerZookeeper("TRATADOR",
                                                          employeeId,
                                                          employeeName);
            }
        }
        catch(EmployeeKeyAlreadyUsedException e){
            throw new DuplicateEmployeeKeyException(e.getMessage());
        }
        catch(UnrecognizedEntryException e){
            e.printStackTrace();
        }
    }
}
