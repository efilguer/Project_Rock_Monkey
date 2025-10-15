import java.util.Hashtable;
import java.util.Scanner;

/**
 * prompts will be used to establish baseline AND 
 * used for recurring climbing data
 */
public class Prompts {
    Hashtable<String, Integer> gradeTable;
    Hashtable<String, Integer> flashTable;
    Scanner scan;

    Prompts(){
        scan = new Scanner(System.in);
        gradeTable = new Hashtable<String, Integer>();
        flashTable = new Hashtable<String, Integer>();
    }

    private Hashtable<String, Integer> askBeginnerBaseline(){
        int counter = 1;
        while(counter < 4){
            System.out.println("How many times have you climbed V"+counter+"? ");
            int climbs = scan.nextInt();
            String grade = "V"+counter;
            gradeTable.put(grade, climbs);
            counter++;
        }

        return gradeTable;
    }

    private Hashtable<String, Integer> askIntermediateBaseline(){
        int counter = 4;
        while(counter < 7){
            System.out.println("How many times have you climbed V"+counter+"? ");
            int climbs = scan.nextInt();
            String grade = "V"+counter;
            gradeTable.put(grade, climbs);
            counter++;
        }

        return gradeTable;
    }

    private Hashtable<String, Integer> askAdvancedBaseline(){
        int counter = 7;
        while(counter < 10){
            System.out.println("How many times have you climbed V"+counter+"? ");
            int climbs = scan.nextInt();
            String grade = "V"+counter;
            gradeTable.put(grade, climbs);
            counter++;
        }

        return gradeTable;
    }

    private Hashtable<String, Integer> askBeginnerLimit(){
        int counter = 1;
        while(counter < 4){
            System.out.println("Estimated percentage of flashing V"+counter+". Enter 1-100?");
            int climbs = scan.nextInt();
            if(climbs <= 100){
                String grade = "V"+counter;
                flashTable.put(grade, climbs);
            }else{
                System.out.println("Percentage entered is over a 100. This is not a thing. Try again lol.");
                continue;
            }
            counter++;

        }
        return flashTable;
    }

    private Hashtable<String, Integer> askIntermediateLimit(){
        int counter = 4;
        while(counter < 7){
            System.out.println("Estimated percentage of flashing V"+counter+". Enter 1-100?");
            int climbs = scan.nextInt();
            if(climbs <= 100){
                String grade = "V"+counter;
                flashTable.put(grade, climbs);
            }else{
                System.out.println("Percentage entered is over a 100. This is not a thing. Try again lol.");
                continue;
            }
            counter++;
        }
        return flashTable;
    }

    private Hashtable<String, Integer> askAdvancedLimit(){
        int counter = 7;
        while(counter < 10){
            System.out.println("Estimated percentage of flashing V"+counter+". Enter 1-100?");
            int climbs = scan.nextInt();
            if(climbs <= 100){
                String grade = "V"+counter;
                flashTable.put(grade, climbs);
            }else{
                System.out.println("Percentage entered is over a 100. This is not a thing. Try again lol.");
                continue;
                
            }
            counter++;
        }
        return flashTable;
    }

    private void askLevel(){
        System.out.println("What level would you consider yourself?: ");
        System.out.println("Enter: Beginner- if you've climbed from V1-V3");
        System.out.println("Enter: Intermediate- if you've climbed from V4-V6");
        System.out.println("Enter: Advanced- if you've climbed from V6-V 9");
        System.out.println();
        
        if(scan.hasNextLine()){
            String level = scan.nextLine();

            if(level.toLowerCase().equals("beginner")){
                askBeginnerBaseline();
                askBeginnerLimit();
            }

            if(level.toLowerCase().equals("intermediate")){
                askBeginnerBaseline();
                askBeginnerLimit();
                askIntermediateBaseline();
                askIntermediateLimit();
            }

            if(level.toLowerCase().equals("advanced")){
                askBeginnerBaseline();
                askBeginnerLimit();
                askIntermediateBaseline();
                askIntermediateLimit();
                askAdvancedBaseline();
                askAdvancedLimit();
            }
        }
    }

    public void run(){
        askLevel();
    }
    
    
}
