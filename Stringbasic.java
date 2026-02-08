import java.util.*;
public class Stringbasic{

    public static int first = -1;
    public static int last = -1;

    public static void findOccurence (String str , int idx , char ele){
        if(idx == str.length()){
            System.out.println(first);
            System.out.println(last);
            return;
        }

        char currCh = str.charAt(idx);
        if(currCh == ele){
            if(first == -1){
                first = idx;
            }else{
                last = idx;
            }
        }
        findOccurence(str, idx+1, ele);
    }

    // public static void reveString(String str, int idx){
    //     if(idx == 0){
    //         System.out.print(str.charAt(0));
    //         return ;
    //     }
    //     char ch = str.charAt(idx);
    //     System.out.print(ch);
    //     reveString(str, idx-1);
    // }

    
    public static void main(String[] args) {
        String str = "kano";
        // reveString(str, str.length()-1);
    }
}