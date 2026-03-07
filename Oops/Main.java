class AppForm
{
	String name;
	int number;
	private int serialNumber;

	public void display()
	{
	System.out.println(name);
	System.out.println(number);
	}
	public void setParameters(String str, int no)
	{
	name= str;
	number=no;
	}
	
	public int getValue() {
		return serialNumber;
	}
}
public class Main{
public static void main(String[]agrs) {
AppForm person = new AppForm();
person.name = "Raj";
person.number= 14;
person.display();
System.out.println(person.number);

AppForm person2 = new AppForm();

//New - storage allocator
//AppForm - Function call 
//Person 1 and 2 are object 
 person2.name="Ram";
 person2.number=15;
 person2.display();
 
 AppForm person3 = new AppForm();
 person3.setParameters("Reo",16);
 person3.display();
 
 AppForm person4 = new AppForm();
 int digit = person4.getValue();
 //serialNumber can not be accessed as it is in private declaration so we use getvalue in the same class and and call it to access the data in the private declaration 
 System.out.println(digit);
 
 
}
} // getValue and SetValue used to modify or access class that are declared private
