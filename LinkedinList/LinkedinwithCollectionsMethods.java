package LinkedinList;
import java.util.Collections;
import java.util.LinkedList;
public class LinkedinwithCollectionsMethods {

	public static void main(String[] args) {
		LinkedList l = new LinkedList();
		l.add("a");
		l.add("v");
		l.add("3");
		l.add("b");
		l.add("c");
		
		
		LinkedList l1 = new LinkedList();
		l1.addAll(l);
		System.out.println(l1);
		
		l1.removeAll(l);
		System.out.println(l+" \n" +l1);
		
		//collecections 
		
		Collections.sort(l);
		System.out.println("after sorting" + l);
		
//revrse
		Collections.sort(l, Collections.reverseOrder());
		System.out.println(l);
		
		//shuffle
		Collections.shuffle(l);
		System.out.println("data after shuffle");
		System.out.println(l);
	}

}
