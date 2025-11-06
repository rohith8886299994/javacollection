package LinkedHashSet;
import java.util.HashSet;
import java.util.LinkedHashSet;

/*HashSet and LinkedHashset are same 
 * HashSet(Duplicates , insertion order not preserved) data structure form hashTable (size 16, load factor 0.75)
 * LinkedinHashSet( Duplicate not allowed ****Insertion is preserved) data structure HashTable + linkedList (size 16, load factor 0.75)
 */

public class LinkedHashSetOne 
{
	public static void main(String[] args) 
	{
//LinkedHashSet < Integer> hs = new LinkedHashSet<Integer>();
		
		HashSet l = new HashSet();
		l.add("hello");
		l.add(1);
		l.add(20);
		l.add(2);
		l.add(true);
		l.add(null);
		
		System.out.println("Hashet duplicates not allowed , inserection not preserved"+l);
		
		LinkedHashSet hs = new LinkedHashSet();
		hs.add("hello");
		hs.add(2);
		hs.add(1);
		hs.add("hello dasi");
		hs.add(33.7);
		hs.add(true);
		hs.add(null);
System.out.println("LinkedHasSet duplicates not allowed and insertion is preserved "+hs);
	}

}
