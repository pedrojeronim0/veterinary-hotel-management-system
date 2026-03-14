package hva;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.TreeMap;

import hva.exceptions.NoAnimalFoundException;
import hva.exceptions.AnimalKeyAlreadyUsedException;
import hva.exceptions.NoSpeciesFoundException;
import hva.exceptions.SpeciesKeyAlreadyUsedException;
import hva.exceptions.TreeKeyAlreadyUsedException;
import hva.exceptions.NoHabitatFoundException;
import hva.exceptions.HabitatKeyAlreadyUsedException;
import hva.exceptions.NoEmployeeFoundException;
import hva.exceptions.NoResponsabilityFoundException;
import hva.exceptions.EmployeeKeyAlreadyUsedException;
import hva.exceptions.NoVaccineFoundException;
import hva.exceptions.VaccineKeyAlreadyUsedException;
import hva.exceptions.WrongVaccineException;
import hva.exceptions.SpeciesNameAlreadyUsedException;
import hva.exceptions.NoAuthorizationException;
import hva.exceptions.NoVeterinarianFoundException;
import hva.exceptions.ImportFileException;
import hva.exceptions.UnrecognizedEntryException;
import java.io.IOException;

/**
 * Class that represents a hotel. A hotel has species, animals, 
 * habitats, trees, employees, vaccines and vaccinations and keeps
 * tracking of the seasons.
 */
public class Hotel implements Serializable{
    /** Class serial number. */
    @Serial
    private static final long serialVersionUID = 202407081733L;
    
    /** Current season. */
    private Season _currentSeason;

    /** Species in the hotel. */
    private Map<String, Species> _species;

    /** Animals in the hotel. */
    private Map<String, Animal> _animals;

    /** Habitats in the hotel. */
    private Map<String, Habitat> _habitats;

    /** Trees in the hotel. */
    private Map<String, Tree> _trees;

    /** Employees that work in the hotel. */
    private Map<String, Employee> _employees;

    /** Vaccines available in the hotel. */
    private Map<String, Vaccine> _vaccines;

    /** Vaccinations that occured in the hotel. */
    private List<Vaccination> _vaccinationHistory;

    /** Indicates whether the hotel has been changed. */
    private boolean _changed;

    /**
     * Creates a new hotel.
     */
    public Hotel(){
        _currentSeason = new Spring(this);
        _species = new TreeMap<String, Species>(String.CASE_INSENSITIVE_ORDER);
        _animals = new TreeMap<String, Animal>(String.CASE_INSENSITIVE_ORDER);
        _habitats = new TreeMap<String, Habitat>(String.CASE_INSENSITIVE_ORDER);
        _trees = new TreeMap<String, Tree>(String.CASE_INSENSITIVE_ORDER);
        _employees = new TreeMap<String, Employee>(String.CASE_INSENSITIVE_ORDER);
        _vaccines = new TreeMap<String, Vaccine>(String.CASE_INSENSITIVE_ORDER);
        _vaccinationHistory = new ArrayList<Vaccination>();
        _changed = false;
    }

    /**
     * Sets if the hotel has been changed.
     * 
     * @param changed {@code true} if the hotel has been changed, 
     *                  {@code false} otherwise       
     */
    public void setChanged(boolean changed){
        _changed = changed;
    }

    /** 
     * Checks if the hotel has been changed.
     * 
     * @return {@code true} if the hotel has been changed, 
     *          {@code false} otherwise
     */
    public boolean isChanged(){
        return _changed;
    }

    /**
     * Sets the current season.
     * 
     * @param season the current season.
     */
    public void setSeason(Season season){
        _currentSeason = season;
        _changed = true;
    }

    /**
     * Advances to the next season.
     */
    public int advanceSeason(){
        _currentSeason.advanceSeason();

        for(Tree tree : _trees.values())
            tree.advanceSeason(_currentSeason);

        return _currentSeason.getValue();
    }

