import java.util.Scanner;
public class Practical31{


public static void main (String [] args){
    Scanner sc =new Scanner(System.in);
    System.out.println("input the seconds:");
    int seconds = sc.nextInt();

    int s= seconds % 60 ;
    int h=seconds / 60 ;
  int m = h % 60 ;
  h= h / 60;


  System.out.println(h + ": " + m +" :"+s);
  System.out.print("\n");

}
}
