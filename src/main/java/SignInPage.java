import java.util.Scanner;

public class SignInPage {

    private String email;
    private String password;
    Scanner scan;

    SignInPage(){
        scan = new Scanner (System.in);
    }

    private String emailPrompt(){
        String message = "What is the email associated with the account?";
        return message;
    }

    private String passwordPrompt(){
        String message = "Password associated with the email: ";
        return message;

    }

    private String noEmailError(){
        String message = "No email entered. Try again.";
        return message;
    }

    private String invalidEmailError(){
        String message = "Email is invalid. Try again";
        return message;
    }

    private String noPasswordError(){
        String message = "No password entered. Try again.";
        return message;
    }

    private void askUserEmail(){
        while(true){
            System.out.println(emailPrompt());
            email = scan.nextLine();
            
            if(email.isBlank()== true || email.isEmpty() == true){
                System.out.println(noEmailError());
                continue;
            }else if(checkEmailFormat(email) == false){
                System.out.println(invalidEmailError());
                continue;
            }else{
                break;
            }
        }
    }

    private boolean checkEmailFormat(String email_ad){
        String regex = "^[a-zA-Z0-9_+&*-]+(?:\\."+
        "[a-zA-Z0-9_+&*-]+)*@" +
        "(?:[a-zA-Z0-9-]+\\.)+[a-z" +
        "A-Z]{2,7}$";

        if(email_ad.matches(regex)){
            return true;
        }
        return false;
    }
    
    private void askUserPassword(){
        while(true){
            System.out.println(passwordPrompt());
            password = scan.nextLine();
            
            if(password.isBlank()==true || password.isEmpty() == true) {
                System.out.println(noPasswordError());
                continue;
            }else{
                break;
            }
        }
        
    }

    protected String getEmail(){
        return email;
    }

    protected String getPassword(){
        return password;
    }

    public void run(){
        askUserEmail();
        askUserPassword();
    }
}
