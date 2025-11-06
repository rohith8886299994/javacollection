package LinkedinList;
import java.util.Iterator;
import java.util.LinkedList;
public class LinkedListanditsMethods
{
	/*we should not use array list when our operation is to insert or delete because 
	 * 0 1 2 3 4 , we want to delete 2 then 3 4 will be move its position, if we have 
	 * 300 members the we want to take 30 number all the remaining  members will effected
	 * ...we should go for array list to get the values operation(Retrieving) if we want to use
	 * 
	 * if we have more number of insert and deletion we use linked list.
	 * node is used , every node is divide into 3 parts , index well be there 
	 * previous  element , elements and next element stores next element address 
	 * 
	 * we should not prefer  linked list if we have more number of retrieving
	 * 
	 * insert and delete (array list is best ), retrieving is better with linked list 
	 * Collections(I)-->List(I)-->1) ArrayLIst 2)Linked List (dequeue methods can be used) 
	 *                                                 |
	 *                                    so dequeue is also used with linked list for stack and queue 
	 *                                            Dequeue(I)
	 *                                            Stack (first in first out)fifo
	 *                                            and 
	 *                                            Queue  (first in last out) filo
	 * linked list is a class, duplicates, insertion order, null values allowed. 
	 * both list and dequeue interface methods are used 
	 * doublelly linked list data structure                                            
	 */

	public static void main(String[] args) 
	{
	LinkedList l = new LinkedList();
	l.add(100);
	l.add("ewllvom");
	l.add("a");
	l.add(true);
	l.add(null);
	
	System.out.println(l);
System.out.println("size of an objects in"+l.size());
l.remove(2);
System.out.println("after removing "+ l);

l.add(3, "java");
System.out.println("after insering --new list"+l);

//retrieving the value 
l.get(3);
System.out.println(l.get(3));

//cahnge the value
l.set(4, "x");
System.out.println("after cahnging the value"+ l);

//contails
l.contains("java");
System.out.println("contails : ja.."+ l.contains("ja"));
System.out.println("contails : java.."+ l.contains("java"));

//is empty
System.out.println("is this list empty ??.."+l.isEmpty());

//for..foreach..iterator

/*/for(int i =0; i<=l.size();i++)
{
	System.out.println(l.get(i));
*/

/*for(Object e:l)
{
	System.out.println(e);
	} */
Iterator it = l.iterator();
while(it.hasNext())
{
System.out.println("i am using iterator"+it.next());
}
	}
}
