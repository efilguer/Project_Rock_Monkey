import java.io.ByteArrayInputStream;

import org.junit.Test;

public class SignUpPageTEST {
    SignUpPage sp = new SignUpPage();

    @Test
    public void testWhatsYourName(){
        
        String input = "Vendetta";
        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        //String inputFromClass = sp.testname();
    }
}
