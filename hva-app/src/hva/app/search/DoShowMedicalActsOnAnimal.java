package hva.app.search;

import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import hva.DefaultRender;
import hva.Selector;
import hva.Vaccination;

import pt.tecnico.uilib.menus.CommandException;
import hva.app.exceptions.UnknownAnimalKeyException;
import hva.exceptions.NoAnimalFoundException;

class DoShowMedicalActsOnAnimal extends Command<Hotel>{

    DoShowMedicalActsOnAnimal(Hotel receiver){
        super(Label.MEDICAL_ACTS_ON_ANIMAL, receiver);
    }

    @Override
    protected void execute() throws CommandException{
        String animalId = Form.requestString(hva.app.animal.Prompt.animalKey());

        try{
            _display.popup(_receiver.showAnimalVaccinations(new DefaultRender(),
                                                            new Selector<Vaccination>(){},
                                                            animalId));
        }
        catch(NoAnimalFoundException e){
            throw new UnknownAnimalKeyException(e.getMessage());
        }
    }
}
