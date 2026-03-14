package hva.app.vaccine;

import hva.Hotel;
import pt.tecnico.uilib.menus.Command;
import hva.DefaultRender;
import hva.Selector;
import hva.Vaccine;

class DoShowAllVaccines extends Command<Hotel>{

    DoShowAllVaccines(Hotel receiver){
        super(Label.SHOW_ALL_VACCINES, receiver);
    }

    @Override
    protected final void execute(){
        _display.popup(_receiver.showHotelVaccines(new DefaultRender(),
                                                   new Selector<Vaccine>(){}));
    }
}
