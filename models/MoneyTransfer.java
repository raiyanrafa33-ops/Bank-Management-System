package models;
import java.lang.*;

public class MoneyTransfer
{
	private String moneyTransferId;
	private String fromAccountId;
	private String toAccountId;
	private String userId;
	private int moneyTransferAmount;
	private String moneyTransferDate;
	
	public MoneyTransfer()
	{
		
	}
	public MoneyTransfer(String transferId, String fromAccountId, String toAccountId, String userId, int moneyTransferAmount, String transferDate)
	{
		this.moneyTransferId=transferId;
		this.fromAccountId=fromAccountId;
		this.toAccountId=toAccountId;
		this.userId=userId;
		this.moneyTransferAmount=moneyTransferAmount;
		this.moneyTransferDate=transferDate;
	}
	public void setMoneyTransferId(String transferId)
	{
		this.moneyTransferId=transferId;
	}
	public void setFromAccountId(String fromAccountId)
	{
		this.fromAccountId=fromAccountId;
	}
	public void setToAccountId(String toAccountId)
	{
		this.toAccountId=toAccountId;
	}
	public void setUserId(String userId)
	{
		this.userId=userId;
	}
	public void setMoneyTransferAmount(int moneyTransferAmount)
	{
		this.moneyTransferAmount=moneyTransferAmount;
	}
	public void setMoneyTransferDate(String transferDate)
	{
		this.moneyTransferDate=transferDate;
	}
	
	public String getMoneyTransferId()
	{
		return this.moneyTransferId;
	}
	public String getFromAccountId()
	{
		return this.fromAccountId;
	}
	public String getToAccountId()
	{
		return this.toAccountId;
	}
	public String getUserId()
	{
		return this.userId;
	}
	public int getMoneyTransferAmount()
	{
		return this.moneyTransferAmount;
	}
	public String getMoneyTransferDate()
	{
		return this.moneyTransferDate;
	}
	
	public String toStringMoneyTransfer()
	{String str=this.moneyTransferId+","+this.fromAccountId+","+this.toAccountId+","+this.userId+","+this.moneyTransferAmount+","+this.moneyTransferDate+"\n";
		
		return str;
	}
	public MoneyTransfer formMoneyTransfer(String str)
	{
		String data[]=str.split(",");
		MoneyTransfer mt= new MoneyTransfer();
		mt.setMoneyTransferId(data[0]);
		mt.setFromAccountId(data[1]);
		mt.setToAccountId(data[2]);
		mt.setUserId(data[3]);
		mt.setMoneyTransferAmount(Integer.parseInt(data[4]));
		mt.setMoneyTransferDate(data[5]);
		
		return mt;
	}
}