import java.util.*;
public class Practical54 {
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("enter the size of an array:");
        int size = sc.nextInt();
      
int i=0;
      
        int num[]= new int [size];
        int min=num[0];
        int max=num[0];

        for ( i =0 ; i< size ; i++){
            num[i]=sc.nextInt();

        }

        for (  i =0 ; i< num.length ; i++){
            System.out.println("your arry ele is : " + num[i]);

            if ( max < num[i]){
                max=num[i];
            }
            if ( min >=num[i]){
                min= num[i];
            }
          
        }

        System.out.println("your max ele is :" + max );
        System.out.print("your min ele is :" + min);
    
    }
    
}
