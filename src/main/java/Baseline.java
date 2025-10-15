import java.util.HashMap;
import java.util.Hashtable;
import java.util.Scanner;

public class Baseline {
    Scanner scan = new Scanner(System.in);

    HashMap<String, Integer> askClimbingBaseline(int lowestGrade, int highestGrade){
        System.out.println("Baseline class: askclimbing baseline run");
        HashMap<String, Integer> gradeTable = new HashMap<>();
        //boolean check = false;
        
        while(lowestGrade <= highestGrade){
            System.out.println("How many times have you climbed V"+lowestGrade+"? ");
            
            if(scan.hasNextInt()){ //checks if number and adds to hashmap
                System.out.println("number");
                int climbs = scan.nextInt();
                String grade = "V"+lowestGrade;
                gradeTable.put(grade, climbs);
                lowestGrade++;
                continue;
            }else {//checks if non-number
                System.out.println("input only accepts numbers");
                scan.next(); //consumer invalid input
            }
        }

        return gradeTable;
    }

    /**
     * 
     * @param string
     * @return
     */
    private boolean findChracter(String string){
        for(int i = 0; i< string.length(); i++){
            if(Character.isLetter(string.charAt(i))){
                return false;
            }
        }
        return true;
    }

    Hashtable<String, Integer> askClimbingLimit(int lowestGrade, int highestGrade){
        Hashtable<String, Integer> flashTable = new Hashtable<>();

        while(lowestGrade <= highestGrade){
            System.out.println("Estimated percentage of flashing V"+lowestGrade+". Enter 1-100?");
            int percentage = scan.nextInt();

            if(percentage <= 100){
                String grade = "V"+lowestGrade;
                flashTable.put(grade, percentage);
            }else{
                System.out.println("Percentage entered is over a 100. This is not a thing. Try again lol.");
                continue;
            }
            lowestGrade++;

        }
        return flashTable;
    }
    

}
