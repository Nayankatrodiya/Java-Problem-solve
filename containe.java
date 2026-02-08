import java.util.Scanner;

public class containe {
    public static void main(String[] args) {
        Scanner Sc= new Scanner(System.in);
        System.out.println("input your name :");

        String name= Sc.nextLine();

        System.out.println("input your name  surname :");

        String  sen = Sc.nextLine();

        String result = name +sen ;

        System.out.println("your output is here :" + result );

    
    }
    
}
