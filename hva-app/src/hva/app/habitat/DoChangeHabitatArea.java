package hva.app.habitat;

import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;

import pt.tecnico.uilib.menus.CommandException;
import hva.app.exceptions.UnknownHabitatKeyException;
import hva.exceptions.NoHabitatFoundException;

class DoChangeHabitatArea extends Command<Hotel>{

    DoChangeHabitatArea(Hotel receiver){
        super(Label.CHANGE_HABITAT_AREA, receiver);
    }

    @Override
    protected void execute() throws CommandException{
        String habitatId = Form.requestString(Prompt.habitatKey());
        String habitatArea = Form.requestString(Prompt.habitatArea());

        try{
            _receiver.changeHabitatArea(habitatId, habitatArea);
        }
        catch(NoHabitatFoundException e){
            throw new UnknownHabitatKeyException(e.getMessage());
        }
    }

}
