
import java.util.Scanner;
public class Practical52 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("input the sixe of an array:");

        int size = sc.nextInt();
        int num[]= new int[size];


        for( int i=0 ;i<size ;i++){
            num[i]= sc.nextInt();
       
        }
        for ( int i=0; i<size ;i++){
            System.out.println("your array ale is :" + num[i] );
        }

        int x= num[0];
        int y =num.length-1;
        if ( num[0]==4 || y==7){
            System.out.println("true");

        }
        else{
            System.out.println("false");
        }

    }
    
}
