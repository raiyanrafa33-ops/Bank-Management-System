package models;
import java.lang.*;

public class MoneyWithdraw
{
	private String moneyWithdrawId;
	private String atmId;
	private String accountId;
	private String userId;
	private int moneyWithdrawAmount;
	private String moneyWithdrawDate;
	
	public MoneyWithdraw()
	{
		
	}
	public MoneyWithdraw(String moneyWithdrawId, String atmId, String accountId, String userId, int moneyWithdrawAmount, String moneyWithdrawDate)
	{
		this.moneyWithdrawId=moneyWithdrawId;
		this.atmId=atmId;
		this.accountId=accountId;
		this.userId=userId;
		this.moneyWithdrawAmount=moneyWithdrawAmount;
		this.moneyWithdrawDate=moneyWithdrawDate;
	}
	public void setMoneyWithdrawId(String moneyWithdrawId)
	{
		this.moneyWithdrawId=moneyWithdrawId;
	}
	public void setAtmId(String atmId)
	{
		this.atmId=atmId;
	}
	public void setAccountId(String accountId)
	{
		this.accountId=accountId;
	}
	public void setUserId(String userId)
	{
		this.userId=userId;
	}
	public void setMoneyWithdrawAmount(int moneyWithdrawAmount)
	{
		this.moneyWithdrawAmount=moneyWithdrawAmount;
	}
	public void setMoneyWithdrawDate(String moneyWithdrawDate)
	{
		this.moneyWithdrawDate=moneyWithdrawDate;
	}
	
	public String getMoneyWithdrawId()
	{
		return this.moneyWithdrawId;
	}
	public String getAtmId()
	{
		return this.atmId;
	}
	public String getAccountId()
	{
		return this.accountId;
	}
	public String getUserId()
	{
		return this.userId;
	}
	public int getMoneyWithdrawAmount()
	{
		return moneyWithdrawAmount;
	}
	public String getMoneyWithdrawDate()
	{
		return this.moneyWithdrawDate;
	}
	
	public String toStringMoneyWithdraw()
	{
		String str=this.moneyWithdrawId+","+this.atmId+","+this.accountId+","+this.userId+","+this.moneyWithdrawAmount+","+this.moneyWithdrawDate+"\n";
		return str;
	}
	public MoneyWithdraw formMoneyWithdraw(String str)
	{
		String data[]=str.split(",");
		MoneyWithdraw mw=new MoneyWithdraw();
		mw.setMoneyWithdrawId(data[0]);
		mw.setAtmId(data[1]);
		mw.setAccountId(data[2]);
		mw.setUserId(data[3]);
		mw.setMoneyWithdrawAmount(Integer.parseInt(data[4]));
		mw.setMoneyWithdrawDate(data[5]);
		return mw;
	}
}