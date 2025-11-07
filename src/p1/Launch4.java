package p1;

import java.util.HashSet;

public class Launch4 {

	public static void main(String[] args) {
		HashSet hs=new HashSet();
		
		hs.add(20);//Hitchhiked = 1000
		hs.add(30);// hashcode= 1200
		hs.add(60);// hashcode=500
		hs.add(100);// hashcode=504// index 8=100
		hs.add(150);
		hs.add(40);
		hs.add(50);
		hs.add("student");
		hs.add("teacher");
		hs.add("bravo");
		
		hs.add(true);
		
		for(Object obj:hs)
		{
			System.out.println("Element "+ obj+" "+obj.hashCode());
			
			
		}
		System.out.println(hs);
		

	}

}
