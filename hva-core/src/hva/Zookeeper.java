package hva;

import java.util.Map;
import java.util.TreeMap;
import java.util.Collection;
import java.util.Collections;

import hva.exceptions.NoResponsabilityFoundException;

public class Zookeeper extends Employee{
    private Map<String, Habitat> _habitats;
    private ZookeeperCalculator _calculator;

    public Zookeeper(String id, String name,
                     ZookeeperCalculator calculator){
        super(id, name);
        _habitats = new TreeMap<String, Habitat>(String.CASE_INSENSITIVE_ORDER);
        _calculator = calculator;
    }

    public Collection<Habitat> getHabitats(){
        return Collections.unmodifiableCollection(_habitats.values());
    }

    public Collection<String> getHabitatsIds(){
        return Collections.unmodifiableCollection(_habitats.keySet());
    }

    public void addResponsability(Habitat habitat){
        _habitats.put(habitat.getId(), habitat);
    }

    public void removeResponsability(Habitat habitat) throws NoResponsabilityFoundException{
        if(_habitats.remove(habitat.getId()) == null)
            throw new NoResponsabilityFoundException(this.getName(),
                                                     habitat.getId());
    };

    public int satisfaction(){
        return _calculator.calculateSatisfaction(this);
    }

    public void accept(HotelRender visitor, boolean last){
        visitor.visit(this, last);
    }
}
