package Core_Java;
import java.util.*;

class Test{
    static int x = 10;
    int y = 20;
}

public class concept_static {

    public static void main(String[] args){
        Test t1 = new Test();
        Test t2 = new Test();
        t1.x=15;
        System.out.println(t2.x);
    }
}
