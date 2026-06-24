package controllers;

import java.lang.*;
import models.*;

public class MoneyDepositController
{
	public void insertMoneyDeposit(MoneyDeposit md)
	{
		MoneyDeposit moneyDeposit[]=this.getAllMoneyDeposit();
		for(int i=0; i<moneyDeposit.length; i++)
		{
			if(moneyDeposit[i]==null)
			{
				moneyDeposit[i]=md;
				break;
			}
		}
		this.write(moneyDeposit);
	}
	public void updateMoneyDeposit(MoneyDeposit md)
	{
		MoneyDeposit moneyDeposit[]=this.getAllMoneyDeposit();
		for(int i=0; i<moneyDeposit.length; i++)
		{
			if(moneyDeposit[i]!=null)
			{
				if(moneyDeposit[i].getMoneyDepositId().equals(md.getMoneyDepositId()))
				{
					moneyDeposit[i]=md;
				}
			}
		}
		this.write(moneyDeposit);
	}
	public void deleteMoneyDeposit(String moneyDepositId)
	{
		MoneyDeposit moneyDeposit[]=this.getAllMoneyDeposit();
		for(int i=0; i<moneyDeposit.length; i++)
		{
			if(moneyDeposit[i]!=null)
			{
				if(moneyDeposit[i].getMoneyDepositId().equals(moneyDepositId))
				{
					moneyDeposit[i]=null;
				}
			}
		}
		this.write(moneyDeposit);
	}
	public MoneyDeposit searchMoneyDeposit(String moneyDepositId)
	{
		MoneyDeposit moneyDeposit[]=this.getAllMoneyDeposit();
		for(int i=0; i<moneyDeposit.length; i++)
		{
			if(moneyDeposit[i]!=null)
			{
				if(moneyDeposit[i].getMoneyDepositId().equals(moneyDepositId))
				{
					return moneyDeposit[i];
				}
			}
		}
		return null;
	}
	public MoneyDeposit[] searchMoneyDepositByUserId(String userId)
	{
		MoneyDeposit moneyDeposit[]=this.getAllMoneyDeposit();
		MoneyDeposit md[]=new MoneyDeposit[100];
		int count=0;
		for(int i=0; i<moneyDeposit.length; i++)
		{
			if(moneyDeposit[i]!=null)
			{
				if(moneyDeposit[i].getUserId().equals(userId))
				{
					md[i]=moneyDeposit[i];
					count++;
				}
			}
		}
		if(count!=0)
		{
			return md;
		}
		else
		{
			return null;
		}
		
	}
	public MoneyDeposit[] searchMoneyDepositByAccountId(String accountId)
	{
		MoneyDeposit moneyDeposit[]=this.getAllMoneyDeposit();
		MoneyDeposit md[]=new MoneyDeposit[100];
		int count=0;
		for(int i=0; i<moneyDeposit.length; i++)
		{
			if(moneyDeposit[i]!=null)
			{
				if(moneyDeposit[i].getAccountId().equals(accountId))
				{
					md[i]=moneyDeposit[i];
					count++;
				}
			}
		}
		if(count!=0)
		{
			return md;
		}
		else
		{
			return null;
		}
	}
	public MoneyDeposit[] searchMoneyDepositAtmId(String atmId)
	{
		MoneyDeposit moneyDeposit[]=this.getAllMoneyDeposit();
		MoneyDeposit md[]=new MoneyDeposit[100];
		int count=0;
		for(int i=0; i<moneyDeposit.length; i++)
		{
			if(moneyDeposit[i]!=null)
			{
				if(moneyDeposit[i].getAtmId().equals(atmId))
				{
					md[i]=moneyDeposit[i];
					count++;
				}
			}
		}
		if(count!=0)
		{
			return md;
		}
		else
		{
			return null;
		}
	}
	public MoneyDeposit[] getAllMoneyDeposit()
	{
		MoneyDeposit moneyDeposit[]=new MoneyDeposit[100];
		String fileName="controllers/data/moneydeposits.txt";
		FileIO fio=new FileIO();
		String data[]=fio.readFile(fileName);
		MoneyDeposit md=new MoneyDeposit();
		for(int i=0; i<moneyDeposit.length; i++)
		{
			if(data[i]!=null)
			{
				moneyDeposit[i]=md.formMoneyDeposit(data[i]);
			}
		}
		return moneyDeposit;
	}
	public void write(MoneyDeposit moneyDeposit[])
	{
		String data[]=new String[100];
		for(int i=0; i<data.length; i++)
		{
			if(data[i]==null)
			{
				if(moneyDeposit[i]!=null)
				{
					data[i]=moneyDeposit[i].toStringMoneyDeposit();
				}
			}
		}
		
		String fileName="controllers/data/moneydeposits.txt";
		FileIO fio=new FileIO();
		fio.writeFile(fileName, data);
	}
	
}