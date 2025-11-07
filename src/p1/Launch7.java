// Sorting of complex objects

package p1;

import java.util.ArrayList;
import java.util.Collections;


class Student1 implements Comparable
{
	private String name;
	private int mark;
	private float avg;
	public Student1(String name, int mark, float avg) 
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
	@Override
	public int compareTo(Object o) {
		
		if(this.avg>((Student1)(o)).avg)
		{
			return +1;
		}
		else
		{
			return -1;
		}
		
	}

}

public class Launch7
{
	public static void main(String[] args) 
	{
		Student1 s1=new Student1("Farid",99,77.5f);
		Student1 s2=new Student1("Robinson",88,88.5f);
		Student1 s3=new Student1("Lamnganba",77,80.5f);
		
		
		ArrayList<Student1> al=new ArrayList<Student1>();
		al.add(s1);
		al.add(s2);
		al.add(s3);
		
		
		Collections.sort(al);
		al.forEach(x -> System.out.println(x));
	}
}