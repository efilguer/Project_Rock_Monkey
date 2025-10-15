import java.util.Scanner;

/**
 * Class for user sign up page
 * 
 * User gets a prompt for
 * Name, Email, Password
 * 
 * Developer:
 * 04/30/2023 - version 1 - Locutus B.
 */
public class SignUpPage {
    protected String name;
    protected String email;
    protected String password;
    protected String submitInfo;
    protected String reEntryChoice;
    private Scanner scan;

    SignUpPage (){
        //new constructor to initialize scanner class
        scan = new Scanner(System.in);
    }
    /**
     * prompt for user to enter name
     * @return prompt
     */
    private String whatsYourName(){
        String message = "Enter name: ";
        return message;
    }

    /**
     * prompt for user to enter email
     * @return prompt
     */
    private String whatsYourEmail(){
        String message= "Enter email: ";
        return message;
    }

    private String whatsYourPassword(){
        String message = "Enter Password 5-30 characters long:";
        return message;
    }
    
    /**
     * prompt for user to enter name 
     * if scanner reads empty string
     * @return prompt
     */
    private String noNameWarning(){
        String message = "Enter a Name to continue";
        return message;
    }

    /**
     * prompt for user to enter an email
     * if scanner reads empty string
     * @return a message to enter an email address
     */
    private String noEmailWarning(){
        String message = "Enter an Email to continue";
        return message;
    }
    
    /**
     * prompt for user to enter a password
     * if scanner reads an empty string
     * @return a message to enter a password
     */
    private String noPasswordWarning(){
        String message = "No password is entered. Enter a password to continue.";
        return message;
    }

    /**
     * prompt for user to enter a valid email
     * if email is invalid
     * @return
     */
    private String invalidEmailWarning(){
        String message = "Email format is invalid";
        return message;
    }

    /**
     * prompt for user to enter a valid password
     * if password is invalid
     * @return a message to enter a valid password
     */
    private String invalidPasswordWarning(){
        String message = "Password does not meet minimum number of characters or it contains invalid characters.Only '-' & '!' special characters are allowed. Try again";
        return message;
    }

    
    /**
     * Asks user's name
     * @return user's username
     */
    private String askName(){
        while(true){
            //this.scan = new Scanner(System.in);
            System.out.println(whatsYourName()); 
            if(scan.hasNextLine()){
                this.name = scan.nextLine();
            }
            
            if(!name.isEmpty()){
                return this.name;
            }else{
                System.out.println(noNameWarning());
                continue;
            }
        }
    }



    /**
     * Asks user's email and checks if user's email is a valid 
     * format
     * @return valid user email 
     */
    private String askEmail(){
        
        while(true){
            //this.scan = new Scanner(System.in);
            System.out.println(whatsYourEmail());

            if(scan.hasNextLine()){
                this.email = scan.nextLine();
            }

            if(!email.isEmpty() && isEmailValid(email) == true){
                return this.email; 
            }else if(email.isEmpty() == true){
                System.out.println(noEmailWarning());
            }else{
                System.out.println(invalidEmailWarning());
            }
        }
       
    }

    /**
     * method that asks user to enter a password
     * between 8-15 characters
     * @return
     */
    private String askPassword(){
        
        while(true){
            //this.scan = new Scanner(System.in);
            System.out.println(whatsYourPassword());

            if(scan.hasNextLine()){
                this.password = scan.nextLine();
            }
            
            if(!password.isEmpty() && isPasswordValid(password) == true){
                return password;
            }else if(password.isEmpty() == true){
                System.out.println(noPasswordWarning());
            }else{
                System.out.println(invalidPasswordWarning());
            }
        }
        
    }

    /**
     * checks the validity of an email address
     * 
     * if the email parameter matches regex format
     * method returns true, if not returns false.
     * @param email
     * @return boolean if email is valid /invalid
     */
    private boolean isEmailValid(String email){
        String regex = "^[a-zA-Z0-9_+&*-]+(?:\\."+
        "[a-zA-Z0-9_+&*-]+)*@" +
        "(?:[a-zA-Z0-9-]+\\.)+[a-z" +
        "A-Z]{2,7}$";

        if(email.matches(regex)){
            return true;
        }
        return false;
    }
    
    /**
     * Checks if password from askPassword() is valid
     * @param password
     * @return a valid password
     * 
     * regex ^[a-zA-Z0-9-]
     * ^:start of the string
     * [a-zA-Z0-9-!]: the characters allowed
     * {5,30}: minimum length of string is 5 and max is 30
     * 
     * this means that [a-zA-Z0-9-!] a combination of the following
     * has to occur at least 5 times. At most, a combination is 
     * 30 times in a string
     */
    private boolean isPasswordValid(String password){
        String regex = "^[a-zA-Z0-9-!]{5,30}$";
        if(password.matches(regex)){
            return true;
        }
        return false;
    }

    private String validateSubmissionMessage(){
        String message = "Are you sure you want to submit entry? Enter yes OR no";
        return message;
    }

    private String validateReEntryMessage(){
        String message = "Do you want to re-enter information? Enter yes OR no";
        return message;
    }

    private boolean toSubmitEntry(){
        while (true){
            //this.scan = new Scanner(System.in);
            System.out.println(validateSubmissionMessage());

            submitInfo = scan.nextLine().toLowerCase();
            if(submitInfo.equals("yes")){
                return true;
            }
            return false;
        }
    }
    
    private boolean toReEnter(){
        while (true){
            //this.scan = new Scanner(System.in);
            System.out.println(validateReEntryMessage());

            reEntryChoice = scan.nextLine().toLowerCase();
            if(reEntryChoice.equals("yes")){
                return true;
            }
            return false;
        }
    }

    public String getReEntryChoice(){
        return reEntryChoice;
    }

    public String getSubmissionChoice(){
        return submitInfo;
    }

    /**
     * only method that will be able to access private 
     * methods in this class
     */
    public void run(){        
        while (true){ 
            askName();
            askEmail();
            askPassword();

            boolean askUserToSubmit = toSubmitEntry();
            boolean askUserToReEnter = toReEnter();
            
            if(askUserToSubmit == true && askUserToReEnter == false){
                return;
            }else if(askUserToSubmit == false && askUserToReEnter == false){
                return;
            }else{
                continue;
            }
        }
    }

}
