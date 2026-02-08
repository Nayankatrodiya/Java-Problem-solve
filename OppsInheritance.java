import java.util.*;
class shap{
    public void area(){
        System.out.println("display area:");
    }
}
class Tringle extends shap{
    int l;
    int h;
    // public Tringle(int l,int h){
    //     // this.l = l;
    //     // this.h = h;
    // }
    public void tarea(){
        System.out.println("This is Tringle area");
    }
}

public class OppsInheritance  {
    public static void main(String[] args) {
       
        Tringle t1 = new Tringle();
        t1.tarea();
        
    }
}
