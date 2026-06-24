package views;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import models.*;
import controllers.*; 

public class EmployeeUpdatePasswordFrame extends JFrame implements ActionListener
{
	private JPanel panel;
	private JLabel titleLabel, currentPassLabel, newPassLabel;
	private JPasswordField currentPassPF, newPassPF;
	private JButton updateBtn, backBtn;
	private User u;
	private Employee emp;
	
	public EmployeeUpdatePasswordFrame(User u)
	{
		super("Emplyoee Update Password Frame");
		this.setSize(800,600);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel=new JPanel();
		this.panel.setLayout(null);
		
		EmployeeController adc=new EmployeeController();
		Employee a=adc.searchEmployee(u.getUserId());
		
		
		this.titleLabel=new JLabel("Update Password");
		this.titleLabel.setBounds(50, 50, 200, 30);
		this.titleLabel.setFont(new Font("Default", Font.BOLD, 20));
		this.panel.add(titleLabel);
			
		this.currentPassLabel=new JLabel("Current Password: ");
		this.currentPassLabel.setBounds(250, 200, 150, 30);
		this.panel.add(currentPassLabel);
		
		this.currentPassPF=new JPasswordField();
		this.currentPassPF.setBounds(400, 200, 150, 30);
		this.panel.add(currentPassPF);
		
		this.newPassLabel=new JLabel("New Password: ");
		this.newPassLabel.setBounds(250, 250, 150, 30);
		this.panel.add(newPassLabel);
		
		this.newPassPF=new JPasswordField();
		this.newPassPF.setBounds(400,250, 150, 30);
		this.panel.add(newPassPF);
		
		this.updateBtn=new JButton("Update");
		this.updateBtn.setBounds(250, 350, 100, 30);
		this.updateBtn.addActionListener(this);
		this.panel.add(updateBtn);
		
		this.backBtn=new JButton("Back");
		this.backBtn.setBounds(400, 350, 100, 30);
		this.backBtn.addActionListener(this);
		this.panel.add(backBtn);
		
		
		
		this.add(panel);
		this.u=u;
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String command=ae.getActionCommand();
		
		if(updateBtn.getText().equals(command))
		{
			UserController uc=new UserController();
			EmployeeController ac=new EmployeeController();
			String newPass=newPassPF.getText();
			String currentPass=currentPassPF.getText();
			if(this.u.getPassword().equals(currentPass))
			{
				this.u.setPassword(newPass);
				uc.updateUser(this.u);
				
				JOptionPane.showMessageDialog(this,"Password Updated");
			}
			else
			{
				JOptionPane.showMessageDialog(this,"Wrong Current Passwords");
			}
		}
		
		if(backBtn.getText().equals(command))
		{
			EmployeePanelFrame apf=new EmployeePanelFrame(this.u);
			this.setVisible(false);
			apf.setVisible(true);
		}
	}
}