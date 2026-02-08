import java.util.Scanner;
public class Practical53 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("enter the size of an array:");
        int size= sc.nextInt();
        int num[]= new int [size];

        for (int i=0 ;i < size ; i++){
            num[i]=sc.nextInt();

        }
        for ( int i=0 ;i < size ; i++){
            System.out.println("your arry ele is :"+ num[i]);
        }

        for ( int i =num.length-1 ; i >= 0; i--){
            System.out.println("your rotat array is :" + num[i]);
        }

    }
}
