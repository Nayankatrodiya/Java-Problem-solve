import java.util.Scanner;
public class index {
    public static void main(String[] args) {
        
        Scanner Sc = new Scanner(System.in);

        System.out.println("input tha size of an array :");

        int size =Sc.nextInt();

        int number[]=new int[size];

        for (int i =0; i <size ;i++){

            number[i]=Sc.nextInt();

        }


        for (int i=0; i< size; i++){

            System.out.println(number[i]);
        }


    }
    
}
