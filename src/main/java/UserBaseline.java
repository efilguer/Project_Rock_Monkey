import java.util.HashMap;
import java.util.Hashtable;
import java.util.TreeMap;

/**
 * Class to establish a user's baseline.
 * 
 * Baseline will only be established once the new user is verified
 * from the databse that they are indeed a new user 
 * 
 * The class has a marker isbaselineestablished to verify that
 * there's a baseline the program can build off of in the database
 * 
 * What essentially this class should do are the ff.:
 * 1. Ask user for data to establish the baseline
 * 2. Process the entered data to determine the user's current bouldering grade
 * 3. Add the current grade to the database
 * 
 * Pseudocode for highest grade
 * 
 * Iterate through all of the grades and get the latest 
 * grade with a value greater than 3.
 * 
 * For example, if the highest grade is V6 but the value is only 2
 * that doesn't count.
 * 
 * 
 */
public class UserBaseline{
    Boolean isBaselineEstablished = false; //new user hasn't created baseline yet
    
    //Add levels
    Beginner beginner = new Beginner();
    Intermediate intermediate = new Intermediate();
    Advanced advanced = new Advanced();

    
    private HashMap<String,Integer> askBeginnerBaseline(){
        return beginner.runBaseline();
    }

    private Hashtable<String,Integer> askBeginnerLimit(){
        return beginner.runLimit();
    }

    private void askIntermediateBaseline(){
        //intermediate.run(); 
    }

    private void askAdvancedBaseline(){
        //advanced.run();
    }

    /**
     * This is used to sort all the hashmaps from
     * beginner to advanced; used only before the 
     * data is moved to the database
     * 
     * Treemap is used here since treemaps are always sorted.
     * 
     * @param hashmap
     * @return
     */
    private TreeMap <String, Integer> sortHashMap(HashMap<String, Integer> hashmap){
        TreeMap <String, Integer> sortedMap = new TreeMap<>();
        sortedMap.putAll(hashmap);
        return sortedMap;
    }

    
    
    public void run(){
        HashMap<String, Integer> beginnerLimit = askBeginnerBaseline();
        //sort the HashMap first
        sortHashMap(beginnerLimit);
        
        String current_grade = "";
        int number_of_climbs = 0;

        for(String key: beginnerLimit.keySet()){
            number_of_climbs = beginnerLimit.get(key); //update variable everytime it finds a grade with climbs 3 or higher

            if(number_of_climbs >=3){
                current_grade = key;
            }
        }
        //System.out.println("Key of the highest grade: "+ current_grade);
    }

    public static void main (String [] agrs){
        UserBaseline ub = new UserBaseline();
        ub.run();
    }
}