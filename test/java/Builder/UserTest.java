
package Builder;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class UserTest {
    
    @Test
    public void testRequiredField(){
    
        User user=new User.Builder("Kannan").build();
        
        Assertions.assertEquals("Kannan",user.getName());
    }
    
    @Test
    public void testOptionalFields(){
    
        User user=new User.Builder("Kannan")
                .age(26)
                .email("Kannan@gmail.com")
                .phone("9361514413")
                .build();
        Assertions.assertEquals(26,user.getAge());
        Assertions.assertEquals("Kannan@gmail.com",user.getEmail());
        Assertions.assertEquals("9361514413",user.getPhone());
    }
}
