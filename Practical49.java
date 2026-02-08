
import java.util.Scanner;
public class Practical49 {
    public static void main(String[] args) {
        
        Scanner sc= new Scanner (System.in);
        System.out.println("enter your string is :");

        String name = sc.nextLine();
        String first= name.substring(0,1);
        System.out.println("input your second string :");
        String last=  sc.nextLine();
        String  sur=last.substring(last.length()-1);

        String hulk= first+sur;

        if (hulk.length()<5){
            System.out.println(first+"##");
        }

        System.out.println("your first string result is :");
        System.out.println(first);
        System.out.println("your second string result is :" + sur);

        System.out.println("your final result is :");

        // System.out.println(hulk);

       

        
    }
    
}
