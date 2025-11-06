package LinkedinList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

public class StaticAndQueueSpecificMethods 
{
	public static void main(String[] args) 
	{
		String arr[]= {"sister","dad","mom"};
		//ArrayList al = new ArrayList(Arrays.asList(arr));
	
		
		LinkedList l = new LinkedList(Arrays.asList(arr));
		
		l.add("dog");
		l.add("dog");
		l.add("cat");
		l.add("hourse");
		System.out.println(l);
		
	l.addFirst("pigg");
	l.addLast("tiger");
	System.out.println(l);
	
	System.out.println(l.getFirst());
	System.out.println(l.getLast());
	
	System.out.println(l.removeFirst());
	System.out.println(l.removeLast());
	
	System.out.println("after removing first and last" + l);
	
				
	}

}
