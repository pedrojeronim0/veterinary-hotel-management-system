package hva.app.employee;

import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;

import pt.tecnico.uilib.menus.CommandException;
import hva.app.exceptions.NoResponsibilityException;
import hva.app.exceptions.UnknownEmployeeKeyException;
import hva.exceptions.NoEmployeeFoundException;
import hva.exceptions.NoResponsabilityFoundException;

class DoRemoveResponsibility extends Command<Hotel>{
    DoRemoveResponsibility(Hotel receiver) {
        super(Label.REMOVE_RESPONSABILITY, receiver);
    }

    @Override
    protected void execute() throws CommandException{
        String employeeId = Form.requestString(Prompt.employeeKey());
        String responsabilityId = Form.requestString(Prompt.responsibilityKey());

        try{
            _receiver.removeResponsability(employeeId, responsabilityId);
        }
        catch(NoEmployeeFoundException e){
            throw new UnknownEmployeeKeyException(e.getMessage());
        }
        catch(NoResponsabilityFoundException e){
            String[] messages = e.getMessage().split(",");
            
            throw new NoResponsibilityException(messages[0],
                                                messages[1]);
        }
    }

}
