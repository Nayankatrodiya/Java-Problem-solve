import java.util.Scanner;
public class Practical40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("input yor sting : ");
        String name = sc.nextLine();
        String lite= name.substring(0,name.length()/2);

        System.out.println("your str result is :");

        System.out.println(lite);

    }
    
}
