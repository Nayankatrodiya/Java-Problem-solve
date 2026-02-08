import java.util.Scanner;

public class Practical8 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("plz input your total num:");
        int total=sc.nextInt();
       int number,sum=0;
       double avg=0;

        for(int i=0;i<total;i++){
            number=sc.nextInt();
            sum=sum+number;
        }
        avg=sum/total;
        System.out.println("your avg sum is :"+avg);
        
    }
    
}
