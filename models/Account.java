package models;
import java.lang.*;

public class Account 
{
	private String accountId;
	private String accountName;
	private String accountNumber;
	private String cardNumber;
	private String category;
	private int availableBalance;
	private int withdrawLimit;
	private int transferLimit;
	private String userId;
	
	public Account()
	{
		
	}	
	public Account(String accountId, String userId, String accountName, String accountNumber, String cardNumber, String category, int availableBalance, int withdrawLimit, int transferLimit)
	{
		this.accountId=accountId;
		this.accountName=accountName;
		this.accountNumber=accountNumber;
		this.cardNumber=cardNumber;
		this.category=category;
		this.availableBalance=availableBalance;
		this.withdrawLimit=withdrawLimit;
		this.transferLimit=transferLimit;
		this.userId=userId;
	}
	
	public void setAccountId(String accountId)
	{
		this.accountId=accountId;
	}
	public void setAccountName(String accountName)
	{
		this.accountName=accountName;
	}
	public void setAccountNumber(String accountNumber)
	{
		this.accountNumber=accountNumber;
	}
	public void setCardNumber(String cardNumber)
	{
		this.cardNumber=cardNumber;
	}
	public void setCategory(String category)
	{
		this.category=category;
	}
	public void setAvailableBalance(int availableBalance)
	{
		this.availableBalance=availableBalance;
	}
	public void setWithdrawLimit(int withdrawLimit)
	{
		this.withdrawLimit=withdrawLimit;
	}
	public void setTransferLimit(int transferLimit)
	{
		this.transferLimit=transferLimit;
	}
	public void setUserId(String userId)
	{
		this.userId=userId;
	}
	public String getAccountId()
	{
		return this.accountId;
	}
	public String getAccountName()
	{
		return this.accountName;
	}
	public String getAccountNumber()
	{
		return this.accountNumber;
	}
	public String getCardNumber()
	{
		return this.cardNumber;
	}
	public String getCategory()
	{
		return this.category;
	}
	public int getAvailableBalance()
	{
		return this.availableBalance;
	}
	public int getWithdrawLimit()
	{
		return this.withdrawLimit;
	}
	public int getTransferLimit()
	{
		return this.transferLimit;
	}
	public String getUserId()
	{
		return this.userId;
	}
	
	public String toStringAccount()
	{
		String str=this.accountId+","+this.userId+","+this.accountName+","+this.accountNumber+","+this.cardNumber+","+this.category+","+this.availableBalance+","+this.withdrawLimit+","+this.transferLimit+"\n";
		return str;
	}
	public Account formAccount(String str)
	{
		String data[]=str.split(",");
		Account a= new Account();
		a.setAccountId(data[0]);
		a.setUserId(data[1]);
		a.setAccountName(data[2]);
		a.setAccountNumber(data[3]);
		a.setCardNumber(data[4]);
		a.setCategory(data[5]);
		a.setAvailableBalance(Integer.parseInt(data[6]));
		a.setWithdrawLimit(Integer.parseInt(data[7]));
		a.setTransferLimit(Integer.parseInt(data[8]));
		
		return a;
	}
	
	
}