import java.util.Scanner;

public class Practical7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("plz enter the size of an array:");
        int size=sc.nextInt();
        
       
        int number[]=new int[size];
        int max=number[0];
        int min=number[0];
        System.out.println("plz enetr the array of an element:");

        
        for(int i=0 ;i<size ;i++){
            number[i]=sc.nextInt();
            if(number[i]>max  ){
                max=number[i];
                
            }

       if (number[i]<min){
                min=number[i];
              
        }

            }
            System.out.println("maximum"+max   + "minmum"    +min);
           
        
        for(int i=0;i<size;i++){
            System.out.println(number[i]);
        }
      
        // System.out.println("your array in max ele is :"+min);
    }
    
}
