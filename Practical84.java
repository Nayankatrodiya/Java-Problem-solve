import java.util.Scanner;
public class Practical84 {

    public static int factorial(int n){
        if ( n < 0){
            System.out.println("invalid num:");
        }

        if( n==0 || n==1){
            return 1;
        }
        else{
            return n * factorial(n-1);
        }
    }


    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();


        System.out.println("your factorial num is : " + factorial(x));

    }
    
}
