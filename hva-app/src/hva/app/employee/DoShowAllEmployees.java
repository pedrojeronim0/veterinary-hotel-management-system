package hva.app.employee;

import hva.Hotel;
import pt.tecnico.uilib.menus.Command;
import hva.DefaultRender;
import hva.Selector;
import hva.Employee;

class DoShowAllEmployees extends Command<Hotel>{

    DoShowAllEmployees(Hotel receiver){
        super(Label.SHOW_ALL_EMPLOYEES, receiver);
    }

    @Override
    protected void execute(){
        _display.popup(_receiver.showHotelEmployees(new DefaultRender(),
                                                    new Selector<Employee>(){}));
    }

}
