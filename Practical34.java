import java.util.Scanner;
public class Practical34 {

    public static void main(String []args){
        Scanner sc = new Scanner (System.in);
        System.out.println("input the value of a :");
        int a = sc.nextInt();
        System.out.println("input the value of b :");
        int b =sc.nextInt();
        if ( a > b){
            System.out.println(a);
        }
        else{
            System.out.println(b);
        }

        if ( a == b){
            System.out.println(0);
        }


    }
    
}
