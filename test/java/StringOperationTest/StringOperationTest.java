
package StringOperationTest;

import StringOperations.StringOperations;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class StringOperationTest {
  
    @Test
    public void testFindDuplicateCharacters(){
        Assertions.assertEquals("p",StringOperations.findDublicateCharacters("apple"));
        
    }
    
    @Test
    public void testRemoveSpaces(){
        Assertions.assertEquals("HelloWorld",StringOperations.removeSpaces("Hello World"));
        
    }
    
    @Test
    public void testReverseString(){
        Assertions.assertEquals("olleH",StringOperations.reverseString("Hello"));
        
    }
    
    @Test
    public void testEmptyStringReverse(){
        Assertions.assertEquals("",StringOperations.reverseString(""));
    }
}
