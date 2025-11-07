package p1;


import java.util.ArrayList;
import java.util.Collections;

class Student implements Comparable
{
	private String name;
	private int mark;
	private float avg;
	public Student(String name, int mark, float avg) 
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
	public int compareTo(Object o) 
	{
		if(this.name.compareTo(((Student)o).name)>0)
		{
			return 1;
		}
		else
		{
			return -1;
		}
	}

}
public class Compare
{
	public static void main(String[] args) 
	{
		Student s1=new Student("Farid",99,77.5f);
		Student s2=new Student("Robinson",88,88.5f);
		Student s3=new Student("Lamnganba",77,80.5f);
		
		
		ArrayList<Student> al=new ArrayList<Student>();
		al.add(s1);
		al.add(s2);
		al.add(s3);
		System.out.println(al);
		
		Collections.sort(al);
		
		al.forEach(x -> System.out.println(x) );
	}
}