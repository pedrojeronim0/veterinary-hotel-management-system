package hva.app.search;

import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import hva.DefaultRender;
import hva.Selector;
import hva.Animal;

import pt.tecnico.uilib.menus.CommandException;
import hva.app.exceptions.UnknownHabitatKeyException;
import hva.exceptions.NoHabitatFoundException;

class DoShowAnimalsInHabitat extends Command<Hotel>{

    DoShowAnimalsInHabitat(Hotel receiver){
        super(Label.ANIMALS_IN_HABITAT, receiver);
    }

    @Override
    protected void execute() throws CommandException{
        String habitatId = Form.requestString(hva.app.habitat.Prompt.habitatKey());

        try{
            _display.popup(_receiver.showHabitatAnimals(new DefaultRender(),
                                                        new Selector<Animal>(){},
                                                        habitatId));
        }
        catch(NoHabitatFoundException e){
            throw new UnknownHabitatKeyException(e.getMessage());
        }
    }
}
