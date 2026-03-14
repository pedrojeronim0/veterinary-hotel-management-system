package hva;

import java.util.Map;
import java.util.TreeMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

import hva.exceptions.NoResponsabilityFoundException;

public class Veterinarian extends Employee{
    private Map<String, Species> _species;
    private List<Vaccination> _vaccinations;
    private VeterinarianCalculator _calculator;

    public Veterinarian(String id, String name,
                        VeterinarianCalculator calculator){
        super(id, name);
        _species = new TreeMap<String, Species>(String.CASE_INSENSITIVE_ORDER);
        _vaccinations = new ArrayList<Vaccination>();
        _calculator = calculator;
    }

    public Collection<Species> getSpecies(){
        return Collections.unmodifiableCollection(_species.values());
    }

    public Collection<String> getSpeciesIds(){
        return Collections.unmodifiableCollection(_species.keySet());
    }

    public Collection<Vaccination> getVaccinations(){
        return Collections.unmodifiableCollection(_vaccinations);
    }

    public void addResponsability(Species species){
        _species.put(species.getId(), species);
    }

    public void removeResponsability(Species species) throws NoResponsabilityFoundException{
        if(_species.remove(species.getId()) == null)
            throw new NoResponsabilityFoundException(this.getName(),
                                                     species.getId());
    };

    public boolean canVaccinate(Animal animal){
        return _species.get(animal.getSpecies().getId()) != null;
    }

    public void addVaccination(Vaccination vaccination){
        _vaccinations.add(vaccination);
    }

    public int satisfaction(){
        return _calculator.calculateSatisfaction(this);
    }

    public void accept(HotelRender visitor, boolean last){
        visitor.visit(this, last);
    }
}
