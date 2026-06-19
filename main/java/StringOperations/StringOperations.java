
package StringOperations;

import java.util.Scanner;


public class StringOperations {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        
        while(true){
            System.out.println("----STRING OPERATIONS----");
            System.out.println("1.Find Duplicate Characters");
            System.out.println("2.Remove Spaces");
            System.out.println("3.Reverse String");
            System.out.println("4.Exit");
            
            System.out.print("Enter Choice :");
            int choice = sc.nextInt();
            sc.nextLine();
            
            switch(choice){
            
                case 1:
                    System.out.println("Enter String : ");  
                    String s1 = sc.nextLine();
                    System.out.println("Duplicates : " + findDublicateCharacters(s1));
                    break;
                    
                case 2:
                    System.out.println("Enter String : ");  
                    String s2 = sc.nextLine();
                    System.out.println("Result : " + removeSpaces(s2));
                    break;
                    
                case 3:
                    System.out.println("Enter String : ");  
                    String s3 = sc.nextLine();
                    System.out.println("Reverse : " + reverseString(s3));
                    break;
                    
                case 4:
                    System.exit(0);
                    break;
                    
                default :
                    System.out.println("Invalid Choice choose 1 to 3");
            }
        }
    }
    
    public static String findDublicateCharacters(String s){
    String result= "";
    
        for (int i = 0; i < s.length(); i++) {
            char ch=s.charAt(i);
            int count=0;
            
            for (int j = 0; j < s.length(); j++) {
                if(ch == s.charAt(j)){
                count++;
                }
            }
            
            if(count > 1 && result.indexOf(ch) == -1){
            result += ch +" ";
            }
        }
        
        if(result.trim().isEmpty()){
        
            return "0";
        }
        
        return result.trim();
    }
    
    public static String removeSpaces(String s){
    return s.replace(" ","");
    }
    
    public static String reverseString(String s){
    String rev = "";
    
        for (int i = s.length() -1; i >= 0; i--) {
            rev += s.charAt(i);
        }
        
        return rev;
    }
}
