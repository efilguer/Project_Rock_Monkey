import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;

public class AddUserToDatabase {
    //Connection parameters
    private String driverClass; 
    private String url;
    private String username;
    private String password;

    //sign up page prompts to get user input
    SignUpPage sp = new SignUpPage();

    //Password Protect class to hash password
    PasswordProtect pp = new PasswordProtect();

    /**
     * constructor runs sign up page upon init
     */
    AddUserToDatabase(){
        sp.run();
    }

    /**
     * 
     * @return user's name from sign up page
     */
    private String getUserName(){
        String user_name = sp.name;
        return user_name;
    }
    

    /**
     * 
     * @return user email from sign up page
     */
    private String getEmail(){
        String email= sp.email;
        return email;
    }


    /**
     * 
     * @return user's password from sign up page
     */
    private String getPassword(){
        String password = sp.password;
        String hashedPass = pp.run(password);
        return hashedPass;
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

    /**
     * Connection = represents a connection to the database
     * 
     * PreparedStatement = represents a precompiled SQL statement
     * that can be executed multiple times with different parameters
     * (NOTE: ordering doesn't matter AND indexing is important to 
     * bind values to the table columns in the database-- numbers are for 
     * binding purposes only)
     * 
     * ResultSet = used to retreive manipulate the result returned
     * by a query
     */
    private void addUserToDB(){
        //SQL statement to insert data into the table
        String query = "INSERT INTO Users (username, email, password_hash) VALUES (?,?,?)";

        String willUserSubmit = sp.getSubmissionChoice().toLowerCase();
        String willUserReEnter = sp.getReEntryChoice().toLowerCase();

        if (willUserSubmit.equals("yes") && willUserReEnter.equals("no") ){
            try{
            //Get database credentials
            getDatabaseConfiguration();

            //Load Driver 
            Class.forName(driverClass);

            //Establish Database connection
            Connection conn = DriverManager.getConnection(url, username, password);
            PreparedStatement stmt = conn.prepareStatement(query);
            
            stmt.setString(1, getUserName());
            stmt.setString(2, getEmail());
            stmt.setString(3, getPassword());

            //Execute the statement
            int rowsInserted = stmt.executeUpdate();
            System.out.println("Account created");
            System.out.println("Welcome to Project Rock Monkey");

            //close the connection after execution
            conn.close();
            }catch(SQLException e ){
                e.printStackTrace();
            }catch (ClassNotFoundException e){
                e.printStackTrace();
            }
        }else{
            System.out.println("Information not entered into database");
        }
    }

    public void run(){
        addUserToDB();
    }

}
