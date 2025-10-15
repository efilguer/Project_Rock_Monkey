import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TakeSampleInput{
    Map<String, Integer> currentTracker;

    public TakeSampleInput(){
        //constructors
        this.currentTracker = new HashMap<String, Integer>();
    }

    public void askUserInput(){
        Scanner scanner = new Scanner (System.in);
        //Find how many crimps
        System.out.println("Number of crimp moves: ");
        Integer crimpInput = scanner.nextInt();
        currentTracker.put("Crimp", crimpInput);

        //Find how many slopers
        System.out.println("Number of Sloper moves: ");
        Integer sloperInput = scanner.nextInt();
        currentTracker.put("Sloper", sloperInput);

        //Find how many heel hooks
        System.out.println("Number of Heel Hook moves: ");
        Integer heelHookInput = scanner.nextInt();
        currentTracker.put("Heel hooks", heelHookInput);

        //Find how many toe hooks
        System.out.println("Number of Toe Hook moves: ");
        Integer toeHookInput = scanner.nextInt();
        currentTracker.put("Toe Hook", toeHookInput);

        scanner.close();
    }

    public void printInput(){
        for(String action : currentTracker.keySet()){
            System.out.println(action+ ": "+ currentTracker.get(action));
        }
    }

    public static void main (String [] args){
        TakeSampleInput ti = new TakeSampleInput();
        ti.askUserInput();
        ti.printInput();
    }
}