    /**
     * Registers a new specie in the hotel.
     * 
     * @param args 0 - type; 1 - id; 2 - name.
     * @throws SpeciesNameAlreadyUsedException if already exists a 
     *                                         species with the 
     *                                         given name.
     * @throws SpeciesKeyAlreadyUsedException  if already exists a 
     *                                         species with the 
     *                                         given id.
     * @throws UnrecognizedEntryException      if the type is unknown.
     */
    public void registerSpecies(String... args) throws SpeciesNameAlreadyUsedException,
                                                       SpeciesKeyAlreadyUsedException,
                                                       UnrecognizedEntryException{
        if(!args[0].equals("ESPÉCIE"))
            throw new UnrecognizedEntryException(args[0]);

        if(_species.get(args[1]) != null)
            throw new SpeciesKeyAlreadyUsedException(args[1]);

        for(Species species : _species.values())
            if(args[2].equalsIgnoreCase(species.getName()))
                throw new SpeciesNameAlreadyUsedException();
        
        Species species = new Species(args[1], args[2]);

        for(Habitat habitat : _habitats.values())
            habitat.changeInfluence(species, Influence.NEU);

        _species.put(args[1], species);
        _changed = true;
    }

    /**
     * Registers a new animal in the hotel.
     * 
     * @param args 0 - type; 1 - animal id; 2 - name; 3 - species id; 
     *             4 - habitat id.
     * @throws AnimalKeyAlreadyUsedException if already exists a 
     *                                       animal with the given id.
     * @throws NoSpeciesFoundException       if there is no species 
     *                                       with 
     *                                       the given id.
     * @throws UnrecognizedEntryException    if the type is unknown.
     */
    public void registerAnimal(String... args) throws AnimalKeyAlreadyUsedException, 
                                                      NoSpeciesFoundException,
                                                      NoHabitatFoundException,
                                                      UnrecognizedEntryException{
        if(!args[0].equals("ANIMAL"))
            throw new UnrecognizedEntryException(args[0]);

        Species species = _species.get(args[3]);

        if(species == null)
            throw new NoSpeciesFoundException(args[3]);

        if(_animals.get(args[1]) != null)
            throw new AnimalKeyAlreadyUsedException(args[1]);
        
        Habitat habitat = _habitats.get(args[4]);

        if(habitat == null)
            throw new NoHabitatFoundException(args[4]);
        
        Animal animal = new Animal(args[1],
                                   args[2],
                                   species,
                                   habitat,
                                   new DefaultAnimalCalculator());
        habitat.addAnimal(animal);
        species.addAnimal(animal);
        _animals.put(args[1], animal);
        _changed = true;
    }

    /**
     * Registers a new tree in the hotel.
     * 
     * @param args 0 - type; 1 - id; 2 - name; 3 - age; 
     *             4 - cleaning difficulty; 5 - leaf type.
     * @throws TreeKeyAlreadyUsedException if already exists a tree 
     *                                     with the given id.
     * @throws UnrecognizedEntryException  if either the type or the 
     *                                     leaf type is unknown.
     */
    public void registerTree(String... args) throws TreeKeyAlreadyUsedException,
                                                    UnrecognizedEntryException{
        if(!args[0].equals("ÁRVORE"))
            throw new UnrecognizedEntryException(args[0]);

        if(_trees.get(args[1]) != null)
           throw new TreeKeyAlreadyUsedException(args[1]);

        Tree tree = switch(args[5]){
            case "CADUCA" -> new Deciduous(args[1], 
                                           args[2], 
                                           Integer.parseInt(args[3]), 
                                           Integer.parseInt(args[4]), 
                                           _currentSeason);
            case "PERENE" -> new Evergreen(args[1],
                                           args[2], 
                                           Integer.parseInt(args[3]),
                                           Integer.parseInt(args[4]), 
                                           _currentSeason);
            default -> throw new UnrecognizedEntryException(args[4]);
        };

        _trees.put(args[1], tree);
        _changed = true;
    }

    /**
     * Registers a new habitat in the hotel. Adds trees to the habitat
     * if provided.
     * 
     * @param args 0 - type; 1 - id; 2 - name; 3 - area; 
     *             4 - trees ids (optional).
     * @throws HabitatKeyAlreadyUsedException if already exists a 
     *                                        habitat with the 
     *                                        given id.
     * @throws UnrecognizedEntryException     if the type is unknown.
     */
    public void registerHabitat(String... args) throws HabitatKeyAlreadyUsedException,
                                                       UnrecognizedEntryException{
        if(!args[0].equals("HABITAT"))
            throw new UnrecognizedEntryException(args[0]);

        if(_habitats.get(args[1]) != null)
            throw new HabitatKeyAlreadyUsedException(args[1]);
        
        Habitat habitat = new Habitat(args[1],
                                      args[2], 
                                      Integer.parseInt(args[3]));

        if(args.length > 4)
            for(String treeId : args[4].split(","))
                habitat.addTree(_trees.get(treeId));

        for(Species species : _species.values())
            habitat.changeInfluence(species, Influence.NEU);

        _habitats.put(args[1], habitat);
        _changed = true;
    }

