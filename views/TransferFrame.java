package views;

import java.lang.*;
import javax.swing.*;
import java.awt.event.*;
import models.*;
import controllers.*;

public class TransferFrame extends JFrame implements ActionListener
{
	private JPanel panel;
	private JLabel selectAccountLabel;
	private JComboBox accountCMB;
	private JButton transferBtn, backBtn;
	private User u;
	private Account a;
	
	public TransferFrame(User u)
	{
		super("Transfer Frame");
		this.setSize(800,600);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel=new JPanel();
		this.panel.setLayout(null);
		
		this.selectAccountLabel=new JLabel("Select Account: ");
		this.selectAccountLabel.setBounds(200, 200, 150, 30);
		this.panel.add(selectAccountLabel);
		
		AccountController acc=new AccountController();
		Account account[]=acc.searchAccountByUserId(u.getUserId());
		String accountNum[]=new String[account.length];
		
		for(int i=0; i<account.length; i++)
		{
			if(account[i]!=null)
			{
				accountNum[i]=account[i].getAccountNumber();
			}
		}
		
		this.accountCMB=new JComboBox(accountNum);
		this.accountCMB.setBounds(400, 200, 200, 30);
		this.panel.add(accountCMB);
		
		this.transferBtn=new JButton("Transfer");
		this.transferBtn.setBounds(250, 300, 100, 30);
		this.transferBtn.addActionListener(this);
		this.panel.add(transferBtn);
		
		this.backBtn=new JButton("Back");
		this.backBtn.setBounds(400, 300, 100, 30);
		this.backBtn.addActionListener(this);
		this.panel.add(backBtn);
		
		this.add(panel);
		this.u=u;
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String command= ae.getActionCommand();
		
		if(transferBtn.getText().equals(command))
		{
			String accountNumber=accountCMB.getSelectedItem().toString();
			AccountController acc=new AccountController();
			a=acc.searchAccountByAccountNumber(accountNumber);
			
			TransferOperationFrame wof= new TransferOperationFrame(this.u, this.a);
			this.setVisible(false);
		    wof.setVisible(true);
			
		}
		if(backBtn.getText().equals(command))
		{
			CustomerPanelFrame cpf=new CustomerPanelFrame(this.u);
			this.setVisible(false);
			cpf.setVisible(true);
		}
	}
}