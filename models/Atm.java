package models;
import java.lang.*;

public class Atm
{
	private String atmId;
	private int availableMoney;
	
	public Atm()
	{
		
	}
	public Atm(String atmId, int availableMoney)
	{
		this.atmId=atmId;
		this.availableMoney=availableMoney;
	}
	public void setAtmId(String atmId)
	{
		this.atmId=atmId;
	}
	public void setAvailableMoney(int availableMoney)
	{
		this.availableMoney=availableMoney;
	}
	public String getAtmId()
	{
		return this.atmId;
	}
	public int getAvailableMoney()
	{
		return this.availableMoney;
	}
	
	public String toStringAtm()
	{
		String str=this.atmId+","+this.availableMoney+"\n";
		return str;
	}
	public Atm formAtm(String str)
	{
		String data[]=str.split(",");
		
		Atm a=new Atm();
		a.setAtmId(data[0]);
		a.setAvailableMoney(Integer.parseInt(data[1]));
		
		return a;
	}
	
	
}