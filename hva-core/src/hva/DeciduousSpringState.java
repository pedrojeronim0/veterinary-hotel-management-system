package hva;

public class DeciduousSpringState extends DeciduousState{
    public DeciduousSpringState(Deciduous tree){
        super(tree, 0, LeafStage.GERARFOLHAS);
    }

    public void advanceSeason(){
        Deciduous tree = this.getTree();
        tree.setState(new DeciduousSummerState(tree));
    }
}
