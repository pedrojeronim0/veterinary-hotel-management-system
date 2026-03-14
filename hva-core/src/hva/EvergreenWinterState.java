package hva;

public class EvergreenWinterState extends EvergreenState{
    public EvergreenWinterState(Evergreen tree){
        super(tree, 1, LeafStage.LARGARFOLHAS);
    }

    public void advanceSeason(){
        Evergreen tree = this.getTree();
        tree.setState(new EvergreenSpringState(tree));
    }
}