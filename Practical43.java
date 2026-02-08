import java.util.Scanner;
public class Practical43 {
    public static void main(String [] args){
        
        Scanner sc = new Scanner(System.in);
        System.out.println("input your first str:");
        String name= sc.nextLine();
        String last= name.substring(1,name.length());

        System.out.println("input your second str:");
        String name1 = sc.nextLine();

        System.out.println(" your str result is :"+  last  + name1 );




    }
    
}
