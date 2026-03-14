package hva;

public class EvergreenAutumnState extends EvergreenState{
    public EvergreenAutumnState(Evergreen tree){
        super(tree, 1, LeafStage.COMFOLHAS);
    }

    public void advanceSeason(){
        Evergreen tree = this.getTree();
        tree.setState(new EvergreenWinterState(tree));
    }
}