    /**
     * Registers a new veterinarian in the hotel. Sets the species that
     * the veterinarian is responsible for if provided.
     * 
     * @param args 0 - type; 1 - id; 2 - name; 
     *             3 - species ids (optional).
     * @throws EmployeeKeyAlreadyUsedException if already exists a 
     *                                         veterinarian with 
     *                                         the given id.
     * @throws UnrecognizedEntryException      if the type is unknown.
     */
    public void registerVeterinarian(String... args) throws EmployeeKeyAlreadyUsedException,
                                                            UnrecognizedEntryException{
        if(!args[0].equals("VETERINÁRIO"))
            throw new UnrecognizedEntryException(args[0]);

        if(_employees.get(args[1]) != null)
            throw new EmployeeKeyAlreadyUsedException(args[1]);

        Veterinarian veterinarian = new Veterinarian(args[1],
                                                     args[2],
                                                     new DefaultVeterinarianCalculator());

        if(args.length > 3)
            for(String speciesId : args[3].split(",")){
                Species species = _species.get(speciesId);

                veterinarian.addResponsability(species);
                species.addVeterinarian(veterinarian);
            }

        _employees.put(args[1], veterinarian);
        _changed = true;
    }

    /**
     * Registers a new zookeeper in the hotel. Sets the habitats that
     * the zookeeper is responsible for if provided.
     * 
     * @param args 0 - type; 1 - id; 2 - name; 
     *             3 - habitats ids (optional).
     * @throws EmployeeKeyAlreadyUsedException if already exists a 
     *                                         zookeeper with the 
     *                                         given id.
     * @throws UnrecognizedEntryException      if the type is unknown.
     */
    public void registerZookeeper(String... args) throws EmployeeKeyAlreadyUsedException,
                                                         UnrecognizedEntryException{
        if(!args[0].equals("TRATADOR"))
            throw new UnrecognizedEntryException(args[0]);
        
        if(_employees.get(args[1]) != null)
            throw new EmployeeKeyAlreadyUsedException(args[1]);

        Zookeeper zookeeper = new Zookeeper(args[1],
                                            args[2],
                                            new DefaultZookeeperCalculator());

        if(args.length > 3)
            for(String habitatId : args[3].split(",")){
                Habitat habitat = _habitats.get(habitatId);

                zookeeper.addResponsability(habitat);
                habitat.addZookeeper(zookeeper);
            }

        _employees.put(args[1], zookeeper);
        _changed = true;
    }

    /**
     * Registers a new vaccine in the hotel. Sets the species in which
     * the vaccine can be used if provided.
     * 
     * @param args 0 - type; 1 - id; 2 - name;
     *             3 - species ids (optional).
     * @throws VaccineKeyAlreadyUsedException if already exists a 
     *                                        vaccine with the 
     *                                        given id.
     * @throws UnrecognizedEntryException     if the type is unknown.
     */
    public void registerVaccine(String... args) throws VaccineKeyAlreadyUsedException,
                                                       NoSpeciesFoundException,
                                                       UnrecognizedEntryException{
        if(!args[0].equals("VACINA"))
            throw new UnrecognizedEntryException(args[0]);
        
        if(_vaccines.get(args[1]) != null)
            throw new VaccineKeyAlreadyUsedException(args[1]);

        Vaccine vaccine = new Vaccine(args[1], args[2]);

        if(args.length > 3)
            for(String speciesId : args[3].split(",")){
                Species species = _species.get(speciesId);
                
                if(species != null)
                    vaccine.addSpecies(species);
                else
                    throw new NoSpeciesFoundException(speciesId);
            }
        
        _vaccines.put(args[1], vaccine);
        _changed = true;
    }

