import java.util.*;
public class Practical56 {
    public static void main(String[] args) {

    Scanner sc = new Scanner (System.in);
    System.out.println("input your string :");
    String name=sc.nextLine();

    String last=name.substring(name.length()-3);

    System.out.println("your resulit is :" + last + name+ last);

    }
}