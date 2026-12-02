package bankingexample;
import java.util.ArrayList;
import java.util.List;


public class Demo10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List <Integer> l1=new ArrayList<Integer>();	
		l1.add(10);
		l1.add(20);
		l1.add(30);
		
		// add index value 
		System.out.println(l1.toString());
		l1.add(2,45);
		
		System.out.println(l1.toString());
		List <Integer> l2=new ArrayList<Integer>();
		
		l2.add(49);
		l2.addAll(l1);
		
		System.out.println("L2 List Printing");
		System.out.println(l2.toString());
		
		l2.add(40); 
		System.out.println(l2.toString());
		
		//removing the array from list 
//		l2.remove(5);  
//		System.out.println(l2.toString());
			
	}

}
