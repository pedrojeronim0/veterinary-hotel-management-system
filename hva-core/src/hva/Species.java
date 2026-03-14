package hva;

import java.util.Map;
import java.util.TreeMap;
import java.util.Set;
import java.util.HashSet;
import java.io.Serial;
import java.io.Serializable;

public class Species implements Comparable<Species>, Serializable{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    private String _id;
    private String _name;
    private Map<String, Veterinarian> _veterinarians;
    private Map<String, Animal> _animals;

    public Species(String id, String name){
        _id = id;
        _name = name;
        _veterinarians = new TreeMap<String, Veterinarian>(String.CASE_INSENSITIVE_ORDER);
        _animals = new TreeMap<String, Animal>(String.CASE_INSENSITIVE_ORDER);
    }

    public String getName(){
        return _name;
    }

    public String getId(){
        return _id;
    }

    public int numberOfVeterinarians(){
        return _veterinarians.size();
    }

    public int population(){
        return _animals.size();
    }

    public void addAnimal(Animal animal){
        _animals.put(animal.getId(), animal);
    }

    public void addVeterinarian(Veterinarian veterinarian){
        _veterinarians.put(veterinarian.getId(), veterinarian);
    }

    public void removeVeterinarian(Veterinarian veterinarian){
        _veterinarians.remove(veterinarian.getId());
    }

    public int namesLength(Species species){
        int thisLength = _name.length();
        int otherLength = species.getName().length();

        if(thisLength > otherLength)
            return thisLength;
        
        return otherLength;
    }

    public int mutualChars(Species species){
        String thisName = _name.toLowerCase();
        String otherName = species.getName().toLowerCase();

        Set<Character> thisNameChars = new HashSet<>();
        Set<Character> otherNameChars = new HashSet<>();

        for(char c : thisName.toCharArray())
            thisNameChars.add(c);
    
        for(char c : otherName.toCharArray())
            otherNameChars.add(c);

        thisNameChars.retainAll(otherNameChars);

        return thisNameChars.size();
    }

    public int compareTo(Species otherSpecies){
        return this.getId().compareTo(otherSpecies.getId());
    }
}
