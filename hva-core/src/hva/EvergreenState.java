package hva;

public abstract class EvergreenState extends TreeState{
    private Evergreen _tree;

    public EvergreenState(Evergreen tree, int seasonDifficulty,
                          LeafStage leafState){
        super(seasonDifficulty, leafState);
        _tree = tree;
    }

    public Evergreen getTree(){
        return _tree;
    }
}
