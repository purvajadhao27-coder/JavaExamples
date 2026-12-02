package FlightManagementSystem;

public abstract class Person 
{
	//Encapsulation	
 private String Name;
 private String Email;
 private long Contactno;
 
 //  constructor
 public Person(String name, String email, long contactno) {
//	super();
	Name = name;
	Email = email;
	Contactno = contactno;
 }

 @Override
 public String toString() {
	return "Person [Name=" + Name + ", Email=" + Email + ", Contactno=" + Contactno + "]";
 }
 
 abstract public String getRole(); 
 
}
