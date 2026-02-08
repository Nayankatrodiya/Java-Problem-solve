import java.util.Scanner;
public class Practical90 {
    public  static void main(String [] args){
        Scanner sc= new Scanner (System.in);
        
        
        System.out.println("enter your email id:");
        String email=sc.nextLine();
        System.out.println("enter your email id pass:");
        String password=sc.nextLine();


        if (email.equals("nayankatrodiya@gmail.com") && password.equals("nayan")){
           
            System.out.println("welcom");
            System.out.println("your password is correct:" + password);
        }
        else{
            System.out.println("sorry");
        }


    }
    
}
