package hva;

import java.io.Serial;
import java.io.Serializable;

public abstract class Season implements Serializable{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    private Hotel _hotel;
    private int _value;
    
    public Season(Hotel hotel, int value){
        _hotel = hotel;
        _value = value;
    }

    public Hotel getHotel(){
        return _hotel;
    }

    public int getValue(){
        return _value;
    }

    public abstract void advanceSeason();
}
