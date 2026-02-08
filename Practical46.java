import java.util.Scanner;

public class Practical46 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("input your array size:");
          int size =sc.nextInt();

        int a []= new int  [size];

        for ( int i =0 ; i < size ;i++){
            a[i]= sc.nextInt();
        }
       System.out.println("input the value of an x:");
        int x = sc.nextInt();
   
        for(int i =0 ; i<a.length ;i++){
            if ( a[i] == x){
            System.out.println(" x found at index at :" + i);
            }

        }

    }
    
}
