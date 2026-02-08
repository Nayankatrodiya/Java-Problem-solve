import java.util.Scanner;

public class Practical37 {
    public static void main(String[] args) {

        Scanner sc = new Scanner (System.in);
        System.out.println("input the valu of n :");
        int n = sc.nextInt();
        System.out.println("input the value of m:");
        int m = sc.nextInt();


        int div = n / m ;
        int result =n - ( div * m);

        System.out.println(result);
    
}
}
