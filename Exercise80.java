import java.util.Arrays;
import java.util.Scanner;

public class Exercise80 {
    public static void main(String[] args) {
       Scanner sc =new Scanner(System.in);
       System.out.println("input the size of array :");

    //    int max=num[0];
    //    int min=num[0];

       int size =sc.nextInt();
       int num[]=new int [size];

       int mark[]=new int [size];

    //    int x =num[0];


       System.out.println("input tha first array ele :");


       for( int i =0;i<size ; i++){
        
        num[i]=sc.nextInt();
       }

       System.out.println("input tha second array ele :");


       for( int i =0;i<size ; i++){
        
       mark[i]=sc.nextInt();
       }

       for (int i=0; i<size ;i++){
        
        System.out.println(num[i]);
        System.out.println(mark[i]);

        int result=num[i] * mark[i];

        System.out.println(result);

       }

     
    }
}
