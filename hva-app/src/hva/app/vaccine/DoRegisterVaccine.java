package hva.app.vaccine;

import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;

import pt.tecnico.uilib.menus.CommandException;
import hva.exceptions.NoSpeciesFoundException;
import hva.exceptions.UnrecognizedEntryException;
import hva.exceptions.VaccineKeyAlreadyUsedException;
import hva.app.exceptions.DuplicateVaccineKeyException;
import hva.app.exceptions.UnknownSpeciesKeyException;

class DoRegisterVaccine extends Command<Hotel>{

    DoRegisterVaccine(Hotel receiver){
        super(Label.REGISTER_VACCINE, receiver);
    }

    @Override
    protected final void execute() throws CommandException{
        String vaccineId = Form.requestString(Prompt.vaccineKey());
        String vaccineName = Form.requestString(Prompt.vaccineName());
        String speciesIds = Form.requestString(Prompt.listOfSpeciesKeys());

        try{
            _receiver.registerVaccine("VACINA",
                                      vaccineId,
                                      vaccineName,
                                      speciesIds);
        }
        catch(VaccineKeyAlreadyUsedException e){
            throw new DuplicateVaccineKeyException(e.getMessage());
        }
        catch(NoSpeciesFoundException e){
            throw new UnknownSpeciesKeyException(e.getMessage());
        }
        catch(UnrecognizedEntryException e){
            e.printStackTrace();
        }
    }

}
