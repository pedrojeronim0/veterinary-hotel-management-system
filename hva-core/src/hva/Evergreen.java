package hva;

public class Evergreen extends Tree{
    private EvergreenState _state = new EvergreenSpringState(this);

    public Evergreen(String id, String name, int std_difficulty,
                     int age, Season season){
        super(id, name, std_difficulty, age, season);
    }

    public LeafStage getLeafStage(){
        return _state.getLeafStage();
    }

    public void setState(EvergreenState state){
        _state = state;
    }

    public double cleaningEffort(){
        return this.getStdDifficulty()*_state.getSeasonDifficulty() 
               + Math.log(this.getAge() + 1);
    }

    public void advanceSeason(Season season){
        this.checkAge(season);
        _state.advanceSeason();
    }

    public void accept(HotelRender visitor, boolean last){
        visitor.visit(this, last);
    }
}