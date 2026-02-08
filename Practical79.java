import java.util.Scanner;
public class Practical79 {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        int count = sc.nextInt();

        int num=0;
        int sum=0;
        float avg=0;

        for ( int i=0; i<count ; i++){
            num=sc.nextInt();
            sum= sum + num;
        }

        avg= sum / count ;

        System.out.println("your sum of avg is : " + avg);

    }
    
}
