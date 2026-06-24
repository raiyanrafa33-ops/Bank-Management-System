package controllers;

import java.lang.*;
import models.*;

public class AtmController
{
	public void insertAtm(Atm a)
	{
		Atm atm[]=this.getAllAtm();
		for(int i=0; i<atm.length; i++)
		{
			if(atm[i]==null)
			{
				atm[i]=a;
				break;
			}
		}
		this.write(atm);
	}
	public void deleteAtm(String atmId)
	{
		Atm atm[] =this.getAllAtm();
		for(int i=0; i<atm.length; i++)
		{
			if(atm[i]!=null)
			{
				if(atm[i].getAtmId().equals(atmId))
				{
					atm[i]=null;
				}
			}
		}
	}
	public void updateAtm(Atm a)
	{
		Atm atm[]=this.getAllAtm();
		for(int i=0; i<atm.length; i++)
		{
			if(atm[i]!=null)
			{
				if(atm[i].getAtmId().equals(a.getAtmId()))
				{
					atm[i]=a;
				}
			}
		}
		this.write(atm);
	}
	public Atm searchAtm(String atmId)
	{
		Atm atm[]=this.getAllAtm();
		for(int i=0; i<atm.length; i++)
		{
			if(atm[i]!=null)
			{
				if(atm[i].getAtmId().equals(atmId))
				{
					return atm[i];
				}
			}
		}
		return null;
	}
	public Atm[] getAllAtm()
	{
		String fileName="controllers/data/atms.txt";
		FileIO fio=new FileIO();
		Atm atm[]=new Atm[100];
		Atm a=new Atm();
		String values[]=fio.readFile(fileName);
		for(int i=0; i<values.length; i++)
		{
			if(values[i]!=null)
			{
				if(atm[i]==null )
				{
					atm[i]=a.formAtm(values[i]);
				}
			}
		}
		return atm;
	}
	public void write(Atm atm[])
	{
		String data[]=new String[100];
		for(int i=0; i<data.length; i++)
		{
			if(data[i]==null)
			{
				if(atm[i]!=null)
				{
					data[i]=atm[i].toStringAtm();
				}
			}
		}
		String fileName="controllers/data/atms.txt";
		FileIO fio=new FileIO();
		fio.writeFile(fileName, data);
		
	}
}