package maps;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
public class HashTableMethods 
{
	/*HasTable data stored is key and value 
	 * underlying data structure hashCode
	 *what are all the methods present in map both the class will be used(hashmap and hashtable)
	 *  HashMAP                                  HashTAble
	 *1)non synchronized                 1)synchronized (only one method can be processed one after another)
	 *2) multiple thread can processed   2)one thread allowed at a time
	 *3) Not thread safe                 3) thread safe
	 *4) performance faster              4) poor performance
	 *5)only one null key and multiple   5) no null values and keys
	 *value as null 
	 *6)in 1.2 version                    6) legcy class
	 *  in both insertion is order is not preserved 
	 *  the capacity is 11, default 
	 *  load factor is o.75
	 */                     
	public static void main(String[] args) 
	{
	Hashtable t = new Hashtable(); // capacity is 11, load factor 0.75
	// Hashtable t = new (intial capacity); create hashtable ovject with some capacity
	// Hashtable t = new Hashtable(intial capity, load factor)
	// Hashtable<String, Integer> t = new Hashtable<String, Integer>();
	t.put(101, "john");
	t.put(102, "devid");
	t.put(103,"rahul");
	t.put(102,"rakesh");
	t.put(105, "desi");
	//t.put(null, "null");
	//t.put(104, null);  // null pointer exception 
	System.out.println(t);
	
	System.out.println(t.get(103)); // to get an value 
	
	System.out.println("\n");
	
t.remove(101); // remove

System.out.println(t);
		
t.contains(105);
System.out.println(t.contains(109)); // true or false 

t.containsValue("desi");
System.out.println(t.containsValue("desi")+ "is dasi preset ");

System.out.println(t.isEmpty()+ " is emmpty or not");

t.keySet();

System.out.println(t.keySet());
System.out.println("all the keys form the hashtable" + t.keys());
System.out.println(" all the values "+ t.values());

//i wnat indivvial keys 

for(Object k: t.keySet())
{
	System.out.println(k + "" +t.get(t));
}

//Entry specific methods 
/*for(Map.Entry entry:t.entrySet())
{
	System.out.println(entry.getKey() + "" +entry.getVAlue());
} */

//Iterator 

 Set s = t.entrySet();
 Iterator itr = s.iterator();
while(itr.hasNext())
{
	Map.Entry entry = (Entry) itr.next();
	System.out.println(entry.getKey() + " "+ entry.getValue());
}


}

}