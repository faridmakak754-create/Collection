/* Collection
 1. ArrayList()
 2. ArrayDeque()
 3. LinkedList()
 4. TreeSet()
 5. HashMap()
 6. LinkedHashMap()
 7. PriorityQueue()
  */

package p1;
import java.util.ArrayList;
import java.util.Iterator;
public class Launch
{
	public static void main(String args[])
	{		
		ArrayList al1=new ArrayList();
		al1.add(10);
		al1.add(20.5f);
		al1.add(30.3);
		al1.add(true);
		al1.add("Manipur");
		for(int i=0;i<=al1.size()-1;i++)
		{
			System.out.println(al1.get(i));
		}
		
		ArrayList al2=new ArrayList();
		al2.add(100);
		al2.add(200);
		al2.add(300);
		al2.add(400);
		al2.add(500);
		
		/*System.out.println(al2);//[100, 200, 300, 400, 500]
		
		for(int i=0;i<=al2.size()-1;i++)
		{
			System.out.println(al2.get(i));
		}
		
		
		// for loop, while loop, do-while loop, for-each loop
		for(Object x:al2)
		{
			System.out.println(x);
		}
	
		
		
		while(itr.hasNext()==true)
		{
			System.out.println(itr.next());
		}
			*/
		Iterator itr=al2.iterator();
		System.out.println("Iterator hashCode: " + itr.hashCode());
		while (itr.hasNext()) {
		    System.out.println(itr.next());
		}

		
	}
}