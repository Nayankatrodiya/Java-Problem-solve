import java.util.Scanner;
public class Practical83 {
    public static boolean iseven(int n){

                return ( n % 2 == 0);   
            }

        public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();


        if (iseven(n)==true){
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }


    }
    
}
