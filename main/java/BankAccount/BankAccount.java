
package BankAccount;

import java.util.Scanner;


public class BankAccount {
  
    public static void main(String[] args) {
       
        Scanner sc=new Scanner(System.in);
        
        BankAccount account = new BankAccount(1000);
        
        while(true){
            System.out.println("----BANK MENU----");
            System.out.println("1.Deposit");
            System.out.println("2.Withdraw");
            System.out.println("3.Check balance");
            System.out.println("4.Exit");
        
            System.out.println("Enter Choice : ");
            int choice = sc.nextInt();
            
            switch(choice){
            
                case 1:
                    System.out.println("Enter Amount : ");
                    double d = sc.nextDouble();
                    
                    account.deposit(d);
                    System.out.println("Amount Deposited");
                    break;
                    
                case 2:
                   System.out.println("Enter Amount : ");
                    double w = sc.nextDouble(); 
                    
                    if(account.withdraw(w)){
                        System.out.println("Withdrawal Successfully");
                    }
                    else{
                        System.out.println("Insufficient Balance");
                    }
                    break;
                    
                case 3:
                    System.out.println("Balance : " + account.checkBalance());
                    break;
                    
                case 4:
                    System.exit(0);
                    break;
                    
                default :
                    System.out.println("Invalid Choice choose 1 to 3");
            }
        }
    }
    private double balance;
    
    public BankAccount(double balance){
    this.balance=balance;
    }
    
    public void deposit(double amount){
    
        if(amount > 0){
        balance += amount;
        }
    }
    
    public boolean withdraw(double amount){
    
        if(amount > 0 && amount <= balance){
        balance -= amount;
        return true;
        }
        
        return false;
    }
    
    public double checkBalance(){
    return balance;
    }
}
