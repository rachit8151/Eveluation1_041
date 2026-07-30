package package1;
import package2.*;
import package2.subpack.*;
import java.util.*;
public class Controlling 
{
	public static void main(String[] args)
	{
		System.out.println("-----------------------------------------");
		Book b1= new Book();
		//b1.getDataBook();
		b1.getDiscount();
		b1.displayDataBook();
		
		try
		{
			Author a1= new Author("Comic");
			System.out.println("Get Book Successful...");
		}
		catch(Author e1)
		{
			e1.printError();
		}
		Author a1= new Author();
		//a1.getDataAuthor();
		a1.displayDataAuthor();
		
		System.out.println("-----------------------------------------");
		Book b2= new Book();
		//b2.getDataBook();
		b2.getDiscount();
		b2.displayDataBook();
		
		try
		{
			Author a2= new Author("History");
			System.out.println("Get Book Successful...");
		}
		catch(Author e2)
		{
			e2.printError();
		}
		Author a2= new Author();
		//a2.getDataAuthor();
		a2.displayDataAuthor();
		
		System.out.println("-----------------------------------------");
		Book b3= new Book();
		//b3.getDataBook();
		b3.getDiscount();
		b3.displayDataBook();
		
		try
		{
			Author a3= new Author("hoRRor");
			System.out.println("Get Book Successful...");
		}
		catch(Author e3)
		{
			e3.printError();
		}
		
		Author a3= new Author();
		//a3.getDataAuthor();
		a3.displayDataAuthor();
		
		System.out.println("-----------------------------------------");
		ArrayList<Book> book1 = new ArrayList<>();
		book1.add(b1);
		book1.add(b2);
		book1.add(b3);
		Book bt= new Book();
		System.out.println("-----------------------------------------");
		Iterator<Book> itr = book1.iterator();
		while(itr.hasNext())
		{
			System.out.println(" " + itr.next() + " ");
		}
		System.out.println("-----------------------------------------");
		
	}
}
