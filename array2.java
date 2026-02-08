
// import java.util.*;
import java.util.Scanner;

public class array2 {
  

public static void main(String[] args) {
    Scanner Sc =new Scanner(System.in);
    int size = Sc.nextInt();
    int  mark [] =new int [size];

    for(int i=0 ;i<size ;i++){
       mark[i]= Sc.nextInt(); 
    }

    for(int i=0 ;i<size; i++){
        System.out.println(mark[i]);
    }
    // mark [0]=23;
    // mark [1]=34;
    // mark [2]=35;;
    Sc.close();

    // System.out.println(mark [2]);
}

    
}