    /**
     * Reads text input file and create domain entities.
     *
     * @param filename name of the text input file.
     * @throws ImportFileException
     */
    void importFile(String filename) throws ImportFileException {
	    try(BufferedReader reader = new BufferedReader(
                                    new FileReader(filename));){
            String line;

            while((line = reader.readLine()) != null){
                String[] args = line.split("\\|");

                switch (args[0]) {
                    case "ESPÉCIE" -> registerSpecies(args);
                    case "ANIMAL" -> registerAnimal(args);
                    case "HABITAT" -> registerHabitat(args);
                    case "ÁRVORE" -> registerTree(args);
                    case "VETERINÁRIO" -> registerVeterinarian(args);
                    case "TRATADOR" -> registerZookeeper(args);
                    case "VACINA" -> registerVaccine(args);
                    default -> throw new UnrecognizedEntryException(args[0]);
                }
            }
        } 
        catch(SpeciesNameAlreadyUsedException
              | NoSpeciesFoundException 
              | SpeciesKeyAlreadyUsedException
              | AnimalKeyAlreadyUsedException 
              | NoHabitatFoundException
              | HabitatKeyAlreadyUsedException
              | TreeKeyAlreadyUsedException 
              | EmployeeKeyAlreadyUsedException
              | VaccineKeyAlreadyUsedException e){
            e.printStackTrace();
        }
        catch (IOException | UnrecognizedEntryException e) {
            throw new ImportFileException(filename, e);
        }
    }

    public int showSatisfactionOfAnimal(String id) throws NoAnimalFoundException{
        Animal animal = _animals.get(id);
        
        if(animal != null)
            return animal.satisfaction();
        else
            throw new NoAnimalFoundException(id);
    }

    public void transferToHabitat(String animalId, String habitatId) throws NoAnimalFoundException,
                                                                            NoHabitatFoundException{
        Animal animal = _animals.get(animalId);
        
        if(animal == null)
            throw new NoAnimalFoundException(animalId);

        Habitat habitat = _habitats.get(habitatId);

        if(habitat == null)
            throw new NoHabitatFoundException(habitatId);
        
        animal.getHabitat().removeAnimal(animal);
        habitat.addAnimal(animal);
        animal.setHabitat(habitat);
        _changed = true;
    }

    private void addResponsabilityToVeterinarian(Veterinarian veterinarian, 
                                                 String speciesId) throws NoResponsabilityFoundException{
        Species species = _species.get(speciesId);

        if(species == null)
            throw new NoResponsabilityFoundException(veterinarian.getId(),
                                                     speciesId);
                                    
        veterinarian.addResponsability(species);
        species.addVeterinarian(veterinarian);
    }

    private void addResponsabilityToZookeeper(Zookeeper zookeeper, 
                                              String habitatId) throws NoResponsabilityFoundException{
        Habitat habitat = _habitats.get(habitatId);

        if(habitat == null)
            throw new NoResponsabilityFoundException(zookeeper.getId(),
                                                     habitatId);
                                    
        zookeeper.addResponsability(habitat);
        habitat.addZookeeper(zookeeper);
    }

    public void addResponsability(String employeeId, 
                                  String responsabilityId) throws NoEmployeeFoundException,
                                                                  NoResponsabilityFoundException{
        Employee employee = _employees.get(employeeId);
        
        if(employee == null)
            throw new NoEmployeeFoundException(employeeId);

        if(employee instanceof Veterinarian)
            addResponsabilityToVeterinarian((Veterinarian) employee, 
                                             responsabilityId);

        if(employee instanceof Zookeeper)
            addResponsabilityToZookeeper((Zookeeper) employee, 
                                         responsabilityId);

        _changed = true;
    }

    private void removeResponsabilityFromVeterinarian(Veterinarian veterinarian, 
                                                      String speciesId) throws NoResponsabilityFoundException{
        Species species = _species.get(speciesId);

        if(species == null)
            throw new NoResponsabilityFoundException(veterinarian.getId(),
                                                     speciesId);
                                    
        veterinarian.removeResponsability(species);
        species.removeVeterinarian(veterinarian);
    }

    private void removeResponsabilityFromZookeeper(Zookeeper zookeeper, 
                                                   String habitatId) throws NoResponsabilityFoundException{
        Habitat habitat = _habitats.get(habitatId);

        if(habitat == null)
            throw new NoResponsabilityFoundException(zookeeper.getId(),
                                                     habitatId);
                                    
        zookeeper.removeResponsability(habitat);
        habitat.removeZookeeper(zookeeper);
    }

