package controllers;

import java.lang.*;
import models.*;

public class MoneyWithdrawController
{
	public void insertMoneyWithdraw(MoneyWithdraw mw)
	{
		MoneyWithdraw moneyWithdraw[]=this.getAllMoneyWithdraw();
		for(int i=0; i<moneyWithdraw.length; i++)
		{
			if(moneyWithdraw[i]==null)
			{
				moneyWithdraw[i]=mw;
				break;
			}
		}
		this.write(moneyWithdraw);
	}
	public void updateMoneyWithdraw(MoneyWithdraw mw)
	{
		MoneyWithdraw moneyWithdraw[]=this.getAllMoneyWithdraw();
		for(int i=0; i<moneyWithdraw.length; i++)
		{
			if(moneyWithdraw[i]!=null)
			{
				if(moneyWithdraw[i].getMoneyWithdrawId().equals(mw.getMoneyWithdrawId()))
				{
					moneyWithdraw[i]=null;
				}
			}
		}
		this.write(moneyWithdraw);
	}
	public void deleteMoneyWithdraw(String moneyWithdrawId)
	{
		MoneyWithdraw moneyWithdraw[]=this.getAllMoneyWithdraw();
		for(int i=0; i<moneyWithdraw.length; i++)
		{
			if(moneyWithdraw[i]!=null)
			{
				if(moneyWithdraw[i].getMoneyWithdrawId().equals(moneyWithdrawId))
				{
					moneyWithdraw[i]=null;
				}
			}
		}
		this.write(moneyWithdraw);
	}
	public MoneyWithdraw searchMoneyWithdraw(String moneyWithdrawId)
	{
		MoneyWithdraw moneyWithdraw[]=this.getAllMoneyWithdraw();
		for(int i=0; i<moneyWithdraw.length; i++)
		{
			if(moneyWithdraw[i]!=null)
			{
				if(moneyWithdraw[i].getMoneyWithdrawId().equals(moneyWithdrawId))
				{
					return moneyWithdraw[i];
				}
			}
		}
		return null;
	}
	public MoneyWithdraw[] searchMoneyWithdrawByUserId(String userId)
	{
		MoneyWithdraw moneyWithdraw[]=this.getAllMoneyWithdraw();
		MoneyWithdraw mw[]=new MoneyWithdraw[100];
		int count=0;
		for(int i=0; i<moneyWithdraw.length; i++)
		{
			if(moneyWithdraw[i]!=null)
			{
				if(moneyWithdraw[i].getUserId().equals(userId))
				{
					mw[i]=moneyWithdraw[i];
					count++;
				}
			}
		}
		if(count!=0)
		{
			return mw;
		}
		else
		{
			return null;
		}
		
	}
	public MoneyWithdraw[] searchMoneyWithdrawByAccountId(String accountId)
	{
		MoneyWithdraw moneyWithdraw[]=this.getAllMoneyWithdraw();
		MoneyWithdraw mw[]=new MoneyWithdraw[100];
		int count=0;
		for(int i=0; i<moneyWithdraw.length; i++)
		{
			if(moneyWithdraw[i]!=null)
			{
				if(moneyWithdraw[i].getAccountId().equals(accountId))
				{
					mw[i]=moneyWithdraw[i];
					count++;
				}
			}
		}
		if(count!=0)
		{
			return mw;
		}
		else
		{
			return null;
		}
	}
	public MoneyWithdraw[] searchMoneyWithdrawAtmId(String atmId)
	{
		MoneyWithdraw moneyWithdraw[]=this.getAllMoneyWithdraw();
		MoneyWithdraw mw[]=new MoneyWithdraw[100];
		int count=0;
		for(int i=0; i<moneyWithdraw.length; i++)
		{
			if(moneyWithdraw[i]!=null)
			{
				if(moneyWithdraw[i].getAtmId().equals(atmId))
				{
					mw[i]=moneyWithdraw[i];
					count++;
				}
			}
		}
		if(count!=0)
		{
			return mw;
		}
		else
		{
			return null;
		}
	}
	public MoneyWithdraw[] getAllMoneyWithdraw()
	{
		MoneyWithdraw moneyWithdraw[]=new MoneyWithdraw[100];
		String fileName="controllers/data/moneywithdraws.txt";
		FileIO fio=new FileIO();
		String data[]=fio.readFile(fileName);
		MoneyWithdraw mw=new MoneyWithdraw();
		for(int i=0; i<moneyWithdraw.length; i++)
		{
			if(data[i]!=null)
			{
				moneyWithdraw[i]=mw.formMoneyWithdraw(data[i]);
			}
		}
		return moneyWithdraw;
	}
	public void write(MoneyWithdraw moneyWithdraw[])
	{
		String data[]=new String[100];
		for(int i=0; i<data.length; i++)
		{
			if(data[i]==null)
			{
				if(moneyWithdraw[i]!=null)
				{
					data[i]=moneyWithdraw[i].toStringMoneyWithdraw();
				}
			}
		}
		
		String fileName="controllers/data/moneywithdraws.txt";
		FileIO fio=new FileIO();
		fio.writeFile(fileName, data);
	}
	
}