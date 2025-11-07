package p1;


//Sorting of complex objects
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class StudentNew
{
	String name;
	int mark;
	float avg;
	public StudentNew(String name, int mark, float avg) 
	{
		this.name = name;
		this.mark = mark;
		this.avg = avg;
	}
	public String getName()
	{
		return name;
	}
	public int getMark()
	{
		return mark;
	}
	public float getAvg()
	{
		return avg;
	}
	@Override
	public String toString() 
	{
		return "Student [name=" + name + ", mark=" + mark + ", avg=" + avg + "]";
	}	
}


public class Launch8
{
	public static void main(String[] args) 
	{
		StudentNew s1=new StudentNew("Rabi",100,99.5f);
		StudentNew s2=new StudentNew("Kaushik",88,77.5f);
		StudentNew s3=new StudentNew("Farid",99,86.5f);
		
		ArrayList<StudentNew> al=new ArrayList<StudentNew>();
		al.add(s1);
		al.add(s2);
		al.add(s3);
		
		class Alpha implements Comparator
		{
			public int compare(Object x,Object y)
			{
				if(((StudentNew)(x)).mark>((StudentNew)(y)).mark)
				{
					return +1;
				}
				else
				{
					return -1;
				}
			}
			
		}
		
		class Beta implements Comparator
		{
			public int compare(Object x,Object y)
			{
				String name1=((StudentNew)(x)).name;
				String name2=((StudentNew)(y)).name;
				
				return name1.compareTo(name2);
				
				
			}
			
		}
		
		Alpha a=new Alpha();
		System.out.println("Before sorting by avg ");
		al.forEach(x -> System.out.println(x));
		
		Collections.sort(al,a);
		System.out.println("\n After sorting by average:-");
		al.forEach(x ->System.out.println(x));
	
		Beta b=new Beta();
		Collections.sort(al,b);
		System.out.println("\n After sorting by name:");
		al.forEach(x ->System.out.println(x));
	
	
	

		
	}
}


//+1(x after y)
//-1(x before y)