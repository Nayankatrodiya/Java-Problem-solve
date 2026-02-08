import java.util.Scanner;

public class practical73 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String name= sc.nextLine();
        String last=sc.nextLine();

        String first=name.substring(1,name.length());
        String second= last.substring(1,last.length());


        System.out.println("your creat a new String is :");
        System.out.println( first + second);
    }
    
}
