
package LoginDetails;



public class Login {
    public static void main(String[] args) {
        
        
    }
  
    public boolean validateUsername(String username){
        if(username==null || username.isEmpty()){
        return false;
        }
        return !username.contains(" ");
    }
    
    public boolean validatePassword(String password){
    if(password==null || password.length()<4){
    return false;
    }
    boolean hasUpper=false;
    boolean hasLower=false;
    boolean hasDigit=false;
    boolean hasSpecial=false;
    
    for(char ch:password.toCharArray()){
        
    if(Character.isUpperCase(ch))
        hasUpper=true;
    
    else if(Character.isLowerCase(ch))
        hasLower=true;
    
    else if(Character.isDigit(ch))
        hasDigit=true;
    
    else
        hasSpecial=true;
    
    }
    return hasUpper && hasLower && hasDigit && hasSpecial;
    }
    
    public boolean login(String username,String password){
    return validateUsername(username)
            && validatePassword(password)
            && username.equals("admin")
            && password.equals("Admin@1");
    }
}
