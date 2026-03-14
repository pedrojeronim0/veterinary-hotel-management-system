package hva.app.habitat;

import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;

import pt.tecnico.uilib.menus.CommandException;
import hva.app.exceptions.UnknownHabitatKeyException;
import hva.exceptions.NoHabitatFoundException;
import hva.app.exceptions.UnknownSpeciesKeyException;
import hva.exceptions.NoSpeciesFoundException;

class DoChangeHabitatInfluence extends Command<Hotel>{

    DoChangeHabitatInfluence(Hotel receiver){
        super(Label.CHANGE_HABITAT_INFLUENCE, receiver);
    }

    @Override
    protected void execute() throws CommandException{
        String habitatId = Form.requestString(Prompt.habitatKey());
        String speciesId = Form.requestString(hva.app.animal.Prompt.speciesKey());
        String habitatInfluence;

        do{
            habitatInfluence = Form.requestString(Prompt.habitatInfluence());
        }while(!habitatInfluence.equals("POS")
               && !habitatInfluence.equals("NEG")
               && !habitatInfluence.equals("NEU"));

        try{
            _receiver.changeHabitatInfluence(habitatId,
                                             speciesId,
                                             habitatInfluence);
        }
        catch(NoHabitatFoundException e){
            throw new UnknownHabitatKeyException(e.getMessage());
        }
        catch(NoSpeciesFoundException e){
            throw new UnknownSpeciesKeyException(e.getMessage());
        }
    }

}
