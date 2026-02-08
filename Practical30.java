import java.util.Scanner;
public class Practical30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner ( System.in);
        System.out.println("input the value of a :");
        int a =sc.nextInt();
        System.out.println("input the value of b:");
        int b = sc.nextInt();
        System.out.println("input the value of c:");
        int c =sc.nextInt();

        if(b > a){
            System.out.println("true :");
        }
        else{
            System.out.println("false");
        }
        if( c > a){
            System.out.println(" true :");

        }
        else{
            System.out.println("false");
        }
        if( b > c ){
            System.out.println(" true");
        }
        else{
            System.out.println("false");
        }
    }
    
}
