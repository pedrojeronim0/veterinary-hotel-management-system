package hva;

public abstract class DeciduousState extends TreeState{
    private Deciduous _tree;

    public DeciduousState(Deciduous tree, int seasonDifficulty,
                          LeafStage leafState){
        super(seasonDifficulty, leafState);
        _tree = tree;
    }

    public Deciduous getTree(){
        return _tree;
    }
}
