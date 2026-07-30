package package1.subpackage;
import package1.*;
import package2.*;
public class Jems
{
		private int jemsid;
		private String jemsname;
		
		public Jems(int jemsid, String jemsname) //, int diamondid, String dialmondtype, int carat) 
		{
			//super (diamondid, dialmondtype, carat);
			jemsid = jemsid;
			jemsname = jemsname;
		}
		
		public void displayJemsDtl()
		{
			System.out.println("Jems Detail is ");
			System.out.println("id : " + getJemsid());
			System.out.println("name : " + getJemsname());
		}
		
		public int getJemsid()
		{
			return jemsid;
		}

		public void setJemsid(int jemsid)
		{
			this.jemsid = jemsid;
		}
		
		public String getJemsname()
		{
			return jemsname;
		}

		public void setJemsname(String jemsname)
		{
			this.jemsname = jemsname;
		}
	}


