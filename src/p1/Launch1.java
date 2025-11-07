package p1;

import java.util.ArrayList;

public class Launch1 {

	public static void main(String[] args) {
		
		
		ArrayList al=new ArrayList();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		
		System.out.println(al);
		
		ArrayList al1=new ArrayList();
		
		al1.add(10);
		al1.add(200);
		al1.add(300);
		al1.add(400);
		al1.add(500);
		System.out.println(al1);
		
		
		al.addAll(al1);
		System.out.println(al);//[10, 20, 30, 40, 50, 100, 200, 300, 400, 500]
		al.addFirst(70);
		System.out.println(al);//[70, 10, 20, 30, 40, 50, 100, 200, 300, 400, 500]
		
		al.addLast(600);
		
		System.out.println(al);//[70, 10, 20, 30, 40, 50, 100, 200, 300, 400, 500, 600]
		
		
		al1.clone();
		
		System.out.println(al1);
		
		al.contains(al1);
		System.out.println(al);
		al.remove(2);
		System.out.println(al);
		
		
		
		
		System.out.println(al.isEmpty());
		
		
	
		
		
		
		
		
		

	}

}
