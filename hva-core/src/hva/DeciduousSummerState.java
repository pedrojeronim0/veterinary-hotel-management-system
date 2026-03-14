package hva;

public class DeciduousSummerState extends DeciduousState{
    public DeciduousSummerState(Deciduous tree){
        super(tree, 1, LeafStage.COMFOLHAS);
    }

    public void advanceSeason(){
        Deciduous tree = this.getTree();
        tree.setState(new DeciduousAutumnState(tree));
    }
}
