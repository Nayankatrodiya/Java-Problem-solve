import java.util.Scanner;

public class oprater {
    public static void main(String[] args) {
        
       Scanner Sc = new Scanner (System.in);

       System.out.println("input the value of a :");
       int a = Sc.nextInt();

       System.out.println("input the value of b :");

       int b = Sc.nextInt();

       int result = a % b;

System.out.println("your and is :" +result);
    }
    

}
