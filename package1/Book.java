package package1;
import package2.*;
import package2.subpack.*;
import java.util.*;
public class Book extends Publiser implements Concession
{
	private String booktitle;
	private int ISBNnumber;
	private int pages;
	private double price;
	private double stockposition;
	int copies;
	double totalDiscount;
	private Author a;
	/* public Book(String booktitle, int ISBNnumber, int pages, double price, double stockposition)
	{
		booktitle = booktitle;
		ISBNnumber = ISBNnumber;
		pages = pages;
		price = price;
		stockposition = stockposition;
	} */
	
	public Book() {}
	
	public void getDataBook()
	{
		System.out.println("-----------------------------------------");
		System.out.println("Enter Book Details : ");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Title          : ");
		booktitle= sc.next();
		System.out.println("Enter ISBN number    : ");
		ISBNnumber = sc.nextInt();
		System.out.println("Enter pages          : ");
		pages = sc.nextInt();
		System.out.println("Enter price          : ");
		price = sc.nextDouble();
		System.out.println("Enter stock position : ");
		stockposition = sc.nextDouble();
		System.out.println("Enter num of copyies : ");
		copies= sc.nextInt();
		System.out.println("-----------------------------------------");
		getDataPubliser();
		System.out.println("-----------------------------------------");
	}
	
	public void displayDataBook()
	{
		System.out.println();
		System.out.println("-----------------------------------------");
		System.out.println("Book Detail is");
		System.out.println("Title            : " + booktitle);
		System.out.println("Title            : " + booktitle);
		System.out.println("ISBN number      : " + ISBNnumber);
		System.out.println("Pages            : " + pages);
		System.out.println("Price            : " + price);
		System.out.println("Stock position   : " + stockposition);
		System.out.println("Number of copies : " + copies);
		System.out.println();
		System.out.println("Total Discount is : " + totalDiscount);
		System.out.println("-----------------------------------------");
		DisplayDataPibliser();
		System.out.println("-----------------------------------------");
	}
	
	public void getDiscount()
	{
		totalDiscount = copies * discount;
	}
}
