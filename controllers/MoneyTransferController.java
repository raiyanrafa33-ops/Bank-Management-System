package controllers;

import java.lang.*;
import models.*;

public class MoneyTransferController
{
	public void insertMoneyTransfer(MoneyTransfer mt)
	{
		MoneyTransfer moneyTransfer[]=this.getAllMoneyTransfer();
		for(int i=0; i<moneyTransfer.length; i++)
		{
			if(moneyTransfer[i]==null)
			{
				moneyTransfer[i]=mt;
				break;
			}
		}
		this.write(moneyTransfer);
	}
	public void updateMoneyTransfer(MoneyTransfer mt)
	{
		MoneyTransfer moneyTransfer[]=this.getAllMoneyTransfer();
		for(int i=0; i<moneyTransfer.length; i++)
		{
			if(moneyTransfer[i]!=null)
			{
				if(moneyTransfer[i].getMoneyTransferId().equals(mt.getMoneyTransferId()))
				{
					moneyTransfer[i]=null;
				}
			}
		}
		this.write(moneyTransfer);
	}
	public void deleteMoneyTransfer(String moneyTransferId)
	{
		MoneyTransfer moneyTransfer[]=this.getAllMoneyTransfer();
		for(int i=0; i<moneyTransfer.length; i++)
		{
			if(moneyTransfer[i]!=null)
			{
				if(moneyTransfer[i].getMoneyTransferId().equals(moneyTransferId))
				{
					moneyTransfer[i]=null;
				}
			}
		}
		this.write(moneyTransfer);
	}
	public MoneyTransfer searchMoneyTransfer(String moneyTransferId)
	{
		MoneyTransfer moneyTransfer[]=this.getAllMoneyTransfer();
		for(int i=0; i<moneyTransfer.length; i++)
		{
			if(moneyTransfer[i]!=null)
			{
				if(moneyTransfer[i].getMoneyTransferId().equals(moneyTransferId))
				{
					return moneyTransfer[i];
				}
			}
		}
		return null;
	}
	public MoneyTransfer[] searchMoneyTransferByUserId(String userId)
	{
		MoneyTransfer moneyTransfer[]=this.getAllMoneyTransfer();
		MoneyTransfer mt[]=new MoneyTransfer[100];
		int count=0;
		for(int i=0; i<moneyTransfer.length; i++)
		{
			if(moneyTransfer[i]!=null)
			{
				if(moneyTransfer[i].getUserId().equals(userId))
				{
					mt[i]=moneyTransfer[i];
					count++;
				}
			}
		}
		if(count!=0)
		{
			return mt;
		}
		else
		{
			return null;
		}
		
	}
	public MoneyTransfer[] searchMoneyTransferByFromAccountId(String fromAccountId)
	{
		MoneyTransfer moneyTransfer[]=this.getAllMoneyTransfer();
		MoneyTransfer mt[]=new MoneyTransfer[100];
		int count=0;
		for(int i=0; i<moneyTransfer.length; i++)
		{
			if(moneyTransfer[i]!=null)
			{
				if(moneyTransfer[i].getFromAccountId().equals(fromAccountId))
				{
					mt[i]=moneyTransfer[i];
					count++;
				}
			}
		}
		if(count!=0)
		{
			return mt;
		}
		else
		{
			return null;
		}
	}
	public MoneyTransfer[] searchMoneyTransferByToAccountId(String toAccountId)
	{
		MoneyTransfer moneyTransfer[]=this.getAllMoneyTransfer();
		MoneyTransfer mt[]=new MoneyTransfer[100];
		int count=0;
		for(int i=0; i<moneyTransfer.length; i++)
		{
			if(moneyTransfer[i]!=null)
			{
				if(moneyTransfer[i].getToAccountId().equals(toAccountId))
				{
					mt[i]=moneyTransfer[i];
					count++;
				}
			}
		}
		if(count!=0)
		{
			return mt;
		}
		else
		{
			return null;
		}
	}
	public MoneyTransfer[] getAllMoneyTransfer()
	{
		MoneyTransfer moneyTransfer[]=new MoneyTransfer[100];
		String fileName="controllers/data/moneytransfers.txt";
		FileIO fio=new FileIO();
		String data[]=fio.readFile(fileName);
		MoneyTransfer mt=new MoneyTransfer();
		for(int i=0; i<moneyTransfer.length; i++)
		{
			if(data[i]!=null)
			{
				moneyTransfer[i]=mt.formMoneyTransfer(data[i]);
			}
		}
		return moneyTransfer;
	}
	public void write(MoneyTransfer moneyTransfer[])
	{
		String data[]=new String[100];
		for(int i=0; i<data.length; i++)
		{
			if(data[i]==null)
			{
				if(moneyTransfer[i]!=null)
				{
					data[i]=moneyTransfer[i].toStringMoneyTransfer();
				}
			}
		}
		
		String fileName="controllers/data/moneytransfers.txt";
		FileIO fio=new FileIO();
		fio.writeFile(fileName, data);
	}
	
}