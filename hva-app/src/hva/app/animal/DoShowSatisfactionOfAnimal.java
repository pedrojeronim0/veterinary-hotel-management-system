package hva.app.animal;

import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import hva.Hotel;

import pt.tecnico.uilib.menus.CommandException;
import hva.exceptions.NoAnimalFoundException;
import hva.app.exceptions.UnknownAnimalKeyException;

class DoShowSatisfactionOfAnimal extends Command<Hotel>{

    DoShowSatisfactionOfAnimal(Hotel receiver){
        super(Label.SHOW_SATISFACTION_OF_ANIMAL, receiver);
    }

    @Override
    protected final void execute() throws CommandException{
        String animalId = Form.requestString(Prompt.animalKey());
        
        try{
            _display.popup(_receiver.showSatisfactionOfAnimal(animalId));
        }
        catch(NoAnimalFoundException e){
            throw new UnknownAnimalKeyException(e.getMessage());
        }
    }
}