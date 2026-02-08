import java.util.Scanner;

public class Practical44 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("input your string:");

        String  name = sc .nextLine();


        if ( name.length()>=3){
            System.out.println(name);
        }
        else{
            System.out.println("###");
        }
    }
    
}
