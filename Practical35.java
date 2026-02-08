import java.util.Scanner;

public class Practical35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("input the num :");

        int a = sc.nextInt();

        while (a > 0) {
            int r= a % 10 ;
            System.out.print( r );
            a= a / 10;
            
        }

    }
    
}
