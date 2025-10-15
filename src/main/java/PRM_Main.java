public class PRM_Main {
    FindUserInDatabase fd;

    private int runWelcomePageOutput(){
        WelcomePage wp = new WelcomePage();
        return wp.run();
    }
     
    private void runSignUpClass(){
        AddUserToDatabase ad = new AddUserToDatabase();
        ad.run();
    }

    private void runSignInClass(){
        fd = new FindUserInDatabase();
        fd.run();
    }

    private boolean isUserVerified(){
        return fd.isUserVerified();
    }

    private void getHomePage(){
        Homepage hp = new Homepage();
        hp.run();
    }

    public static void main(String args[]){
        PRM_Main pm = new PRM_Main();
        int choice = pm.runWelcomePageOutput();
        
        if(choice == 1){
            //run sign up class
            System.out.println("Loading sign up class...");
            pm.runSignUpClass();
        }else{
            //run login class
            System.out.println("Login here: ");
            pm.runSignInClass();
            if(pm.isUserVerified()== true){
                //run welcome page
                pm.getHomePage();
            }
        }   
    }
    
}
