package hva.app.vaccine;

import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;

import pt.tecnico.uilib.menus.CommandException;
import hva.app.exceptions.UnknownAnimalKeyException;
import hva.exceptions.NoAnimalFoundException;
import hva.exceptions.NoAuthorizationException;
import hva.app.exceptions.UnknownVeterinarianKeyException;
import hva.app.exceptions.UnknownVaccineKeyException;
import hva.app.exceptions.VeterinarianNotAuthorizedException;
import hva.exceptions.NoVeterinarianFoundException;
import hva.exceptions.NoVaccineFoundException;
import hva.exceptions.WrongVaccineException;

class DoVaccinateAnimal extends Command<Hotel>{

    DoVaccinateAnimal(Hotel receiver){
        super(Label.VACCINATE_ANIMAL, receiver);
    }

    @Override
    protected final void execute() throws CommandException{
        String vaccineId = Form.requestString(Prompt.vaccineKey());
        String veterinarianId = Form.requestString(Prompt.veterinarianKey());
        String animalId = Form.requestString(hva.app.animal.Prompt.animalKey());

        try{
            _receiver.vaccinateAnimal(vaccineId,
                                      veterinarianId,
                                      animalId);
        }
        catch(NoVeterinarianFoundException e){
            throw new UnknownVeterinarianKeyException(e.getMessage());
        }
        catch(NoVaccineFoundException e){
            throw new UnknownVaccineKeyException(e.getMessage());
        }
        catch(NoAuthorizationException e){
            String[] messages = e.getMessage().split(",");

            throw new VeterinarianNotAuthorizedException(messages[0],
                                                         messages[1]);
        }
        catch(WrongVaccineException e){
            String[] messages = e.getMessage().split(",");

            _display.popup(Message.wrongVaccine(messages[0],
                                                messages[1]));
        }
        catch(NoAnimalFoundException e){
            throw new UnknownAnimalKeyException(e.getMessage());
        }
    }

}
