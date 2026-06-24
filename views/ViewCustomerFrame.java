package views;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import models.*;
import controllers.*; 

public class ViewCustomerFrame extends JFrame implements ActionListener
{
	private JPanel panel;
	private JLabel titleLabel;
	private JButton backBtn;
	private JTable customerTable;
	private JScrollPane customerTableSP;
	private User u;
	
	public ViewCustomerFrame(User u)
	{
		super("View Customer Frame");
		this.setSize(800,600);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel=new JPanel();
		this.panel.setLayout(null);
		
		
		this.titleLabel=new JLabel("Customers");
		this.titleLabel.setBounds(50, 50, 200, 30);
		this.titleLabel.setFont(new Font("Default", Font.BOLD, 20));
		this.panel.add(titleLabel);
			
		ClientController cc=new ClientController();
		Client clientList[]=cc.getAllClient();
		String clientListData[][]=new String[clientList.length][8];
		
		for(int i=0; i<clientList.length; i++)
		{
			if(clientList[i]!=null)
			{
				clientListData[i][0]=clientList[i].getUserId();
				clientListData[i][1]=clientList[i].getName();
				clientListData[i][2]=clientList[i].getGender();
				clientListData[i][3]=String.valueOf(clientList[i].getAge());
				clientListData[i][4]=clientList[i].getEmail();
				clientListData[i][5]=clientList[i].getPhoneNo();
				clientListData[i][6]=clientList[i].getAddress();
				clientListData[i][7]=clientList[i].getMembershipType();
			}
		}
		String head[]={"UserID","Name", "Gender", "Age", "Email", "PhoneNo", "Address","Membership"};
		this.customerTable=new JTable(clientListData, head);
		this.customerTableSP=new JScrollPane(customerTable);
		this.customerTableSP.setBounds(50, 200, 700, 500);
		this.customerTable.setEnabled(false);
		this.panel.add(customerTableSP);
		
		this.backBtn=new JButton("back");
		this.backBtn.setBounds(250, 50, 100, 30);
		this.backBtn.addActionListener(this);
		this.panel.add(backBtn);
		
		
		
		this.add(panel);
		this.u=u;
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String command=ae.getActionCommand();
		
		if(backBtn.getText().equals(command))
		{
			AdminPanelFrame apf=new AdminPanelFrame(this.u);
			this.setVisible(false);
			apf.setVisible(true);
		}
	}
}