package hva;

import java.io.Serial;
import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import java.util.Collection;
import java.util.Collections;

public class Habitat implements Serializable{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    private String _id;
    private String _name;
    private int _area;
    private Map<String, Zookeeper> _zookeepers;
    private Map<String, Animal> _animals;
    private Map<String, Tree> _trees;
    private Map<Species, Influence> _impactOnSpecies;

    public Habitat(String id, String name, int area){
        _id = id;
        _name = name;
        _area = area;
        _zookeepers = new TreeMap<String, Zookeeper>(String.CASE_INSENSITIVE_ORDER);
        _animals = new TreeMap<String, Animal>(String.CASE_INSENSITIVE_ORDER);
        _trees = new TreeMap<String, Tree>(String.CASE_INSENSITIVE_ORDER);
        _impactOnSpecies = new TreeMap<Species, Influence>();
    }

    public String getId(){
        return _id;
    }

    public String getName(){
        return _name;
    }

    public int getArea(){
        return _area;
    }

    public void setArea(int area){
        _area = area;
    }

    public Collection<Tree> getTrees(){
        return Collections.unmodifiableCollection(_trees.values());
    }

    public Collection<Animal> getAnimals(){
        return Collections.unmodifiableCollection(_animals.values());
    }

    public int population(){
        return _animals.size();
    }

    public int numberOfTrees(){
        return _trees.size();
    }

    public int numberOfZookeepers(){
        return _zookeepers.size();
    }

    public int adequation(Animal animal){
        return switch(_impactOnSpecies.get(animal.getSpecies())){
            case Influence.NEG -> -20;
            case Influence.NEU -> 0;
            case Influence.POS -> 20;
        };
    }

    public int numberOfSameSpecie(Animal animal){
        int count = 0;

        for(Animal otherAnimal : _animals.values())
            if(animal.sameSpecie(otherAnimal))
                count++;

        // Remove himself
        return count - 1;
    }

    public void addAnimal(Animal animal){
        _animals.put(animal.getId(), animal);
    }

    public void removeAnimal(Animal animal){
        _animals.remove(animal.getId());
    }

    public void changeInfluence(Species species, Influence influence){
        _impactOnSpecies.put(species, influence);
    }

    public void addTree(Tree tree){
        _trees.put(tree.getId(), tree);
    }

    public void addZookeeper(Zookeeper zookeeper){
        _zookeepers.put(zookeeper.getId(), zookeeper);
    }

    public void removeZookeeper(Zookeeper zookeeper){
        _zookeepers.remove(zookeeper.getId());
    }

    public void accept(HotelRender visitor, boolean last){
        visitor.visit(this, last);
    }
}
