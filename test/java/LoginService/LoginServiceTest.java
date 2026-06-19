
package LoginService;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class LoginServiceTest {
  LoginService ls=new LoginService();
  
  @Test
  public void validLoginTest(){
      Assertions.assertTrue(ls.validateLogin("admin","1234"));
  }
  
  @Test
  public void invalidUsernameTest(){
  Assertions.assertFalse(ls.validateLogin("user","1234"));
  }
  
  @Test
  public void invalidPasswordTest(){
  Assertions.assertFalse(ls.validateLogin("admin","1111"));
  }
  
  @Test
  public void bothInvalidTest(){
  Assertions.assertFalse(ls.validateLogin("user","1111"));
  }
  
  @Test
  public void objectNotNullTest(){
      Assertions.assertNotNull(ls);
  }
}
