package hva.app.search;

import hva.Hotel;
import pt.tecnico.uilib.menus.Command;
import hva.DefaultRender;
import hva.WrongVaccinationsSelector;

class DoShowWrongVaccinations extends Command<Hotel>{

    DoShowWrongVaccinations(Hotel receiver){
        super(Label.WRONG_VACCINATIONS, receiver);
    }

    @Override
    protected void execute(){
        _display.popup(_receiver.showHotelVaccinations(new DefaultRender(),
                                                       new WrongVaccinationsSelector()));
    }
}
