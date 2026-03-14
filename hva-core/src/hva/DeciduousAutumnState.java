package hva;

public class DeciduousAutumnState extends DeciduousState{
    public DeciduousAutumnState(Deciduous tree){
        super(tree, 2, LeafStage.LARGARFOLHAS);
    }

    public void advanceSeason(){
        Deciduous tree = this.getTree();
        tree.setState(new DeciduousWinterState(tree));
    }
}
