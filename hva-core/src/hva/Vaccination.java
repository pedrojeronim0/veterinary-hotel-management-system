package hva;

import java.io.Serial;
import java.io.Serializable;

public class Vaccination implements Serializable{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    private Vaccine _vaccine;
    private Species _species;
    private Veterinarian _veterinarian;
    private Health _health;

    public Vaccination(Vaccine vaccine, Veterinarian veterinarian,
                       Animal animal){
        _vaccine = vaccine;
        _species = animal.getSpecies();
        _veterinarian = veterinarian;
        _health = vaccine.damage(animal);
    }

    public Health getHealth(){
        return _health;
    }

    public Vaccine getVaccine(){
        return _vaccine;
    }

    public Species getSpecies(){
        return _species;
    }

    public Veterinarian getVeterinarian(){
        return _veterinarian;
    }

    public boolean isWrong(){
        return _health != Health.NORMAL;
    }

    public void accept(HotelRender visitor, boolean last){
        visitor.visit(this, last);
    }
}
