package List;
import java.util.ArrayList;
import java.util.Collections;
public class ArrayListlWithCollectionsMethods 
{
	public static void main(String[] args) {
	ArrayList al = new ArrayList();
	al.add("a");
	al.add("z");
	al.add("t");
	al.add("d");
	
	ArrayList al1 = new ArrayList();
	al1.addAll(al); //adding one collection object to another 
	System.out.println(al1);
	
	al1.removeAll(al);
	System.out.println("after removing "+ al1);
	//so when ever we want to sort we can do it my collections 
	
	System.out.println("elemtnts in the array list"+ al);
	Collections.sort(al);
	System.out.println("after sorting "+al);
	
	//reverse technique 
	Collections.sort(al,Collections.reverseOrder());
	
	System.out.println("after reverse "+ al);
	
	//shuffeling 
	Collections.shuffle(al);
	System.out.println("after shuffle"+al);
	
	
	}

}


