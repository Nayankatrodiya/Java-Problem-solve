import java.util.Scanner;
public class Practical85 {
    public static void main(String [] args){
        int a=0;
        int b=1;int c;
        Scanner sc = new Scanner (System.in);
        System.out.println("enter the size of an series:");
        int size = sc.nextInt();

       

        for( int i=1; i<=size ;i++){

            System.out.print(a + " ");

            c=a+b;
            a=b;
            b=c;
        }

    }
    
}
