import java.util.Scanner;
public class Practical64 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("input the first num ;");
        int a= sc.nextInt();
        System.out.println("input the second num:");
        int b = sc.nextInt();

        if ( a==b){
            System.out.println("num is eqval");
        }
        else if ( a> b){
            System.out.println("a is grater then b");
        }
        else if ( a < b){
            System.out.println("a is less then b");

        }
    }
    
}
