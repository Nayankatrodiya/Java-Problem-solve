import java.util.*;
public class Problem {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age:");
        int age = sc.nextInt();

        switch(age){
            case 18:
                System.out.println("Currently your are  Adult !");
                break;

             case 25:
                System.out.println("Currently your are  Young !");
                break;

             case 50:
                System.out.println("Currently your are  Seniour !");
                break;

            default:
                System.out.println("You are a man !");
        }
    }

}