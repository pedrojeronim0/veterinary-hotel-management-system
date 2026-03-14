package hva;

import java.util.List;
import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Animal implements Serializable{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    private String _id;
    private String _name;
    private Species _species;
    private Habitat _habitat;
    private List<Vaccination> _healthBulletin;
    private AnimalCalculator _calculator;

    public Animal(String id, String name, Species species, 
                  Habitat habitat, AnimalCalculator calculator){
        _id = id;
        _name = name;
        _species = species;
        _habitat = habitat;
        _healthBulletin = new ArrayList<Vaccination>();
        _calculator = calculator;
    }

    public String getId(){
        return _id;
    }

    public String getName(){
        return _name;
    }
    
    public Species getSpecies(){
        return _species;
    }

    public Habitat getHabitat(){
        return _habitat;
    }

    public void setHabitat(Habitat habitat){
        _habitat = habitat;
    }

    public boolean sameSpecie(Animal animal){
        return _species.equals(animal.getSpecies());
    }

    public int satisfaction(){
        return _calculator.calculateSatisfaction(this);
    }

    public void addVaccination(Vaccination vaccination){
        _healthBulletin.add(vaccination);
    }

    public Collection<Vaccination> getVaccinations(){
        return Collections.unmodifiableCollection(_healthBulletin);
    }

    public void accept(HotelRender visitor, boolean last){
        visitor.visit(this, last);
    }
}