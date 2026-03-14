package hva.app.habitat;

import hva.Hotel;
import pt.tecnico.uilib.menus.Command;
import hva.DefaultRender;
import hva.Selector;
import hva.Habitat;

class DoShowAllHabitats extends Command<Hotel>{

    DoShowAllHabitats(Hotel receiver){
        super(Label.SHOW_ALL_HABITATS, receiver);
    }

    @Override
    protected void execute(){
        _display.popup(_receiver.numberOfHabitats());
        _display.popup(_receiver.showHotelHabitats(new DefaultRender(),
                                                   new Selector<Habitat>(){}));
    }
}
