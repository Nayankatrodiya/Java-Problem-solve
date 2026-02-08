import java.util.Scanner;

public class Practical48 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("input the array size :");

        int size = sc.nextInt();

        int a[]= new int [size];

       

        for ( int i =0; i< size ;i++){
            a[i]= sc.nextInt();
        }

        

        for ( int i =0; i<a.length ; i++){
            System.out.println(a[i]);
        }
          
          int size2 =sc.nextInt();
        System.out.print("input the array2 size :");

        int count= sc.nextInt();

        int a1[]= new int [count];

      

        for ( int i =0; i< count ;i++){
            a1[i]= sc.nextInt();
        }

        

        for ( int i =0; i<a1.length ; i++){
            System.out.println(a1[i]);
        }

    
        
    }
    
}
