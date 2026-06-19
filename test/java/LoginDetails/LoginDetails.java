
package LoginDetails;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;



public class LoginDetails {
   
    Login l=new Login();
    
    @Test
    public void testvaildUsername(){
        Assertions.assertTrue(l.validateUsername("Kannan"));
    }
    
    @Test
    public void testUsernameWithSpace(){
        Assertions.assertFalse(l.validateUsername("Kann an"));
    }
    
    @Test
    public void testEmptyUsername(){
        Assertions.assertFalse(l.validateUsername(""));
    }
    
    
    @Test
    public void testValidPassword(){
        Assertions.assertTrue(l.validateUsername("Admin@1"));
    }
    
    @Test
    public void testNoCapitalLetter(){
    Assertions.assertTrue(l.validateUsername("admin@1"));
    }
    
    @Test
    public void testNoSmallLetter(){
    Assertions.assertTrue(l.validateUsername("ADMIN@1"));
    }
    
    @Test
    public void testNoNumber(){
    Assertions.assertTrue(l.validateUsername("Admin@"));
    }
    
    @Test
    public void testSpecialCharacter(){
    Assertions.assertTrue(l.validateUsername("Admin1"));
    }
    
    @Test
    public void testPasswordLengthLessThan4(){
    Assertions.assertTrue(l.validateUsername("A@1"));
    }
    
    @Test
    public void testValidLogin(){
        Assertions.assertTrue(l.login("admin","Admin@1"));
    }
    
    @Test
    public void testInvalidUsername(){
    Assertions.assertFalse(l.login("ad min","Admin@1"));
    }
    
    @Test
    public void testInvalidPassword(){
    Assertions.assertFalse(l.login("admin","admin123"));
    }
    
    @Test
    public void testBothInvalid(){
    Assertions.assertFalse(l.login("","123"));
    }
}
