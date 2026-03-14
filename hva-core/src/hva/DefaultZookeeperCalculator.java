package hva;

import java.io.Serial;
import java.io.Serializable;

public class DefaultZookeeperCalculator implements ZookeeperCalculator,
                                                   Serializable{
    @Serial
    private static final long serialVersionUID = 202410212342L;

    private float habitatWork(Habitat habitat){
        float work = 0;

        for(Tree tree : habitat.getTrees())
            work += tree.cleaningEffort();

        return work
               + habitat.getArea()
               + 3*habitat.population();
    }

    public int calculateSatisfaction(Zookeeper zookeeper){
        float work = 0;

        for(Habitat habitat : zookeeper.getHabitats()){
            int numberOfZookeepers = habitat.numberOfZookeepers();

            if(numberOfZookeepers > 0)
                work += habitatWork(habitat)/habitat.numberOfZookeepers();
            else
                work += habitatWork(habitat);
        }

        return Math.round(300 - work);
    }
}
