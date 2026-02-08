import java.util.*;
public class Practical51 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("input your array size:");
          int size =sc.nextInt();
        
        int a []= new int  [size];

        for ( int i =0 ; i < size ;i++){
            a[i]= sc.nextInt();
        }
     
        for(int i =0 ; i<size;i++){
            System.out.println(a[i]);

            }

            System.out.print("input your array2 size:");
            int count =sc.nextInt();
          
          int num []= new int  [size];
  
          for ( int i =0 ; i < size ;i++){
              num[i]= sc.nextInt();
          }
       
          for(int i =0 ; i<size;i++){
              System.out.println(num[i]);

              int x =a[0];
              int y= num.length-1;
              System.out.println("your result is :" + x + ","+ y);
  
}
}
}


