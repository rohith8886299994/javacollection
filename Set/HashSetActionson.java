package Set;
import java.util.HashSet;
public class HashSetActionson 
{
	//union , intersection, difference 
	// union all we can't perform because of duplicates 
	public static void main(String[] args) 
	{
		HashSet<Integer> set1 =new HashSet<Integer>();
		set1.add(1);
		set1.add(2);
		set1.add(3);
		set1.add(33);
		set1.add(59);
		set1.add(3);
		set1.add(3399);
		set1.add(555555);
System.out.println(set1);	


HashSet<Integer> set12 =new HashSet<Integer>();
set12 .add(3);
set12 .add(4);
set12 .add(5);
set12 .add(9);
set12 .add(7);
System.out.println(set12);
		
//union
set1.addAll(set12);
System.out.println("union "+ set1);

//intersetion
set1.retainAll(set12);
System.out.println("retain:::::intersetion" +set1);

//diffrence 
set1.removeAll(set12);
System.out.println("diffrence is "+ set1);

//subset
System.out.println("contails all \n"+"\n"+ set1.containsAll(set12));

	}

}
