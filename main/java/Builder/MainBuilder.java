
package Builder;


public class MainBuilder {
  
    public static void main(String[] args) {
        
        User user=new User.Builder("Kannan")
                .age(26)
                .phone("9361514413")
                .email("Kannan@gmail.com")
                .build();
        
        
        System.out.println("Name : " +user.getName());
        System.out.println("Age : " +user.getAge());
        System.out.println("Email : " +user.getEmail());        
        System.out.println("Phone : " +user.getPhone());
    }
}
