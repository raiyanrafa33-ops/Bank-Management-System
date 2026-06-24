package models;
import java.lang.*;

public class MoneyDeposit
{
	private String moneyDepositId;
	private String atmId;
	private String accountId;
	private String userId;
	private int moneyDepositAmount;
	private String moneyDepositDate;
	
	public MoneyDeposit()
	{
		
	}
	public MoneyDeposit(String moneyDepositId, String atmId, String accountId, String userId, int moneyDepositAmount, String moneyDepositDate)
	{
		this.moneyDepositId=moneyDepositId;
		this.atmId=atmId;
		this.accountId=accountId;
		this.userId=userId;
		this.moneyDepositAmount=moneyDepositAmount;
		this.moneyDepositDate=moneyDepositDate;
	}
	public void setMoneyDepositId(String moneyDepositId)
	{
		this.moneyDepositId=moneyDepositId;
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
	public void setMoneyDepositAmount(int moneyDepositAmount)
	{
		this.moneyDepositAmount=moneyDepositAmount;
	}
	public void setMoneyDepositDate(String moneyDepositDate)
	{
		this.moneyDepositDate=moneyDepositDate;
	}
	
	public String getMoneyDepositId()
	{
		return this.moneyDepositId;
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
	public int getMoneyDepositAmount()
	{
		return this.moneyDepositAmount;
	}
	public String getMoneyDepositDate()
	{
		return this.moneyDepositDate;
	}
	
	public String toStringMoneyDeposit()
	{
		String str=this.moneyDepositId+","+this.atmId+","+this.accountId+","+this.userId+","+this.moneyDepositAmount+","+this.moneyDepositDate+"\n";
		return str;
	}
	public MoneyDeposit formMoneyDeposit(String str)
	{
		String data[]=str.split(",");
		MoneyDeposit md=new MoneyDeposit();
		md.setMoneyDepositId(data[0]);
		md.setAtmId(data[1]);
		md.setAccountId(data[2]);
		md.setUserId(data[3]);
		md.setMoneyDepositAmount(Integer.parseInt(data[4]));
		md.setMoneyDepositDate(data[5]);
		return md;
	}
}