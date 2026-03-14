package hva.app.employee;

import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;

import hva.app.exceptions.UnknownEmployeeKeyException;
import hva.exceptions.NoEmployeeFoundException;
import pt.tecnico.uilib.menus.CommandException;

class DoShowSatisfactionOfEmployee extends Command<Hotel>{

    DoShowSatisfactionOfEmployee(Hotel receiver){
        super(Label.SHOW_SATISFACTION_OF_EMPLOYEE, receiver);
    }

    @Override
    protected final void execute() throws CommandException{
        String employeeId = Form.requestString(Prompt.employeeKey());

        try{
            _display.popup(_receiver.showSatisfactionOfEmployee(employeeId));
        }
        catch(NoEmployeeFoundException e){
            throw new UnknownEmployeeKeyException(e.getMessage());
        }
    }
}
