package package1;
import package1.subpackage.*;
import package2.*;

import java.util.*;
public class Controlling1 
{
	

	public class Controlling
	{
		public static void main(String[] args)
		{
			new Scanner(System.in);
			LinkedList<String> ls = new LinkedList<String>();
			Jewellery j = new Jewellery(101, "Jems1");

			j.getData();
			j.displayData();
			j.getGoldPrice();
			j.getDiamondPrice();
			j.calculatePrice();
			System.out.println("----------------------------------------------------------");
			System.out.println("----------------------------------------------------------");
			Jems jm = new Jems(202, "Jems1");
			jm.displayJemsDtl();
			System.out.println("----------------------------------------------------------");
			System.out.println("----------------------------------------------------------");
			try
			{
				Diamond d=new Diamond("VVS");
				System.out.println("Get Jewellary Successful...");
			}
				catch(Diamond ds)
				{
					ds.printError();
				}

			
		}
	}

}
