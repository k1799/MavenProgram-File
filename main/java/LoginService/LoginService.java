
package LoginService;


public class LoginService {
  public boolean validateLogin(String username,String password){
  return username.equals("admin") && password.equals("1234");
  }
}
