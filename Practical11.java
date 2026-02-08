import java.util.Scanner;

public class Practical11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("plz input your original string:");
        String name =sc.nextLine();

        for(int i=name.length()-1;i>=0;i--){
            System.out.print(name.charAt(i));
        }

    }
    
}
