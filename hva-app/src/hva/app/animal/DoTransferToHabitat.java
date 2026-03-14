package hva.app.animal;

import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;

import pt.tecnico.uilib.menus.CommandException;
import hva.app.exceptions.UnknownAnimalKeyException;
import hva.exceptions.NoAnimalFoundException;
import hva.app.exceptions.UnknownHabitatKeyException;
import hva.exceptions.NoHabitatFoundException;

class DoTransferToHabitat extends Command<Hotel>{

    DoTransferToHabitat(Hotel hotel){
        super(Label.TRANSFER_ANIMAL_TO_HABITAT, hotel);
    }

    @Override
    protected final void execute() throws CommandException{
        String animalId = Form.requestString(Prompt.animalKey());
        String habitatId = Form.requestString(hva.app.habitat.Prompt.habitatKey());

        try{
            _receiver.transferToHabitat(animalId, habitatId);
        }
        catch(NoAnimalFoundException e){
            throw new UnknownAnimalKeyException(e.getMessage());
        }
        catch(NoHabitatFoundException e){
            throw new UnknownHabitatKeyException(e.getMessage());
        }
    }
}
