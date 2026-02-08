import java.util.Scanner;
public class Practical27 {
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        System.out.println("pls enter your num:");
        int n=sc.nextInt();

        if(n % 2 !=0){
            System.out.println("your num is odd:");
        }
        if(n % 2==0){
            System.out.println("your num is even");
        }

    }
    
}
