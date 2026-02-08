import java.util.Scanner;
public class Practical33 {
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("input the valu  of a :");
        int a = sc.nextInt();
        System.out.println("input thre value of b :");
        int b = sc.nextInt();
        System.out.println("input the value of  c :");
        int c = sc.nextInt();



        System.out.println(Math.abs( a- b ) >=20 || Math.abs( b - c)  >= 20 || Math.abs( c - a ) >= 20);
    }
    
}
