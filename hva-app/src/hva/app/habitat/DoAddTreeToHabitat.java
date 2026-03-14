package hva.app.habitat;

import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import hva.DefaultRender;

import pt.tecnico.uilib.menus.CommandException;
import hva.app.exceptions.DuplicateTreeKeyException;
import hva.app.exceptions.UnknownHabitatKeyException;
import hva.exceptions.NoHabitatFoundException;
import hva.exceptions.TreeKeyAlreadyUsedException;
import hva.exceptions.UnrecognizedEntryException;

class DoAddTreeToHabitat extends Command<Hotel>{

    DoAddTreeToHabitat(Hotel receiver){
        super(Label.ADD_TREE_TO_HABITAT, receiver);
    }

    @Override
    protected void execute() throws CommandException{
        String habitatId = Form.requestString(Prompt.habitatKey());
        String treeId = Form.requestString(Prompt.treeKey());
        String treeName = Form.requestString(Prompt.treeName());
        String treeAge = Form.requestString(Prompt.treeAge());
        String treeDifficulty = Form.requestString(Prompt.treeDifficulty());
        String treeType;

        do{
            treeType = Form.requestString(Prompt.treeType());
        }while(!treeType.equals("PERENE")
               && !treeType.equals("CADUCA"));

        try{
            _display.popup(_receiver.addTreeToHabitat(new DefaultRender(),
                                                      habitatId,
                                                      treeId,
                                                      treeName,
                                                      treeAge,
                                                      treeDifficulty,
                                                      treeType));
        }
        catch(UnrecognizedEntryException e){
            e.printStackTrace();
        }
        catch(NoHabitatFoundException e){
            throw new UnknownHabitatKeyException(e.getMessage());
        }
        catch(TreeKeyAlreadyUsedException e){
            throw new DuplicateTreeKeyException(e.getMessage());
        }
    }

}
