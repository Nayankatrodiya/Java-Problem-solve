import java.util.Scanner;

public class Practical10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("plz input the string:");
        String name=sc.nextLine();
        
        for(int i=0;i<name.length();i++){
            System.out.println(name.charAt(i));
        }

    }
    
}
