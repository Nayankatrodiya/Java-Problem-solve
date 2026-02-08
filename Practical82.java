import java.util.Scanner;
public class Practical82 {

    

    public static int calculatesum(int a , int b){
       
        return a+b;
    }
        
    
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
       
        int a= sc.nextInt();
        int b= sc.nextInt();

        

        System.out.println("the sum of num is:" + calculatesum(a,b));

   


        // System.out.println("your create a new digit num is:" + a+b);

        
    }
}   
    

