import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

public class FindUserInDatabase {
    String url;
    String username;
    String password;
    String driverClass;
    Boolean isUserPresent;
    SignInPage sp = new SignInPage();
    PasswordProtect pp = new PasswordProtect();

    FindUserInDatabase(){
        sp.run();
    }

    private String getEmail(){
        String email = sp.getEmail();
        return email;
    }

    private String getPassword(){
        String pass = sp.getPassword();
        return pass;
    }

    private void getDatabaseConfiguration(){
        Properties config = new Properties();
        try(FileInputStream fis = new FileInputStream("/home/locutus/Documents/Tech_Projects/code/Project_Rock_Monkey/Project_Rock_Monkey/src/main/resources/dbconfig.properties")){
            //load properties file to obtain configuration details
            config.load(fis);
    
            //assign to class vars
            this.url=config.getProperty("db.mysql.url");
            this.username=config.getProperty("db.mysql.user");
            this.password=config.getProperty("db.mysql.password");
            this.driverClass= config.getProperty("db.mysql.driver");
            fis.close();
        }catch (FileNotFoundException e){
            System.out.println("File not Found: "+ e.getMessage());
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    private boolean findUserEmail(){
        //query
        String userEmail = getEmail();
        String query = "SELECT email FROM Users WHERE email= ?";
        
        try{
            //connect to database
            getDatabaseConfiguration();

            //load driver class
            Class.forName(driverClass);

            //Establish Database Connection
            Connection connect = DriverManager.getConnection(url, username, password);
            PreparedStatement preparedStatement = connect.prepareStatement(query);

            //set parameter to find email entered by user
            preparedStatement.setString(1, getEmail());

            //Execute query
            ResultSet resultSet= preparedStatement.executeQuery();

            while(resultSet.next()){
                String emailFromDB = resultSet.getString("email");
                if(emailFromDB.equals(userEmail)){
                    return true;
                }
            }

        }catch(SQLException e){
            e.printStackTrace();
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }

        return false;
    }

    private String findUserPassword(){
        //get password entered by user
        String userEmail = getEmail();
        String query = "SELECT password_hash FROM Users WHERE email= ?";
        
        try{
            //connect to database
            getDatabaseConfiguration();

            //load driver class
            Class.forName(driverClass);

            //Establish Database Connection
            Connection connect = DriverManager.getConnection(url, username, password);
            PreparedStatement preparedStatement = connect.prepareStatement(query);

            //set parameter to find email entered by user
            preparedStatement.setString(1, userEmail);

            //Execute query
            ResultSet resultSet= preparedStatement.executeQuery();

            while(resultSet.next()){
                String hashedPass = resultSet.getString("password_hash");
                return hashedPass;
            }

        }catch(SQLException e){
            e.printStackTrace();
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }catch(NullPointerException e){
            e.printStackTrace();
        }
        return null;
    }

    private boolean verifyUserPass(){
        Boolean doPasswordsMatch = false;
        String userEnteredPassword = getPassword();
        String passwordFromDatabase = findUserPassword();

        if(passwordFromDatabase != null){
            doPasswordsMatch = pp.verify(userEnteredPassword, passwordFromDatabase);
        }
        return doPasswordsMatch;
    }

    private boolean doesUserExist(){
        if (verifyUserPass() == true && findUserEmail() == true){
            System.out.println("Loading Home Page...");
            isUserPresent = true;
            return true;
        }else if (findUserEmail() == true && verifyUserPass()== false){
            System.out.println("You entered the wrong password. Try again.");
        }else{
            System.out.println("No email or password associated with account. Please Sign up.");
        }
        isUserPresent = false;
        return false;
    }

    public boolean isUserVerified(){
        return isUserPresent;
    }

    public void run(){ 
        doesUserExist();
    }

    public static void main(String [] args){
        FindUserInDatabase fd = new FindUserInDatabase();
        fd.run();
    }
}
