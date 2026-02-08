import java.util.Scanner;
public class Practical45 {
    public static void main(String [] args){

        System.out.println("input the string :");
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine();
        String last= str.substring(0,1);

        if( str.length() <=1){
            System.out.println( "your string is :"  +  last +"##");
        }
        else{
            System.out.println(str);
        }

    }
    
}
