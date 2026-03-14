package hva;

public class DeciduousWinterState extends DeciduousState{
    public DeciduousWinterState(Deciduous tree){
        super(tree, 5, LeafStage.SEMFOLHAS);
    }

    public void advanceSeason(){
        Deciduous tree = this.getTree();
        tree.setState(new DeciduousSpringState(tree));
    }
}
