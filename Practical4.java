import java.util.Scanner;

public class Practical4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Plz input your password:");
       int pass=sc.nextInt();

        int result=123;


        if(pass==result){
            System.out.println("your pass is correct");
        }
        else{
            System.out.println("your pass is incorrect");
        }
    }
    
}
