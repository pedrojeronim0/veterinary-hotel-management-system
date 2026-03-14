package hva.app.search;

import hva.Hotel;
import pt.tecnico.uilib.menus.Command;
import hva.DefaultRender;
import hva.NoSpeciesVeterinarianSelector;

class DoShowVeterinariansWithoutSpecies extends Command<Hotel>{

    DoShowVeterinariansWithoutSpecies(Hotel receiver){
        super(Label.NO_SPECIES_VETERINARIAN, receiver);
    }

    @Override
    protected void execute(){
        _display.popup(_receiver.showHotelEmployees(new DefaultRender(),
                                                    new NoSpeciesVeterinarianSelector()));
    }
}