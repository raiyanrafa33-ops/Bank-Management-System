package controllers;

import java.lang.*;
import models.*;

public class ClientController
{
	public void insertClient(Client c)
	{
		Client client[]=this.getAllClient();
		for(int i=0; i<client.length; i++)
		{
			if(client[i]==null)
			{
				client[i]=c;
				break;
			}
		}
		this.write(client);
	}
	public void updateClient(Client c)
	{
		Client client[]=this.getAllClient();
		for(int i=0; i<client.length; i++)
		{
			if(client[i]!=null)
			{
				if(client[i].getUserId().equals(c.getUserId()))
				{
					client[i]=c;
				}
			}
		}
		this.write(client);
	}
	public void deleteClient(String userId)
	{
		Client client[]=this.getAllClient();
		for(int i=0; i<client.length; i++)
		{
			if(client[i]!=null)
			{
				if(client[i].getUserId().equals(userId))
				{
					client[i]=null;
				}
			}
		}
	}
	public Client searchClient(String userId)
	{
		Client client[]=this.getAllClient();
		for(int i=0; i<client.length; i++)
		{
			if(client[i]!=null)
			{
				if(client[i].getUserId().equals(userId))
				{
					return client[i];
				}
			}
		}
		return null;
		
	}
	public Client[] getAllClient()
	{
		String fileName="controllers/data/clients.txt";
		FileIO fio=new FileIO();
		String values[]=fio.readFile(fileName);
		Client client[]=new Client[100];
		Client c=new Client();
		for(int i=0; i<values.length; i++)
		{
			if(values[i]!=null)
			{
				if(client[i]==null)
				{
					client[i]=c.formClient(values[i]);
				}
			}
		}
		return client;
	}
	public void write(Client client[])
	{
		String data[]=new String[100];
		for(int i=0; i<data.length; i++)
		{
			if(client[i]!=null)
			{
				data[i]=client[i].toStringClient();
			}
		}
		String fileName="controllers/data/clients.txt";
		FileIO fio= new FileIO();
		fio.writeFile(fileName, data);
		
	}
}