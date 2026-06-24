package views;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import models.*;
import controllers.*;

public class CustomerPanelFrame extends JFrame implements ActionListener
{
	private JPanel panel;
	private JLabel nameLabel;
	private JButton withdrawBtn, depositBtn, transferBtn, updateProfileBtn, updatePasswordBtn, viewAccountsBtn, viewTransactionBtn, logOutBtn;
	private Font titleFont;
	private User u;
	
	public CustomerPanelFrame(User u)
	{
		super("Customer Panel Frame");
		String userId= u.getUserId();
		ClientController cc= new ClientController();
		Client c=cc.searchClient(userId);
		String name=c.getName();
		
		this.setSize(800, 600);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.titleFont=new Font("Default", Font.BOLD, 14);
		
		this.panel=new JPanel();
		this.panel.setBackground(Color.cyan);
		this.panel.setLayout(null);
		
		this.nameLabel=new JLabel(name);
		this.nameLabel.setBounds(300, 100, 200, 80);
		this.nameLabel.setFont(titleFont);
		this.panel.add(nameLabel);
		
		this.withdrawBtn=new JButton("Withdraw");
		this.withdrawBtn.setBounds(100, 250, 150, 30);
		this.withdrawBtn.addActionListener(this);
		this.panel.add(withdrawBtn);
		
		this.depositBtn=new JButton("Deposit");
		this.depositBtn.setBounds(270, 250, 150, 30);
		this.depositBtn.addActionListener(this);
		this.panel.add(depositBtn);
		
		this.transferBtn=new JButton("Transfer");
		this.transferBtn.setBounds(440, 250, 150, 30);
		this.transferBtn.addActionListener(this);
		this.panel.add(transferBtn);
		
		this.viewAccountsBtn=new JButton("View Accounts");
		this.viewAccountsBtn.setBounds(610, 250, 150, 30);
		this.viewAccountsBtn.addActionListener(this);
		this.panel.add(viewAccountsBtn);
		
		this.updateProfileBtn=new JButton("Update Profile");
		this.updateProfileBtn.setBounds(100, 300, 150, 30);
		this.updateProfileBtn.addActionListener(this);
		this.panel.add(updateProfileBtn);
		
		this.updatePasswordBtn=new JButton("Update Password");
		this.updatePasswordBtn.setBounds(270, 300, 150, 30);
		this.updatePasswordBtn.addActionListener(this);
		this.panel.add(updatePasswordBtn);
		
		this.viewTransactionBtn=new JButton("View Transaction");
		this.viewTransactionBtn.setBounds(440, 300, 150, 30);
		this.viewTransactionBtn.addActionListener(this);
		this.panel.add(viewTransactionBtn);
		
		this.logOutBtn=new JButton("Log Out");
		this.logOutBtn.setBounds(610, 300, 150, 30);
		this.logOutBtn.addActionListener(this);
		this.panel.add(logOutBtn);
		
		this.add(panel);
		this.u=u;
		
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String command= ae.getActionCommand();
		
		if(withdrawBtn.getText().equals(command))
		{
			AccountController acc = new AccountController();
			Account a[]=acc.searchAccountByUserId(this.u.getUserId());
			if(a!=null)
			{
				WithdrawFrame wf=new WithdrawFrame(this.u);
				this.setVisible(false);
				wf.setVisible(true);
			}
			else
			{
				JOptionPane.showMessageDialog(this,"No Accounts Available.");
			}
			
		}
		
		if(depositBtn.getText().equals(command))
		{
			AccountController acc = new AccountController();
			Account a[]=acc.searchAccountByUserId(this.u.getUserId());
			if(a!=null)
			{
				DepositFrame wf=new DepositFrame(this.u);
				this.setVisible(false);
				wf.setVisible(true);
			}
			else
			{
				JOptionPane.showMessageDialog(this,"No Accounts Available.");
			}
		}
		
		if(transferBtn.getText().equals(command))
		{
			AccountController acc = new AccountController();
			Account a[]=acc.searchAccountByUserId(this.u.getUserId());
			if(a!=null)
			{
				TransferFrame tf=new TransferFrame(this.u);
				this.setVisible(false);
				tf.setVisible(true);
			}
			else
			{
				JOptionPane.showMessageDialog(this,"No Accounts Available.");
			}
			
		}
		
		if(viewAccountsBtn.getText().equals(command))
		{
			AccountController acc = new AccountController();
			Account a[]=acc.searchAccountByUserId(this.u.getUserId());
			if(a!=null)
			{
				CustomerViewAccountFrame cvaf=new CustomerViewAccountFrame(this.u);
				this.setVisible(false);
				cvaf.setVisible(true);
			}
			else
			{
				JOptionPane.showMessageDialog(this,"No Accounts Available.");
			}
			
		}
		
		if(updateProfileBtn.getText().equals(command))
		{
			CustomerUpdateProfileFrame cpf=new CustomerUpdateProfileFrame(this.u);
			this.setVisible(false);
			cpf.setVisible(true);
		}
		
		if(updatePasswordBtn.getText().equals(command))
		{
			CustomerUpdatePasswordFrame cupf=new CustomerUpdatePasswordFrame(this.u);
			this.setVisible(false);
			cupf.setVisible(true);
		}
		
		if(viewTransactionBtn.getText().equals(command))
		{
			AccountController acc = new AccountController();
			Account a[]=acc.searchAccountByUserId(this.u.getUserId());
			if(a!=null)
			{
				CustomerViewTransactionFrame cvtf=new CustomerViewTransactionFrame(this.u);
				this.setVisible(false);
				cvtf.setVisible(true);
			}
			else
			{
				JOptionPane.showMessageDialog(this,"No Accounts Available.");
			}
			
		}
		
		if(logOutBtn.getText().equals(command))
		{
			LoginFrame lf=new LoginFrame();
			this.setVisible(false);
			lf.setVisible(true);
		}
		
	}
}