package hva;

import java.io.Serial;
import java.io.Serializable;

public abstract class Tree implements Serializable{
    @Serial
    private static final long serialVersionUID = 202410101930L;

    private String _id;
    private String _name;
    private int _age;
    private int _stdDifficulty;
    private Season _firstSeason;

    public Tree(String id, String name, int age, int stdDifficulty, 
                Season season){
        _id = id;
        _name = name;
        _stdDifficulty = stdDifficulty;
        _age = age;
        _firstSeason = season;
    }

    public String getId(){
        return _id;
    }

    public String getName(){
        return _name;
    }

    public int getAge(){
        return _age;
    }

    public void checkAge(Season season){
        if(_firstSeason.equals(season))
            _age++;
    }

    public int getStdDifficulty(){
        return _stdDifficulty;
    }

    public abstract void accept(HotelRender visitor, boolean last);
    public abstract double cleaningEffort();
    public abstract void advanceSeason(Season season);
}

