import java.util.Scanner;
public class Practical88 {
    
    public static void main(String[] args) {
//        Scanner sc = new Scanner (System.in);
//        int n= sc.nextInt();

// int sum=0;
//        while( n > 0){
//          int r=n%10;
        
//         System.out.print(r);
//          n=n/10;
    //    }
    int a[]={ 1,3,5,7,9};
    int max=a[0];
    int min=a[0];


    for(int i=1; i<a.length;i++){
        if(a[i]>max){
            max=a[i];
        }

    }
    System.out.println("your max ele is :"+ max);

    for(int i=1; i<a.length;i++){
        if(a[i]<min){
            min=a[i];
        }
        }
        System.out.println("your min ele is: "+ min);


        int result =max-min;
        System.out.println("yur final result is "+ result);
    }
}

