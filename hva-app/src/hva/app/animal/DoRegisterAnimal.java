package hva.app.animal;

import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;

import pt.tecnico.uilib.menus.CommandException;
import hva.exceptions.NoSpeciesFoundException;
import hva.exceptions.SpeciesKeyAlreadyUsedException;
import hva.exceptions.SpeciesNameAlreadyUsedException;
import hva.exceptions.UnrecognizedEntryException;
import hva.app.exceptions.DuplicateAnimalKeyException;
import hva.app.exceptions.UnknownHabitatKeyException;
import hva.exceptions.AnimalKeyAlreadyUsedException;
import hva.exceptions.NoHabitatFoundException;

class DoRegisterAnimal extends Command<Hotel>{
    DoRegisterAnimal(Hotel receiver){
        super(Label.REGISTER_ANIMAL, receiver);
    }

    @Override
    protected final void execute() throws CommandException{
        String animalId = Form.requestString(Prompt.animalKey());
        String animalName = Form.requestString(Prompt.animalName());
        String speciesId = Form.requestString(Prompt.speciesKey());
        String habitatId = Form.requestString(hva.app.habitat.Prompt.habitatKey());

        try{
            _receiver.registerAnimal("ANIMAL",
                                     animalId,
                                     animalName,
                                     speciesId, 
                                     habitatId);
        }
        catch(AnimalKeyAlreadyUsedException e){
            throw new DuplicateAnimalKeyException(e.getMessage());
        }
        catch(NoSpeciesFoundException e){
            String speciesName = Form.requestString(Prompt.speciesName());

            try{
                _receiver.registerSpecies("ESPÉCIE", 
                                          speciesId,
                                          speciesName);
                _receiver.registerAnimal("ANIMAL",
                                         animalId,
                                         animalName,
                                         speciesId, 
                                         habitatId);
            }
            catch(AnimalKeyAlreadyUsedException e1){
                throw new DuplicateAnimalKeyException(e1.getMessage());
            }
            catch(SpeciesNameAlreadyUsedException 
                  | SpeciesKeyAlreadyUsedException 
                  | NoSpeciesFoundException 
                  | UnrecognizedEntryException e1){
                e1.printStackTrace();
            }
            catch(NoHabitatFoundException e1){
                throw new UnknownHabitatKeyException(e1.getMessage());
            }
        }
        catch(UnrecognizedEntryException e){
            e.printStackTrace();
        }
        catch(NoHabitatFoundException e){
            throw new UnknownHabitatKeyException(e.getMessage());
        }
    }
}
