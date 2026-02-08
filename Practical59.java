import java.util.Scanner;
public class Practical59 {
    public static void main (String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("input the num :");
        int n = sc.nextInt();

        while(n != 1){

            if ( n % 2 ==0){
                n=n/2;
            }
            else{
                n=( 3 * n + 1)/ 2;
            }
        }
        System.out.println("your n value is : " + n);
    }
    
}
