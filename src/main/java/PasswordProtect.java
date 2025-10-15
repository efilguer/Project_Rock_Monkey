import org.mindrot.jbcrypt.BCrypt;

public class PasswordProtect {

    private String hashPassword(String plaintext){
        String hashedPassword = BCrypt.hashpw(plaintext, BCrypt.gensalt());
        if(hashedPassword != null){
            return hashedPassword;
        }
        return null;
    }

    private boolean verifyPassword(String plaintext, String hashedPassword){
        boolean doPasswordsMatch = BCrypt.checkpw(plaintext, hashedPassword);
        return doPasswordsMatch;
    }

    public boolean verify(String password, String hashedPassword){
        return verifyPassword(password, hashedPassword);
    }

    public String hashIt(String hashedPassword){
        return hashPassword(hashedPassword);
    }

    public String run(String password){
        String hashedPass = hashPassword(password);
        return hashedPass;
    }

}