    public void removeResponsability(String employeeId, 
                                     String responsabilityId) throws NoEmployeeFoundException,
                                                                     NoResponsabilityFoundException{
        Employee employee = _employees.get(employeeId);
        
        if(employee == null)
            throw new NoEmployeeFoundException(employeeId);
                                                                
        if(employee instanceof Veterinarian)
            removeResponsabilityFromVeterinarian((Veterinarian) employee, 
                                                 responsabilityId);

        if(employee instanceof Zookeeper)
            removeResponsabilityFromZookeeper((Zookeeper) employee, 
                                              responsabilityId);

        _changed = true;
    }

    public int showSatisfactionOfEmployee(String id) throws NoEmployeeFoundException{
        Employee employee = _employees.get(id);
        
        if(employee != null)
            return employee.satisfaction();
        else
            throw new NoEmployeeFoundException(id);
    }

    public String addTreeToHabitat(HotelRender visitor, String habitatId,
                                   String treeId, String treeName,
                                   String treeAge, String stdDifficulty,
                                   String type) throws NoHabitatFoundException,
                                                       TreeKeyAlreadyUsedException,
                                                       UnrecognizedEntryException{
        Habitat habitat = _habitats.get(habitatId);

        if(habitat == null)
            throw new NoHabitatFoundException(habitatId);

        registerTree("ÁRVORE", 
                     treeId, 
                     treeName, 
                     treeAge, 
                     stdDifficulty, 
                     type);

        Tree tree = _trees.get(treeId);
        habitat.addTree(tree);
        _changed = true;
        
        tree.accept(visitor, true);
        return visitor.render();
    }

    public void changeHabitatArea(String habitatId, String area) throws NoHabitatFoundException{
        Habitat habitat  = _habitats.get(habitatId);

        if(habitat == null)
            throw new NoHabitatFoundException(habitatId);

        habitat.setArea(Integer.parseInt(area));
        _changed = true;
    }

    public void changeHabitatInfluence(String habitatId,
                                       String speciesId,
                                       String habitatInfluence) throws NoHabitatFoundException,
                                                                       NoSpeciesFoundException{
        Habitat habitat = _habitats.get(habitatId);

        if(habitat == null)
            throw new NoHabitatFoundException(habitatId);

        Species species = _species.get(speciesId);

        if(species == null)
            throw new NoSpeciesFoundException(speciesId);
        
        switch(habitatInfluence){
            case "NEG" -> habitat.changeInfluence(species,
                                                  Influence.NEG);
            case "NEU" -> habitat.changeInfluence(species,
                                                  Influence.NEU);
            case "POS" -> habitat.changeInfluence(species,
                                                  Influence.POS);
        }

        _changed = true;
    }

    public int showGlobalSatisfaction(){
        float satisfaction = 0;

        for(Animal animal : _animals.values())
            satisfaction += animal.satisfaction();
        
        for(Employee employee : _employees.values())
            satisfaction += employee.satisfaction();

        return Math.round(satisfaction);
    }

    public void vaccinateAnimal(String vaccineId,
                                String veterinarianId,
                                String animalId) throws NoVaccineFoundException,
                                                        NoVeterinarianFoundException,
                                                        NoAnimalFoundException,
                                                        WrongVaccineException,
                                                        NoAuthorizationException{
        Vaccine vaccine = _vaccines.get(vaccineId);

        if(vaccine == null)
            throw new NoVaccineFoundException(vaccineId);
        
        Employee employee = _employees.get(veterinarianId);

        if(employee == null || !(employee instanceof Veterinarian))
            throw new NoVeterinarianFoundException(veterinarianId);
        
        Veterinarian veterinarian = (Veterinarian) employee;
        Animal animal = _animals.get(animalId);

        if(animal == null)
            throw new NoAnimalFoundException(animalId);

        if(!veterinarian.canVaccinate(animal))
            throw new NoAuthorizationException(veterinarianId, 
                                               animal.getSpecies().getId());
        
        Vaccination vaccination = new Vaccination(vaccine,
                                                  veterinarian,
                                                  animal);
        
        _vaccinationHistory.add(vaccination);
        animal.addVaccination(vaccination);
        vaccine.addVaccination(vaccination);
        veterinarian.addVaccination(vaccination);
        _changed = true;

        if(vaccination.isWrong())
            throw new WrongVaccineException(vaccine.getId(), animal.getId());
    }

