import java.util.Scanner;
public class Practical32 {
    public static void main(String []args){
        Scanner sc = new Scanner (System.in);
        System.out.println("input your string:");
        String name = sc.nextLine();
       

        for ( int i = name.length() - 1 ; i>=0 ; i--){
            
            System.out.print(name.charAt(i));
        }
        

    }
    
}
