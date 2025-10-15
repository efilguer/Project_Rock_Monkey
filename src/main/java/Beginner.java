import java.util.HashMap;
import java.util.Hashtable;

public class Beginner {
    Baseline base = new Baseline();

    private HashMap<String, Integer> beginnerBaseline(){
        return base.askClimbingBaseline(0, 3);
    }

    private Hashtable<String,Integer> beginnerLimit(){
        return base.askClimbingLimit(0, 3);
    }

    public HashMap<String, Integer> runBaseline(){
        System.out.println("runbaseline from Beginner Class");
        return beginnerBaseline();
    }

    public Hashtable<String, Integer> runLimit(){
        return beginnerLimit();
    }

}
