package views;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import models.*;
import controllers.*;

public class EmployeePanelFrame extends JFrame implements ActionListener
{
	private JPanel panel;
	private JLabel nameLabel;
	private JButton customersBtn, accountsBtn, viewTransactionsBtn, updateProfileBtn, updatePasswordBtn, logOutBtn, atmBtn;
	private User u;
	
	public EmployeePanelFrame(User u)
	{
		super("Employee Panel Frame");
		this.setSize(1000, 600);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel=new JPanel();
		this.panel.setBackground(Color.orange);
		this.panel.setLayout(null);
		
		EmployeeController ec=new EmployeeController();
		Employee emp=ec.searchEmployee(u.getUserId());
		
		this.nameLabel=new JLabel(emp.getName());
		this.nameLabel.setBounds(50, 30, 300, 40);
		this.nameLabel.setFont(new Font("Default", Font.BOLD, 20));
		this.panel.add(nameLabel);
		
		this.customersBtn=new JButton("Customers");
		this.customersBtn.setBounds(100, 200, 150, 30);
		this.customersBtn.addActionListener(this);
		this.panel.add(customersBtn);
		
		this.accountsBtn=new JButton("Accounts");
		this.accountsBtn.setBounds(270, 200, 150, 30);
		this.accountsBtn.addActionListener(this);
		this.panel.add(accountsBtn);
		
		this.viewTransactionsBtn=new JButton("View Transaction");
		this.viewTransactionsBtn.setBounds(440, 200, 150, 30);
		this.viewTransactionsBtn.addActionListener(this);
		this.panel.add(viewTransactionsBtn);
		
		this.atmBtn=new JButton("Atms");
		this.atmBtn.setBounds(610, 200, 150, 30);
		this.atmBtn.addActionListener(this);
		this.panel.add(atmBtn);
		
		this.updateProfileBtn=new JButton("Update Profile");
		this.updateProfileBtn.setBounds(100, 250, 150, 30);
		this.updateProfileBtn.addActionListener(this);
		this.panel.add(updateProfileBtn);
		
		this.updatePasswordBtn=new JButton("Change Password");
		this.updatePasswordBtn.setBounds(270, 250, 150, 30);
		this.updatePasswordBtn.addActionListener(this);
		this.panel.add(updatePasswordBtn);
		
		this.logOutBtn=new JButton("Log Out");
		this.logOutBtn.setBounds(440, 250, 150, 30);
		this.logOutBtn.addActionListener(this);
		this.panel.add(logOutBtn);
		
		this.add(panel);
		this.u=u;
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String command= ae.getActionCommand();
		
		
		if(customersBtn.getText().equals(command))
		{
			CustomerOperationFrame cof=new CustomerOperationFrame(this.u);
			this.setVisible(false);
			cof.setVisible(true);
		}
		if(accountsBtn.getText().equals(command))
		{
			AccountOperationFrame aof=new AccountOperationFrame(this.u);
			this.setVisible(false);
			aof.setVisible(true);
		}
		if(viewTransactionsBtn.getText().equals(command))
		{
			ViewTransactionFrame vtf=new ViewTransactionFrame(this.u);
			this.setVisible(false);
			vtf.setVisible(true);
		}
		if(atmBtn.getText().equals(command))
		{
			AtmOperationFrame aof= new AtmOperationFrame(this.u);
			this.setVisible(false);
			aof.setVisible(true);
		}
		if(updateProfileBtn.getText().equals(command))
		{
			EmployeeUpdateProfileFrame eupf=new EmployeeUpdateProfileFrame(this.u);
			this.setVisible(false);
			eupf.setVisible(true);
		}
		if(updatePasswordBtn.getText().equals(command))
		{
			EmployeeUpdatePasswordFrame eupf=new EmployeeUpdatePasswordFrame(this.u);
			this.setVisible(false);
			eupf.setVisible(true);
		}
		if(logOutBtn.getText().equals(command))
		{
			LoginFrame lf=new LoginFrame();
			this.setVisible(false);
			lf.setVisible(true);
		}
	}
}