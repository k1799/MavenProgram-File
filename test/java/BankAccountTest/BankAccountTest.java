
package BankAccountTest;

import BankAccount.BankAccount;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class BankAccountTest {
  
    @Test
    public void testDeposit(){
    
        BankAccount account = new BankAccount(1000);
        
        account.deposit(500);
        
        Assertions.assertEquals(1500,account.checkBalance());
    }
    
    @Test
    public void testWithdraw(){
    
        BankAccount account = new BankAccount(1000);
        
        boolean result = account.withdraw(1500);
        
        Assertions.assertFalse(result);
    }
    
    @Test
    public void testWithdrawInsufficientBalance(){
    
        BankAccount account = new BankAccount(1000);
        
        boolean result = account.withdraw(1500);
        
        Assertions.assertFalse(result);
    }
    
    @Test
    public void testCheckBalance(){
    
        BankAccount account = new BankAccount(1000);
        
        Assertions.assertEquals(1000,account.checkBalance());
    }
}
