package hva.app.main;

import hva.HotelManager;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;

class DoNewFile extends Command<HotelManager>{
    DoNewFile(HotelManager receiver){
        super(Label.NEW_FILE, receiver);
    }

    @Override
    protected final void execute(){
        if(_receiver.isChanged() && Form.confirm(Prompt.saveBeforeExit())){
            DoSaveFile command = new DoSaveFile(_receiver);
            command.execute();
        }

        _receiver.newFile();
    }
}
