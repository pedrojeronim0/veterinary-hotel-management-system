package hva;

public class NoSpeciesVeterinarianSelector extends Selector<Employee>{
    public boolean ok(Employee employee){
        return (employee instanceof Veterinarian)
                && (((Veterinarian) employee).getSpecies().size() == 0);
    }
}
