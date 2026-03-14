package hva;

public class EvergreenSummerState extends EvergreenState{
    public EvergreenSummerState(Evergreen tree){
        super(tree, 1, LeafStage.COMFOLHAS);
    }

    public void advanceSeason(){
        Evergreen tree = this.getTree();
        tree.setState(new EvergreenAutumnState(tree));
    }
}
