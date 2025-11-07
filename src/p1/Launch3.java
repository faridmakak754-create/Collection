package p1;
import java.util.*;

public class Launch3 {
    public static void main(String[] args) {
        
        // Creating TreeSet with reverse order (Descending)
        TreeSet ts=new TreeSet();
        
        ts.add(100);
        ts.add(50);
        ts.add(30);
        ts.add(60);
        ts.add(20);
        ts.add(120);
        ts.add(150);
        ts.add(110);
        ts.add(50);  
        
        System.out.println(ts);
        
        // Duplicate, will not be added again
        System.out.println(ts.ceiling(30));//30
		System.out.println(ts.ceiling(40));//50
		System.out.println(ts.higher(30));//50
		System.out.println(ts.higher(70));//100
		System.out.println(ts.headSet(30));//20
		System.out.println(ts.headSet(70));//[20, 30, 50, 60]
		System.out.println(ts.tailSet(40));//[50, 60, 100, 110, 120, 150]
		System.out.println(ts.tailSet(60));//[60, 100, 110, 120, 150]
		System.out.println(ts.lower(60));//50
		System.out.println(ts.floor(50));//50
		System.out.println(ts.floor(40));//30
		
		System.out.println(ts.getFirst());
		System.out.println(ts.pollFirst());
		System.out.println(ts.toArray());
		
		int a=504;
		int b=16;
		System.out.println(a%b);
      
    }
}
