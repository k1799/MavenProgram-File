
package com.example.singleton;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class LoggerTest {
   
    @Test
    public void testSamInstance(){
    Logger logger1=Logger.getInstance();
    Logger logger2=Logger.getInstance();
    
        Assertions.assertSame(logger1,logger2);
    }
    
    @Test
    public void testNotNull(){
    Logger logger=Logger.getInstance();
    
        Assertions.assertNotNull(logger);
    }
}
