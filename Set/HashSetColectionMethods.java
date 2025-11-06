package Set;
import java.util.HashSet;
public class HashSetColectionMethods 
{
	public static void main(String[] args) 
	{
		
		HashSet<Integer> hs = new HashSet<Integer>();
		hs.add(2);
		hs.add(4);
		hs.add(6);
		hs.add(8);
		System.out.println(hs);	
		
		HashSet<Integer> num = new HashSet<Integer>();
		
		num.addAll(hs);
		num.add(10);
		
		System.out.println("new has set"+num);
		
		num.removeAll(hs); //removing from hs
		System.out.println("removing all the numbers"+num);
	
	}

}
