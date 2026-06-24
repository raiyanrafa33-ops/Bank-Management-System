package views;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import models.*;
import controllers.*;

public class AdminPanelFrame extends JFrame implements ActionListener
{
	private JPanel panel;
	private JLabel nameLabel;
	private JButton adminsBtn, employeesBtn, viewCustomersBtn, viewAccountsBtn, atmsBtn, viewTransactionsBtn, updateProfileBtn, updatePasswordBtn, logOutBtn;
	private User u;
	
	public AdminPanelFrame(User u)
	{
		super("Admin Panel Frame");
		this.setSize(1000, 600);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel=new JPanel();
		this.panel.setBackground(Color.green);
		this.panel.setLayout(null);
		
		AdminController adc=new AdminController();
		Admin a=adc.searchAdmin(u.getUserId());
		
		this.nameLabel=new JLabel(a.getName());
		this.nameLabel.setBounds(50, 30, 300, 40);
		this.nameLabel.setFont(new Font("Default", Font.BOLD, 20));
		this.panel.add(nameLabel);
		
		this.adminsBtn=new JButton("Admins");
		this.adminsBtn.setBounds(100, 200, 150, 30);
		this.adminsBtn.addActionListener(this);
		this.panel.add(adminsBtn);
		
		this.employeesBtn=new JButton("Employees");
		this.employeesBtn.setBounds(270, 200, 150, 30);
		this.employeesBtn.addActionListener(this);
		this.panel.add(employeesBtn);
		
		this.viewCustomersBtn=new JButton("View Customers");
		this.viewCustomersBtn.setBounds(440, 200, 150, 30);
		this.viewCustomersBtn.addActionListener(this);
		this.panel.add(viewCustomersBtn);
		
		this.viewAccountsBtn=new JButton("View Accounts");
		this.viewAccountsBtn.setBounds(610, 200, 150, 30);
		this.viewAccountsBtn.addActionListener(this);
		this.panel.add(viewAccountsBtn);
		
		this.atmsBtn=new JButton("ATMs");
		this.atmsBtn.setBounds(780, 200, 150, 30);
		this.atmsBtn.addActionListener(this);
		this.panel.add(atmsBtn);
		
		this.viewTransactionsBtn=new JButton("View Transaction");
		this.viewTransactionsBtn.setBounds(100, 250, 150, 30);
		this.viewTransactionsBtn.addActionListener(this);
		this.panel.add(viewTransactionsBtn);
		
		this.updateProfileBtn=new JButton("Update Profile");
		this.updateProfileBtn.setBounds(270, 250, 150, 30);
		this.updateProfileBtn.addActionListener(this);
		this.panel.add(updateProfileBtn);
		
		this.updatePasswordBtn=new JButton("Change Password");
		this.updatePasswordBtn.setBounds(440, 250, 150, 30);
		this.updatePasswordBtn.addActionListener(this);
		this.panel.add(updatePasswordBtn);
		
		this.logOutBtn=new JButton("Log Out");
		this.logOutBtn.setBounds(610, 250, 150, 30);
		this.logOutBtn.addActionListener(this);
		this.panel.add(logOutBtn);
		
		this.add(panel);
		this.u=u;
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String command= ae.getActionCommand();
		
		if(adminsBtn.getText().equals(command))
		{
			AdminOperationFrame aof=new AdminOperationFrame(this.u);
			this.setVisible(false);
			aof.setVisible(true);
		}
		if(employeesBtn.getText().equals(command))
		{
			EmployeeOperationFrame eof=new EmployeeOperationFrame(this.u);
			this.setVisible(false);
			eof.setVisible(true);
		}
		if(viewCustomersBtn.getText().equals(command))
		{
			ViewCustomerFrame vcf=new ViewCustomerFrame(this.u);
			this.setVisible(false);
			vcf.setVisible(true);
		}
		if(viewAccountsBtn.getText().equals(command))
		{
			ViewAccountFrame vaf=new ViewAccountFrame(this.u);
			this.setVisible(false);
			vaf.setVisible(true);
		}
		if(atmsBtn.getText().equals(command))
		{
			AtmOperationFrame aof=new AtmOperationFrame(this.u);
			this.setVisible(false);
			aof.setVisible(true);
		}
		if(viewTransactionsBtn.getText().equals(command))
		{
			ViewTransactionFrame vtf=new ViewTransactionFrame(this.u);
			this.setVisible(false);
			vtf.setVisible(true);
		}
		if(updateProfileBtn.getText().equals(command))
		{
			AdminUpdateProfileFrame aupf=new AdminUpdateProfileFrame(this.u);
			this.setVisible(false);
			aupf.setVisible(true);
		}
		if(updatePasswordBtn.getText().equals(command))
		{
			AdminUpdatePasswordFrame upf=new AdminUpdatePasswordFrame(this.u);
			this.setVisible(false);
			upf.setVisible(true);
		}
		if(logOutBtn.getText().equals(command))
		{
			LoginFrame lf=new LoginFrame();
			this.setVisible(false);
			lf.setVisible(true);
		}
	}
}