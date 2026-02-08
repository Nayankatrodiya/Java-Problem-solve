import java.util.Scanner;

public class Practical12 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("plz input the size of an arry:");
        int size=sc.nextInt();
        int number[]=new int [size];

        for(int i=0;i<size;i++){
            number[i]=sc.nextInt();

        }
        System.out.println("enter the value of x is :");
        int x=sc.nextInt();
        for(int i=0;i<number.length;i++){
            if(number[i]==x){
                System.out.println("x found at index is :"+i);
            }
        }
        }
    
}
