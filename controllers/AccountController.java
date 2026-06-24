package controllers;
import java.lang.*;
import models.*;

public class AccountController
{
	public void insertAccount(Account a)
	{
		Account account[]=this.getAllAccount();
		for(int i=0; i<account.length;i++)
		{
			if(account[i]==null)
			{
				account[i]=a;
				break;
			}
		}
		this.write(account);
		
	}
	public void updateAccount(Account a)
	{
		Account account[]=this.getAllAccount();
		for(int i=0; i<account.length; i++)
		{
			if(account[i]!=null)
			{
				if(account[i].getAccountId().equals(a.getAccountId()))
				{
					account[i]=a;
				}
			}
		}
		this.write(account);
		
	}
	public void deleteAccount(String accountId)
	{
		Account account[]=this.getAllAccount();
		for(int i=0; i<account.length; i++)
		{
			if(account[i]!=null)
			{
				if(account[i].getAccountId().equals(accountId))
				{
					account[i]=null;
				}
			}
		}
		this.write(account);
	}
	public Account searchAccount(String accountId)
	{
		Account account[]=this.getAllAccount();
		for(int i=0; i<account.length; i++)
		{
			if(account[i]!=null)
			{
				if(account[i].getAccountId().equals(accountId))
				{
					return account[i];
				}
			}
		}
		return null;
		
	}
	public Account searchAccountByAccountNumber(String accountNumber)
	{
		Account account[]=this.getAllAccount();
		for(int i=0; i<account.length; i++)
		{
			if(account[i]!=null)
			{
				if(account[i].getAccountNumber().equals(accountNumber))
				{
					return account[i];
				}
			}
		}
		return null;
		
	} 
	public Account[] searchAccountByUserId(String userId)
	{
		Account account[]=this.getAllAccount();
		Account oneUserAccount[]=new Account[100];
		int count=0;
		for(int i=0; i<account.length; i++)
		{
			if(account[i]!=null)
			{
				if(account[i].getUserId().equals(userId))
				{
					 oneUserAccount[i]=account[i];
					 count++;
				}
			}
		}
		if(count!=0)
		{
			return oneUserAccount;
		}
		else
		{
			return null;
		}
	}
	public Account[] getAllAccount()
	{
		String fileName="controllers/data/accounts.txt";
		FileIO fio=new FileIO();
		String values[]= fio.readFile(fileName);
		Account account[]=new Account[100];
		Account a=new Account();
		for(int i=0; i<account.length; i++)
		{
			if(values[i]!=null)
			{
				if(account[i]==null)
				{
					account[i]=a.formAccount(values[i]);
				}
			}
		}
		return account;
	}
	public void write(Account account[])
	{
		String data[]=new String[100];
		for(int i=0; i<data.length; i++)
		{
			
			if(account[i]!=null)
			{
				data[i]=account[i].toStringAccount();
			}
			
		}
		String fileName="controllers/data/accounts.txt";
		FileIO fio=new FileIO();
		fio.writeFile(fileName, data);
		
	}
}
