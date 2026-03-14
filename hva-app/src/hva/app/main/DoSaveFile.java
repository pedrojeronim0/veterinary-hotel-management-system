package hva.app.main;

import hva.HotelManager;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;

import java.io.FileNotFoundException;
import java.io.IOException;
import hva.exceptions.MissingFileAssociationException;

class DoSaveFile extends Command<HotelManager>{
    DoSaveFile(HotelManager receiver) {
        super(Label.SAVE_FILE, receiver, r -> r.getHotel() != null);
    }

    @Override
    protected final void execute(){
    	try{
            _receiver.save();
        }
        catch(MissingFileAssociationException e){
            try{
                _receiver.saveAs(Form.requestString(Prompt.newSaveAs()));
            }
            catch(FileNotFoundException e1){
                _display.popup(Message.fileNotFound(e1.getMessage()));
            }
            catch(MissingFileAssociationException | IOException e1){
                e1.printStackTrace();
            }
        }
        catch(FileNotFoundException e){
            _display.popup(Message.fileNotFound(e.getMessage()));
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
}
