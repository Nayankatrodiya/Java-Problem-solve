import java.util.*;
public class Practical5 {
    public static void main(String[] args) {
     StringBuilder sb=new StringBuilder("katrodiya");
    //  sb.append('a');
    //  sb.append('y');
    //  sb.append('a');
    //  sb.append('n');

    //  System.out.println(sb.length());
       
        for (int i=0 ;i< sb.length()/2 ;i++){

            int front=i;
            int back=sb.length()-i-1;
        

            char frontchar=sb.charAt(front);
            char backchar=sb.charAt(back);

            sb.setCharAt(front, backchar);
            sb.setCharAt(back, frontchar);
        }
    System.out.println(sb);
}
}
