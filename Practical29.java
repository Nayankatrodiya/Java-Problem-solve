import java.util.Scanner;
public class Practical29 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("input the value of a :");
        int a =sc.nextInt();

        System.out.println("input the value of b :");

        int b =sc.nextInt();

        System.out.println("input the value of c :");

        int c =sc.nextInt();

        int sum = a + b;

        if(sum == c){
            System.out.println("true");
        }
        if(sum != c ){
            System.out.println("false");
        }


    }
    
}
