import java.util.Scanner;
public class Practical93 {
    public static void main(String[] args) {

        int j,i;
      
        for(i=1;i<=100;i++){

       
            for( j=2;j<=i;j++){
                if(i%j==0)
                  break;

            }
            
            if(i==j)
                System.out.println(j);
        }
    

   
    }

}    
       