    public String showHabitatAnimals(HotelRender visitor,
                                     Selector<Animal> selector,
                                     String habitatId) throws NoHabitatFoundException{
        Habitat habitat = _habitats.get(habitatId);

        if(habitat == null)
            throw new NoHabitatFoundException(habitatId);

        Collection<Animal> animals = habitat.getAnimals();
        int numberOfAnimals = animals.size();
        int animalsCount = 0;

        for(Animal animal : animals){
            animalsCount++;

            if(selector.ok(animal))
                animal.accept(visitor, animalsCount == numberOfAnimals);
        }

        return visitor.render();
    }

    public String showHabitatTrees(HotelRender visitor,
                                   Selector<Tree> selector,
                                   String habitatId) throws NoHabitatFoundException{
        Habitat habitat = _habitats.get(habitatId);

        if(habitat == null)
            throw new NoHabitatFoundException(habitatId);

        Collection<Tree> trees = habitat.getTrees();
        int numberOfTrees = trees.size();
        int treesCount = 0;

        for(Tree tree : trees){
            treesCount++;

            if(selector.ok(tree))
                tree.accept(visitor, treesCount == numberOfTrees);
        }

        return visitor.render();
    }

    private String showVaccinations(HotelRender visitor,
                                    Selector<Vaccination> selector,
                                    Collection<Vaccination> vaccinations){
        int numberOfVaccinations = vaccinations.size();
        int vaccinationsCount = 0;
                            
        for(Vaccination vaccination : vaccinations){
            vaccinationsCount++;
                            
            if(selector.ok(vaccination))
                vaccination.accept(visitor,
                                    vaccinationsCount == numberOfVaccinations);
        }
                            
        return visitor.render();
    }

    public String showAnimalVaccinations(HotelRender visitor,
                                         Selector<Vaccination> selector,
                                         String animalId) throws NoAnimalFoundException{
        Animal animal = _animals.get(animalId);

        if(animal == null)
            throw new NoAnimalFoundException(animalId);

        return showVaccinations(visitor,
                                selector,
                                animal.getVaccinations());
    }

    public String showVeterinarianVaccinations(HotelRender visitor,
                                               Selector<Vaccination> selector,
                                               String veterinarianId) throws NoVeterinarianFoundException{
        Employee employee = _employees.get(veterinarianId);

        if(employee == null || !(employee instanceof Veterinarian))
            throw new NoVeterinarianFoundException(veterinarianId);

        return showVaccinations(visitor,
                                selector,
                                ((Veterinarian)employee).getVaccinations());
    }

    public String showHotelVaccinations(HotelRender visitor,
                                        Selector<Vaccination> selector){
        return showVaccinations(visitor,
                                selector,
                                _vaccinationHistory);
    }

    public String showHotelHabitats(HotelRender visitor,
                                    Selector<Habitat> selector){
        int numberOfHabitats = _habitats.size();
        int habitatsCount = 0;
                                                            
        for(Habitat habitat : _habitats.values()){
            habitatsCount++;
                                                            
            if(selector.ok(habitat))
                habitat.accept(visitor,
                               habitatsCount == numberOfHabitats);
        }
                                                            
        return visitor.render();
    }

    public String showHotelAnimals(HotelRender visitor,
                                   Selector<Animal> selector){
        int numberOfAnimals = _animals.size();
        int animalsCount = 0;
                                                            
        for(Animal animal : _animals.values()){
            animalsCount++;
                                                            
            if(selector.ok(animal))
                animal.accept(visitor,
                              animalsCount == numberOfAnimals);
        }
                                                            
        return visitor.render();
    }

    public String showHotelEmployees(HotelRender visitor,
                                     Selector<Employee> selector){
        int numberOfEmployees = _employees.size();
        int employeesCount = 0;
                                                            
        for(Employee employee : _employees.values()){
            employeesCount++;
                                                            
            if(selector.ok(employee))
                employee.accept(visitor,
                                employeesCount == numberOfEmployees);
        }
                                                            
        return visitor.render();
    }

    public String showHotelVaccines(HotelRender visitor,
                                    Selector<Vaccine> selector){
        int numberOfVaccines = _vaccines.size();
        int vaccinesCount = 0;
                                                            
        for(Vaccine vaccine : _vaccines.values()){
            vaccinesCount++;
                                                            
            if(selector.ok(vaccine))
                vaccine.accept(visitor,
                               vaccinesCount == numberOfVaccines);
        }
                                                            
        return visitor.render();
    }

    public int numberOfHabitats(){
        return _habitats.size();
    }
}
