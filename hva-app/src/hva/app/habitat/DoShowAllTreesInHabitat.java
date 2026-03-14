package hva.app.habitat;

import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import hva.DefaultRender;
import hva.Selector;
import hva.Tree;

import pt.tecnico.uilib.menus.CommandException;
import hva.app.exceptions.UnknownHabitatKeyException;
import hva.exceptions.NoHabitatFoundException;

class DoShowAllTreesInHabitat extends Command<Hotel>{

    DoShowAllTreesInHabitat(Hotel receiver){
        super(Label.SHOW_TREES_IN_HABITAT, receiver);
    }

    @Override
    protected void execute() throws CommandException{
        String habitatKey = Form.requestString(Prompt.habitatKey());

        try{
            _display.popup(_receiver.showHabitatTrees(new DefaultRender(),
                                                      new Selector<Tree>(){},
                                                      habitatKey));
        }
        catch(NoHabitatFoundException e){
            throw new UnknownHabitatKeyException(e.getMessage());
        }
    }

}
