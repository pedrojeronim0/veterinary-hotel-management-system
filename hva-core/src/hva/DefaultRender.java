package hva;

import java.util.ArrayList;
import java.util.List;
import java.util.Collection;

public class DefaultRender implements HotelRender{
    private StringBuilder _rendering = new StringBuilder();

    public void visit(Animal animal, boolean last){
        List<String> healthHistory = new ArrayList<String>();
        String healthString = "VOID";

        for(Vaccination vaccination : animal.getVaccinations())
            healthHistory.add(vaccination.getHealth().toString());

        if(healthHistory.size() != 0)
            healthString = String.join(",", healthHistory);

        String res =  "ANIMAL|" + animal.getId() 
                      + "|" + animal.getName() 
                      + "|" + animal.getSpecies().getId() 
                      + "|" + healthString
                      + "|" + animal.getHabitat().getId();

        _rendering.append(res);

        if(!last)
            _rendering.append("\n");
    }

    public void visit(Habitat habitat, boolean last){
        Collection<Tree> trees = habitat.getTrees();
        int numberOfTrees = trees.size();
        int treesCounter = 0;
        String res = "HABITAT|" + habitat.getId()
                     + "|" + habitat.getName()
                     + "|" + habitat.getArea() 
                     + "|" + trees.size();

        _rendering.append(res);

        if(numberOfTrees > 0){
            _rendering.append("\n");

            for(Tree tree : trees){
                treesCounter++;
                tree.accept(this, treesCounter == numberOfTrees);
            }
        }

        if(!last)
            _rendering.append("\n");
    }

    public void visit(Deciduous deciduous, boolean last){
        String res = "ÁRVORE|" + deciduous.getId()
                     + "|" + deciduous.getName()
                     + "|" + deciduous.getAge()
                     + "|" + deciduous.getStdDifficulty()
                     + "|CADUCA"
                     + "|" + deciduous.getLeafStage();
        
        _rendering.append(res);

        if(!last)
            _rendering.append("\n");
    }

    public void visit(Evergreen evergreen, boolean last){
        String res = "ÁRVORE|" + evergreen.getId()
                     + "|" + evergreen.getName()
                     + "|" + evergreen.getAge()
                     + "|" + evergreen.getStdDifficulty()
                     + "|PERENE"
                     + "|" + evergreen.getLeafStage();
        
        _rendering.append(res);

        if(!last)
            _rendering.append("\n");
    }

    public void visit(Veterinarian veterinarian, boolean last){
        Collection<String> species = veterinarian.getSpeciesIds();
        String res;

        if(species.size() > 0)
            res = "VET|" + veterinarian.getId() 
                  + "|" + veterinarian.getName() 
                  + "|" + String.join(",", species);
        else
            res = "VET|" + veterinarian.getId()
                + "|" + veterinarian.getName();


        _rendering.append(res);

        if(!last)
            _rendering.append("\n");
    }

    public void visit(Zookeeper zookeeper, boolean last){
        Collection<String> habitats = zookeeper.getHabitatsIds();
        String res;

        if(habitats.size() > 0)
            res = "TRT|" + zookeeper.getId() 
                  + "|" + zookeeper.getName() 
                  + "|" + String.join(",", habitats);
        else
            res = "TRT|" + zookeeper.getId()
                + "|" + zookeeper.getName();


        _rendering.append(res);

        if(!last)
            _rendering.append("\n");
    } 
    
    public void visit(Vaccine vaccine, boolean last){
        Collection<String> species = vaccine.getSpeciesIds();
        Collection<Vaccination> vaccinations = vaccine.getVaccinations();
        String res;

        if(species.size() > 0)
            res = "VACINA|" + vaccine.getId()
                   + "|" + vaccine.getName() 
                   + "|" + vaccinations.size() 
                   + "|" + String.join(",", species);
        else
            res = "VACINA|" + vaccine.getId() 
                + "|" + vaccine.getName() 
                + "|" + vaccinations.size();

        _rendering.append(res);

        if(!last)
            _rendering.append("\n");
    }

    public void visit(Vaccination vaccination, boolean last){
        String res = "REGISTO-VACINA|" + vaccination.getVaccine().getId()
                     + "|" + vaccination.getVeterinarian().getId()
                     + "|" + vaccination.getSpecies().getId();

        _rendering.append(res);

        if(!last)
            _rendering.append("\n");
    }

    public String render(){
        return _rendering.toString();
    }
}
