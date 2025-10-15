import java.util.Scanner;

public class WelcomePage {
    Scanner scan;

    WelcomePage(){
        scan = new Scanner(System.in);
    }

    private String welcomePrompt(){
        String prompt = "Enter 1: Sign up or Enter 2: Login";
        return prompt;
    }

    private Boolean checkUserInput(Integer number){
        //check if answer only contains 1 or 2
        //if it contains any other number, prompt is asked again
        if (number == 1 || number == 2){
            return true;
        }
        return false;
    }

    private Integer userSignupOrLogin(){
        Integer answer;
        while(true){
            System.out.println(welcomePrompt());
            answer = scan.nextInt();
            if(checkUserInput(answer) == true){
                break;
            }
            else{
                continue; //invalid input
            }
        }
        return answer;
    }

    public int run(){
        WelcomePage wp = new WelcomePage(); 
        return wp.userSignupOrLogin();
    }
}
