package hva;

import java.io.Serial;
import java.io.Serializable;

public abstract class TreeState implements Serializable{
    @Serial
    private static final long serialVersionUID = 202410150016L;

    private int _seasonDifficulty;
    private LeafStage _leafStage;

    public TreeState(int seasonDifficulty,
                     LeafStage leafState){
        _seasonDifficulty = seasonDifficulty;
        _leafStage = leafState;
    }

    public int getSeasonDifficulty(){
        return _seasonDifficulty;
    }

    public LeafStage getLeafStage(){
        return _leafStage;
    }

    public abstract void advanceSeason();
}
