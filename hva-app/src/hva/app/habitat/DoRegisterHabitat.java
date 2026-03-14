package hva.app.habitat;

import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;

import pt.tecnico.uilib.menus.CommandException;
import hva.app.exceptions.DuplicateHabitatKeyException;
import hva.exceptions.HabitatKeyAlreadyUsedException;
import hva.exceptions.UnrecognizedEntryException;

class DoRegisterHabitat extends Command<Hotel>{

    DoRegisterHabitat(Hotel receiver){
        super(Label.REGISTER_HABITAT, receiver);
    }

    @Override
    protected void execute() throws CommandException{
        String habitatId = Form.requestString(Prompt.habitatKey());
        String habitatName = Form.requestString(Prompt.habitatName());
        String habitatArea = Form.requestString(Prompt.habitatArea());

        try{
            _receiver.registerHabitat("HABITAT",
                                      habitatId,
                                      habitatName,
                                      habitatArea);
        }
        catch(HabitatKeyAlreadyUsedException e){
            throw new DuplicateHabitatKeyException(e.getMessage());
        }
        catch(UnrecognizedEntryException e){
            e.printStackTrace();
        }
    }

}
