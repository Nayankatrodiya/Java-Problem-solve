import java.util.Scanner;
public class Practical80 {
    public static void main(String []args){
   Scanner  sc = new Scanner (System.in);
   System.out.println("input the size of an array:");
   int size = sc.nextInt();
   int a[]= new int [size];

   for( int i=0; i<size ; i++){
    a[i]=sc.nextInt();
   }

   for(int i=0; i<size ;i++){
    System.out.println("your arry ele is :" + a[i]);
   }

   boolean result = a[0]==a[a.length-1];

   System.out.println(result);
   


    }
    
}
