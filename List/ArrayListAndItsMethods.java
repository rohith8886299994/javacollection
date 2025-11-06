package List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ArrayListAndItsMethods 
{
	//array list is class
	//size is 10, growable 
	//collections is a class,
	//collection is an interface 
	//collections class as some methods like sort, shuffle 
	
	static int n =10;
	 static String k = Integer.toString(n);
	
public static void main(String[] args)
{
	//ArrayList a = new ArrayList();
// List a = new ArrayList(); //here list is a interface 
	ArrayList<String> as = new ArrayList<String>();
	as.add("hello");
	as.addFirst("dasi");
    as.add(k);
	as.add("mama");
	 as.add(1, "he123");
	 as.remove(3);
	 System.out.println(as.get(3));
	 System.out.println("below");
	 as.set(3, "dd");
	Collections.sort(as);
	System.out.println( as.contains("dasi"));
	 System.out.println(as.isEmpty());
	System.out.print(as);
	System.out.println("/n");
	System.out.println(as.size());
	
	//reading the data from diffrent approch 
	//1)for // 2) irrerator in collections 2) foreach
	System.out.println("form for loop");
	/*for(int i = 0; i<as.size();i++)
	{
		//System.out.println(as.get(i));
	} */
	
	/*2) for each
	for(Object e: as)
	{
		System.out.println(e);
	} */
	// 3)iterator()
	System.out.println("iteratioe ");
	
	Iterator it = as.iterator();   //interface iterator 
	while(it.hasNext())             // hasnext true if an object 
	{
		System.out.println(it.next());  // it.next print and go with next element 
	}
		
}
}
