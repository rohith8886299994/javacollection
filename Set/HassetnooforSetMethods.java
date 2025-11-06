package Set;
import java.util.HashSet;
import java.util.Iterator;
public class HassetnooforSetMethods 
{
	/*duplicates not allowed , insertion not preserved
	 * hascode is the technique used in inserting elements , no index order, null also ok 
	 * Searching is more so go wiht searching elements....we use HasSet For Searching
	 * deafult size is 16 , load factor or fill ratio (0.75)
	 * so when ever you want to create load factor and size into 100 we can go with another way of creating 
	 * HasSet hs = new HasSet(100)-->install size
	 * HasSet hs = new HasSet(100, 0.75)
	 * HasSet <String > hs =new HasSEt<String>
	 * set(I)->HasSEt(C)..HasSet doesn't have any methods so form set only it should use
	 * so we don't have index method and insertion and updatedtion not there
	 * sorting and shuffle is not possible if all the elements are arranged in sequential order its possible  
	 * if we want to sort we need to convert into arraylist and do the convert 
	 */
public static void main(String[] args) {
	HashSet hs = new HashSet(); // default capacity is 16 and load factor is 0.75
	//HashSet hs = new HashSet(100); // initail capacity 100
	//HashSet<String> hs = new HashSet<String>();
	hs.add("hello");
	hs.add("h");
	hs.add("100");
	hs.add(true);
	hs.add(null);
	System.out.println(hs); //no insertion order
	
	hs.remove("100");
	System.out.println("after removing"+hs);
	
	System.out.println("knowing element is present"+hs.contains("100"));
	System.out.println(hs.isEmpty());
	
	//reading for each loop
	for(Object e:hs)
	{
		System.out.println(e);
	}
	
	Iterator id = hs.iterator();
	{
		while(id.hasNext())
		{
			System.out.println(id.next());
		}
	}
	
//	for(int i=0; hs.size()<=10;i++)
//	{
//		System.out.println(hs(i));
//	}  we can't use for loop because of we don't have index 
//	
}
}
