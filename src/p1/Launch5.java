package p1;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

class Adhar
{
	String name;
	String address;
	String age;
	String gender;
	int pincode;
	String state;
	
	public Adhar(String name, String address, String age, String gender, int pincode, String state) 
	{
		this.name = name;
		this.address = address;
		this.age = age;
		this.gender = gender;
		this.pincode = pincode;
		this.state = state;
	}

	public String getName() 
	{
		return name;
	}

	public String getAddress() 
	{
		return address;
	}

	public String getAge() 
	{
		return age;
	}

	public String getGender()
	{
		return gender;
	}

	public int getPincode() 
	{
		return pincode;
	}

	public String getState()
	{
		return state;
	}

	@Override
	public String toString() 
	{
		return "Adhar [name=" + name + ", address=" + address + ", age=" + age + ", gender=" + gender + ", pincode="
				+ pincode + ", state=" + state + "]";
	}
	
}

class Launch5
{
    public static void main(String[] args)
    {
        Adhar ad1=new Adhar("Priyansu","Samurou","24","male",795002,"Manipur");
        Adhar ad2=new Adhar("Robinson","Nambol","24","male",795001,"Manipur");
        Adhar ad3=new Adhar("Alex","Imphal","30","male",795005,"Manipur");
        
        HashMap hm=new HashMap();
        hm.put(01, ad1);
        hm.put(02, ad2);
        hm.put(03, ad3);
        
        
        System.out.println(hm);
        
        //keyset
        Collection ks=hm.keySet();
        Iterator itr=ks.iterator();
        while(itr.hasNext()==true)
        {
        	System.out.println(itr.next());
        }
        
        System.out.println("Collection");
        
        
        //collection
        Collection c=hm.values();
        
        Iterator it=c.iterator();
        while(it.hasNext()==true)
        {
        	System.out.println(it.next());
        }
        
        System.out.println("Entry Set");
        
        System.out.println("Entry Set");
        
        
        //entry set
     Collection es=hm.entrySet();
        
        Iterator itr1=es.iterator();
        while(itr1.hasNext()==true)
        {
        	System.out.println(itr1.next());
        }
        
        
    }
}