package package1;
import package2.*;
public class Diamond extends Exception
{
	private int diamondid;
	String dialmondtype;
	private int carat;
		
	public Diamond(int diamondid, String dialmondtype, int carat)
	{
		diamondid = diamondid;
		dialmondtype = dialmondtype;
		carat = carat;
	}
	public Diamond(String dialmondtype) throws Diamond
	{
		if(dialmondtype.equals("VVS") || dialmondtype.equals("VS") || dialmondtype.equals("SI") || dialmondtype.equals("I"))
		{
			dialmondtype = dialmondtype;
		}
		else
		{
			throw new Diamond(dialmondtype);
		}
	}
		
	public void printError()
	{
		System.out.println("Your Jewellary " + dialmondtype + " is not here");
	}
		
	public void displayDiamondDtl()
	{
		System.out.println("Diamond Detail is ");
		System.out.println("id    : " + getDiamondid());
		System.out.println("type  : " + getDialmondtype());
		System.out.println("carat : " + getCarat());
	}
		
	public String getDialmondtype()
	{
		return dialmondtype;
	}

	public void setDialmondtype(String dialmondtype)
	{
		this.dialmondtype = dialmondtype;
	}

	public int getDiamondid()
	{
		return diamondid;
	}

	public void setDiamondid(int diamondid)
	{
		this.diamondid = diamondid;
	}

	public int getCarat()
	{
		return carat;
	}

	public void setCarat(int carat) {
		this.carat = carat;
	}
}

