import java.util.Scanner;

public class Practical47 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("input the array size :");

        int size = sc.nextInt();

        int a[]= new int [size];

        

        for ( int i =0; i< size ;i++){
            a[i]= sc.nextInt();
        }
         System.out.println("enter the value of x :");
        int x = sc.nextInt();

        for ( int i =0; i<a.length ; i++){
       System.out.println(a[i]);
    
           }
        }
     
       
    }
    

