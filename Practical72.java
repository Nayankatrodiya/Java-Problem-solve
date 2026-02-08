 import java.util.Scanner;
public class Practical72 {
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("input the  value of a :");
        int a=sc.nextInt();
        System.out.println("input the value of b:");
        int b = sc.nextInt();

        if( a == b)
            System.out.printf("%d == %d\n",a , b);              
        
        if( a != b)
            System.out.printf("%d != %d\n" , a , b);
        
        if( a > b)
            System.out.printf("%d > %d\n" , a , b);
        
        if( a < b)
            System.out.printf("%d < %d\n" , a , b);
        
        if( a <= b)
            System.out.printf("%d <= %d\n" , a , b);
        
        if( a >= b)
            System.out.printf("%d >= %d\n" , a , b);
        }
        
        
        
    }
    


    

