package List;
import java.util.ArrayList;
import java.util.Arrays;

public class ArayListToCollections 
{
	public static void main(String[] args) {
		String arr[]= {"dog","cat","monkey"};
		
		for(String value:arr)
		{
			System.out.println(value);
		}
ArrayList al = new ArrayList(Arrays.asList(arr)); //array  list to collection 
System.out.println("new array list is "+ al);

	}

}
