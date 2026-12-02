package bankingexample;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Demo11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<Integer> s1=new HashSet<Integer>();
		
		s1.add(10);
		s1.add(20);
		s1.add(10);
		s1.add(301);
		s1.add(5);
		
		System.out.println(s1.toString());
		s1.add(null);
		
		System.out.println("Linked Hash Set");
		
		Set<Integer> s2=new LinkedHashSet<Integer>();
		
			s2.add(10);
			s2.add(20);
			s2.add(20);
			s2.add(30);
			
			System.out.println(s2.toString());
			
			System.out.println("Tree Set");
			Set<Integer> s3=new TreeSet<Integer>(Collections.reverseOrder()); // (Collections.reverseOrder()); reverse the given value 
			
			s3.add(30);
			s3.add(3);
			s3.add(45);
			s3.add(10);
			
			System.out.println(s3.toString());
			
	}

}
