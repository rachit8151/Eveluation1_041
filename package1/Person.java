package package1;
import java.util.*;
public class Person
{
	private int socialSecurityNumber;
	
	public Person(int ssn) 
	{
		this.socialSecurityNumber=ssn;
	}
	
	public int getSSN()
	{
		return socialSecurityNumber;
	}
	
	public void displaySSN()
	{
		System.out.println("Social Security Number is : " + socialSecurityNumber);
	}
}