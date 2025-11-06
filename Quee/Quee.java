package Quee;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;

/*queue is an interface it has child interface dequeue, blockingQueue, blockingDe queue
 * classes priority queue, linked list  
 * linked list is implemented form list and queue
 * a group of elements which are prior to processing we can go for queue 
 * elements will be stored in the queue in fist in first out (FIFO)
 * first head , another end tail 
 * 
 * linkedList and priority queue (both are ok with insertion order 
 * both the cases duplicates are allowed 
 * in the linked list heterogeneous data allowed
 * in priority queue heterogeneous data not allowed( heterogeneous means different types of data)
 * there are 6 methods in this 2 calss (1 add(), 2 offer() this two methods we can add elements into queue)
 * when we use add method if its successful  add it will return true if not exception 
 * offer() if success true if not fales 
 * (3 element() 4prak(),both the methods will return the head element, head element is prior to process) 
 * element() :- > if queue is empty return exception 
 * prek() :-> if queue is empty return null 
 * ( 5) remove() 6) poll() both will return the header element and remove the element form queue )
 * remove():-> if queue is empty return exception 
 * poll():-> if queue is empty it return null 
 * 
 * add()  offer()  element() peek() remove() poll() total of 6 methods 
 * 
 */

public class Quee 
{
	public static void main(String[] args) {
	PriorityQueue hs = new PriorityQueue();
	hs.add("a");
	hs.add("b");
	hs.offer("monkey"); // adding  duclipates allowed 
	hs.add("c");
	hs.add("monkey");
	hs.add("100");
//hs.add(100);// not allowed in queue because heterogenious  java.lang.ClassCastException:
	System.out.println(hs);

	//get elements form header
	// System.out.println(hs.element()); //queue is empty exception 
	System.out.println(hs.peek()); //null
	
	//return and remove  1)reomve 2) poll
System.out.println(hs.remove()); // 	exception 
System.out.println(hs); // by remove a is already removed 

System.out.println(hs.poll()); // null
System.out.println(hs); // 

Iterator it = hs.iterator();
while(it.hasNext())
{
	System.out.println(it.next());
}
	}

}



























