package hva;

public class EvergreenSpringState extends EvergreenState{
    public EvergreenSpringState(Evergreen tree){
        super(tree, 2, LeafStage.GERARFOLHAS);
    }

    public void advanceSeason(){
        Evergreen tree = this.getTree();
        tree.setState(new EvergreenSummerState(tree));
    }
}
