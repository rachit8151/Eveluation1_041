package package1;
import package2.*;
import java.lang.*;
import package2.subpack.*;
import java.util.*;
public class Author extends Exception // Book
{
	private int authorid;
	private String authorname;
	private long contactnumber;
	private String emailid;
	private String bookcategory;
	
	/* public Author(int authorid, String authorname, long contactnumber, String emailid, String bookcategory)
	{
		authorid = authorid;
		authorname = authorname;
		contactnumber = contactnumber;
		emailid = emailid;
		bookcategory = bookcategory;
	} */
	 

	public Author() {}
	
	public void printError()
	{
		System.out.println("Yout Book is " + bookcategory + " not here");
	}
	
	public Author(String bookcategory) throws Author
	{
		if(bookcategory.equalsIgnoreCase("Comic") || bookcategory.equalsIgnoreCase("Fiction") || bookcategory.equalsIgnoreCase("Horror"))
		{
			bookcategory = bookcategory;
		}
		else
		{
			throw new Author(bookcategory);
		}
	}
	
	
	public void getDataAuthor()
	{
		System.out.println("-----------------------------------------");
		System.out.println("Enter Author Details");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter id             : ");
		authorid = sc.nextInt();
		System.out.println("Enter name           : ");
		authorname = sc.next();
		System.out.println("Enter contect number : ");
		contactnumber = sc.nextLong();
		System.out.println("Enter email id       : ");
		emailid = sc.next();
		System.out.println("Enter book categoty  : ");
		bookcategory = sc.next();
		System.out.println();
		System.out.println("-----------------------------------------");
	}
	
	public void displayDataAuthor()
	{
		System.out.println("-----------------------------------------");
		System.out.println("Author Detail is : ");
		System.out.println("Id             : " + authorid);
		System.out.println("Name           : " + authorname);
		System.out.println("Contect number : " + contactnumber);
		System.out.println("Email id       : " + emailid);
		System.out.println("Book categoty  : " + bookcategory);
		System.out.println();
		System.out.println("-----------------------------------------");
	}
}

