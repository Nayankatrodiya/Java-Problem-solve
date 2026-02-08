import java.util.*;
import java.util.HashMap;
public class StringSubSequence {

    public static void uniqurSubSeuence(String str,int idx,String newString,HashSet<String> set){
        if(idx == str.length()){
            if(set.contains(newString)){
                return;
            }else{
                System.out.println(newString);
                set.add(newString);
                return;
            }
        }

        char curr = str.charAt(idx);

        // ana chata he charcter
        uniqurSubSeuence(str, idx+1, newString+curr, set);

        //nahi ana chahta he character
        uniqurSubSeuence(str, idx+1, newString, set);

    }
    public static void main(String[] args) {
        String str = "abc";
        HashSet<String> set = new HashSet<>();
        uniqurSubSeuence(str, 0, "", set);
    }
    
}
