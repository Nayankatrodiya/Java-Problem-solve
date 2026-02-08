import java.util.Scanner;

public class avrage {
    public static void main(String[] args) {
        
int count;
System.out.println("pls input the num :");
Scanner Sc = new Scanner(System.in);
count = Sc.nextInt();

int number ,sum =0 ,avg=0;

for (int i=0 ;i < count ; i++){

    number=Sc.nextInt();
    sum =sum +number;

}

avg=sum / count;
System.out.println("you avg value is :" +avg);
    }
    
    
}
