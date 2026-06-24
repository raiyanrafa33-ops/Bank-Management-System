package views;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import models.*;
import controllers.*; 

public class ViewAccountFrame extends JFrame implements ActionListener
{
	private JPanel panel;
	private JLabel titleLabel;
	private JButton backBtn;
	private JTable accountTable;
	private JScrollPane accountTableSP;
	private User u;
	
	public ViewAccountFrame(User u)
	{
		super("View Account Frame");
		this.setSize(800,600);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel=new JPanel();
		this.panel.setLayout(null);
		
		
		this.titleLabel=new JLabel("Accounts");
		this.titleLabel.setBounds(50, 50, 200, 30);
		this.titleLabel.setFont(new Font("Default", Font.BOLD, 20));
		this.panel.add(titleLabel);
			
		AccountController ac=new AccountController();
		Account accountList[]=ac.getAllAccount();
		String accountListData[][]=new String[accountList.length][9];
		
		for(int i=0; i<accountList.length; i++)
		{
			if(accountList[i]!=null)
			{
				accountListData[i][0]=accountList[i].getAccountId();
				accountListData[i][1]=accountList[i].getUserId();
				accountListData[i][2]=accountList[i].getAccountName();
				accountListData[i][3]=accountList[i].getAccountNumber();
				accountListData[i][4]=accountList[i].getCardNumber();
				accountListData[i][5]=accountList[i].getCategory();
				accountListData[i][6]=String.valueOf(accountList[i].getAvailableBalance());
				accountListData[i][7]=String.valueOf(accountList[i].getWithdrawLimit());
				accountListData[i][8]=String.valueOf(accountList[i].getTransferLimit());
			}
		}
		String head[]={"AccountID", "UserId", "Account Name", "A/C Number", "Card Number", "Category", "Balace", "Withdraw Limit", "Transfer Limit"};
		this.accountTable=new JTable(accountListData, head);
		this.accountTableSP=new JScrollPane(accountTable);
		this.accountTableSP.setBounds(50, 200, 700, 500);
		this.accountTable.setEnabled(false);
		this.panel.add(accountTableSP);
		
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