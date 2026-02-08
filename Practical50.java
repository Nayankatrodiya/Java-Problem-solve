import java.util.*;
public class Practical50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("input your string :");
        String name = sc.nextLine();

        for ( int i=0 ; i < name.length() ; i ++){
            System.out.println(name.charAt(i));
        }
    }
    
}
