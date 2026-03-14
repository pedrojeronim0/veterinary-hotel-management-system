package hva;

import java.io.Serial;
import java.io.Serializable;

public abstract class Employee implements Serializable{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    private String _id;
    private String _name;

    public Employee(String id, String name){
        _id = id;
        _name = name;
    }

    public String getId(){
        return _id;
    }

    public String getName(){
        return _name;
    }

    public abstract void accept(HotelRender visitor, boolean last);
    public abstract int satisfaction();
}
