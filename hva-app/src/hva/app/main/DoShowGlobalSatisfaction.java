package hva.app.main;

import hva.HotelManager;
import pt.tecnico.uilib.menus.Command;

class DoShowGlobalSatisfaction extends Command<HotelManager>{
    DoShowGlobalSatisfaction(HotelManager receiver){
        super(hva.app.main.Label.SHOW_GLOBAL_SATISFACTION, receiver);
    }

    @Override
    protected final void execute(){
        _display.popup(_receiver.showGlobalSatisfaction());
    }
}
