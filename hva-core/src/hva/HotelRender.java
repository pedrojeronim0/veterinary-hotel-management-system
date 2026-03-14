package hva;

public interface HotelRender {
    public void visit(Animal animal, boolean last);
    public void visit(Habitat habitat, boolean last);
    public void visit(Deciduous deciduous, boolean last);
    public void visit(Evergreen evergreen, boolean last);  
    public void visit(Veterinarian veterinarian, boolean last); 
    public void visit(Zookeeper zookeeper, boolean last);
    public void visit(Vaccine vaccine, boolean last);
    public void visit(Vaccination vaccination, boolean last);
    public String render();     
}
