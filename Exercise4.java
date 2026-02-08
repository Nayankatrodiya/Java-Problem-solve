import java.util.Scanner;

public class Exercise4 {
    public static void main(String[] args) {
       Scanner sc =new Scanner(System.in);
       int size = sc.nextInt();
       System.out.println("plz enter the size of an array: ");
       int number[]=new int[size];
  
       for(int  i=0;i<size;i++){
        number[i]=sc.nextInt();

       }
       for (int i=0 ;i<size ;i++){
        System.out.println(number[i]);
       }

       boolean result=number.length>=2 && number[0]==number[number.length-1];

       System.out.println(result);
    }

    
}
