package hva;

public class WrongVaccinationsSelector extends Selector<Vaccination>{
    public boolean ok(Vaccination vaccination){
        return vaccination.isWrong();
    }
}
