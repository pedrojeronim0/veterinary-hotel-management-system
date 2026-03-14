package hva.app.search;

import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import hva.DefaultRender;
import hva.Selector;
import hva.Vaccination;

import pt.tecnico.uilib.menus.CommandException;
import hva.exceptions.NoVeterinarianFoundException;
import hva.app.exceptions.UnknownVeterinarianKeyException;

class DoShowMedicalActsByVeterinarian extends Command<Hotel>{

    DoShowMedicalActsByVeterinarian(Hotel receiver){
        super(Label.MEDICAL_ACTS_BY_VET, receiver);
    }

    @Override
    protected void execute() throws CommandException{
        String veterinarianId = Form.requestString(hva.app.employee.Prompt.employeeKey());

        try{
            _display.popup(_receiver.showVeterinarianVaccinations(new DefaultRender(),
                                                                  new Selector<Vaccination>(){},
                                                                  veterinarianId));
        }
        catch(NoVeterinarianFoundException e){
            throw new UnknownVeterinarianKeyException(e.getMessage());
        }
    }
}
