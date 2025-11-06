package maps;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
public class HashMapCal 
{ /* map is not a child interface of collection, independent type
	 * hasMap, HashTabe are the calss implemented 
	 * to represent a group of elements into a key value pairs we use map
	 * empid, empname, (key,value) (11ve1ao411-Key, rohith dasi-Value)
	 * key and value is an object, map contains objects 
	 * key  wont allow duplicate 
	 * values can be duplicate 
	 * one entry means is one key and  one value 	 
	 * 
	 * HashMap calss 
	 * the under laying data structure is hashTable 
	 * insertion order not preserved 
	 *  duplicate keys are not allowed 
	 *  duplicate values are allowed 
	 *  null key is allowed only once 
	 *  null values can be multiple 
	 * more number of search operations we can use hashmap
	 * to add data into hashmap we use method put(key , value), putALL(multiple method)
	 * to get the value get(key) go and Get the value 
	 * remove() to remove the key and value an entry 
	 * containsKeykey() if present True if not False 
	 * containsVAlue(value) present True if not false
	 * isEmpty()present True if not false
	 * Size() how many entry's in the hashMap
	 * clear() entire hashmap entry's will be cleared 
	 * 
	 * all the keys form the hashmap keySet(), in the set duplicates are not allowed 
	 * all the valeus values() ,return type is list Collection 
	 * entrySet() all the entry data, 101 dasi, 102 ramesh,..
	 * 
	 * map is a collection of entry 
	 * EntryInterface  interface Hashmap  {  interface Entry { }   } entry is an sub interface 
	 * getKey(key), getValue(value) first we have to extract the values form entrySet then we can use getkey and getvalue
	 * setValue(object parameter)
	 * this 3 methods work with entry only not on entrySet  

	 */

	public static void main(String[] args) 
	{
HashMap<Integer, String> m =new HashMap<Integer, String>();		
//HashMap m = new HashMap();
m.put(10, "dasi");
m.put(102, "dasi"); //not getting output no duplicates keys 
m.put(102, "as");
m.put(103, "hello");
m.put(101, "dasi");

System.out.println(m);
System.out.println(m.get(103)); // get method to get one key
m.remove(101); // remove
System.out.println("  \n ");
m.remove(101, "dasi");
System.out.println("removing " + m.remove(101, "dasi")); // removing true or false 
System.out.println(m);

m.containsKey(101);
System.out.println(m.containsKey(10)); //true or false 
m.containsValue("dasi");
System.out.println("containsValue() dasi value--->"+m.containsValue("dasi")); //true or false
System.out.println(m.isEmpty()+ "contails data"); // true or false 

m.keySet();
System.out.println(m.keySet()+"all the keys ");

m.values();
System.out.println(m.values()+"all the value");

m.entrySet(); // set no duplicates 
System.out.println(m.entrySet()+"all the entry as Set object ");

System.out.println("entery set \n\n\n");
// in the above methods we are getting entry as set by mkeyset and mValues 
//but i need as entry only not with set objects 

//HashMap<Integer, String> m =new HashMap<Integer, String>();	
//for(int i:m.keySet())
//{
//	System.out.println(i);
//}

for(Object i : m.keySet())
{
	System.out.println(i);
}
	for (Object k :m.values())
	{
		System.out.println(k);
	}
	// both values key and values with out set 
	System.out.println("\n\n\n");
	for(Object i :m.keySet())
	{
		System.out.println(i+".... "+m.get(i));
	}
	
	// entry  specific method interface method 
	//all the entry set in hashmap
	System.out.println("\n\n\n"+"hello");
	for(Map.Entry entry: m.entrySet()) 
	{
	System.out.println(entry.getKey()+ "  " +entry.getValue() );
	}
	
	//iterator method
	System.out.println("\n\n\n" + "iteraoter");
Set s =	m.entrySet();
Iterator i =s.iterator();
while(i.hasNext())
{
	Map.Entry entery =(Entry) i.next();
	System.out.println(entery.getKey()+ "  " + entery.getValue());
}
	}
}
