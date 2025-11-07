package p1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
public class Launch2
{
	public static void main(String args[])
	{		
		LinkedList ll=new LinkedList();
		
		ll.add(10);
		ll.add(20);
		ll.add(2,100);
		ll.add(30);
		ll.add(40);
		ll.add(50);
		ll.add(true);
		ll.add(2.5f);
		System.out.println(ll);
		
		ll.addFirst(1000);
		System.out.println(ll);//[1000, 10, 20, 100, 30, 40, 50, true, 2.5]

		ll.addLast(2000);
		System.out.println(ll);//[1000, 10, 20, 100, 30, 40, 50, true, 2.5, 2000
		
		ll.offer(80);
		System.out.println(ll);//[1000, 10, 20, 100, 30, 40, 50, true, 2.5, 2000, 80]
		
		System.out.println(ll.peek());//1000
		
		System.out.println(ll);//[1000, 10, 20, 100, 30, 40, 50, true, 2.5, 2000, 80]
		
		System.out.println(ll.poll());//1000
		
		System.out.println(ll);//[10, 20, 100, 30, 40, 50, true, 2.5, 2000, 80]
		
		ll.remove(true);
		ll.remove(2.5f);
		
		int sum =0;
		for ( Object obj :ll) 
		{
			sum+= (Integer)obj;
			
		}
		System.out.println(sum);
		
		}
	
	}
