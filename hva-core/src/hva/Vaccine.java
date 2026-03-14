package hva;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

public class Vaccine implements Serializable{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    private String _id;
    private String _name;
    private List<Vaccination> _vaccinations;
    private Map<String, Species> _species;

    public Vaccine(String id, String name){
        _id = id;
        _name = name;
        _vaccinations = new ArrayList<Vaccination>();
        _species = new TreeMap<String, Species>(String.CASE_INSENSITIVE_ORDER);
    }

    public String getId(){
        return _id;
    }

    public String getName(){
        return _name;
    }

    public Collection<String> getSpeciesIds(){
        return Collections.unmodifiableCollection(_species.keySet());
    }

    public Collection<Vaccination> getVaccinations(){
        return Collections.unmodifiableCollection(_vaccinations);
    }

    public void addSpecies(Species species){
        _species.put(species.getId(), species);
    }

    public Health damage(Animal animal){
        Species selfSpecies = animal.getSpecies();
        int damage = 0;

        if(_species.get(selfSpecies.getId()) != null)
            return Health.NORMAL;

        for(Species otherSpecies : _species.values()){
            int new_damage = selfSpecies.namesLength(otherSpecies) 
                             - selfSpecies.mutualChars(otherSpecies);

            if(new_damage > damage)
                damage = new_damage;
        }

        if(damage == 0)
            return Health.CONFUSION;
        else if (damage >= 1 && damage <= 4)
            return Health.ACCIDENT;
        
        return Health.ERROR;
    }

    public void addVaccination(Vaccination vaccination){
        _vaccinations.add(vaccination);
    }

    public void accept(HotelRender visitor, boolean last){
        visitor.visit(this, last);
    }
}
