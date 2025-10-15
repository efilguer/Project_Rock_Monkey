import java.util.Scanner;

/**
 * EXISTING USERS ONLY
 * Homepage only Displays the data:
 * 1. Snapshot (Current Grade; # of times)
 * 2. Target Grade
 * 3. Target Techniques for the (week/months/year?)
 * 
 */
public class Homepage {
    private int dataChoice;
    Scanner scan;

    Homepage(){
        scan = new Scanner(System.in);
    }

    private void dataEntryMessage(){
        System.out.println("Do you want to enter climbing data?");
        System.out.println("Enter 1: Yes or Enter 2: No");
    }

    /**
     * Asks user if they want to enter climbing data
     * @return
     */
    private int askForDataEntry(){ 
        dataEntryMessage();
        dataChoice = scan.nextInt();
        return dataChoice;
    }

    private void showStatsFromDatabase(){
        System.out.println("SHOW SAMPLE STATUS HERE");
        System.out.println("Stats are the following: ");
        System.out.println("============================= ");
        System.out.println("Grade: V4");
        System.out.println("Number of V4s: 11");
        System.out.println("Highest Grade climbed: V8");
        System.out.println("Projects:");
        System.out.println("============================= ");
    }

    private void displayWelcomeMessage(){
        System.out.println("Welcome to Project Rock Monkey");
        System.out.println("============================= ");
    }
    
    public void run(){
        displayWelcomeMessage();
        showStatsFromDatabase();
        askForDataEntry();
        
    }

}
