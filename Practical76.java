public class Practical76 {
    public static void main(String[] args) {
        StringBuilder sb= new StringBuilder("kano");
        System.out.println(sb);
      
        sb.insert(0, 'm');
        sb.delete(0,2);
        sb.append('k');
        sb.append('a');
        sb.append('n');
        sb.append('o');
        
        System.out.println(sb);
    }
    
}
