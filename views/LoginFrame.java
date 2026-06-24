package views;


import java.lang.*;
import controllers.*;
import models.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame implements ActionListener
{
	private JPanel panel;
	private JLabel headLabel, titleLabel, userIdLabel, passwordLabel;
	private JTextField userIdTF;
	private JPasswordField passPF;
	private JButton logInBtn, registerBtn, forgetPassBtn, exitBtn;
	private Font headFont;
	private Font titleFont;
	private Font textFont;
	
	public LoginFrame()
	{
		super("title Login");
		this.setSize(800, 600);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.headFont=new Font("Default", Font.BOLD, 20);
		this.titleFont=new Font("Default", Font.BOLD, 18);
		
		this.panel=new JPanel();
		this.panel.setBackground(Color.yellow);
		this.panel.setLayout(null);
		
		this.headLabel= new JLabel("Bank Management System");
		this.headLabel.setFont(headFont);
		this.headLabel.setBounds(50, 30, 300, 40);
		this.panel.add(headLabel);
		
		this.titleLabel=new JLabel("LOGIN");
		this.titleLabel.setFont(titleFont);
		this.titleLabel.setBounds(350, 100, 200, 80);
		this.panel.add(titleLabel);
		
		this.userIdLabel=new JLabel("User ID: ");
		this.userIdLabel.setBounds(200, 200, 100, 20);
		this.panel.add(userIdLabel);
		
		this.userIdTF=new JTextField();
		this.userIdTF.setBounds(300, 195, 200, 30);
		this.panel.add(userIdTF);
		
		this.passwordLabel=new JLabel("Password: ");
		this.passwordLabel.setBounds(200, 250, 100, 20);
		this.panel.add(passwordLabel);
		
		this.passPF=new JPasswordField();
		this.passPF.setBounds(300, 245, 200, 30);
		this.panel.add(passPF);
		
		this.logInBtn= new JButton("Log In");
		this.logInBtn.setBounds(200, 300, 120, 30);
		this.logInBtn.addActionListener(this);
		this.panel.add(logInBtn);
		
		this.forgetPassBtn= new JButton("Forget Password");
		this.forgetPassBtn.setBounds(370, 300, 130, 30);
		this.forgetPassBtn.addActionListener(this);
		this.panel.add(forgetPassBtn);
		
		this.registerBtn= new JButton("Register");
		this.registerBtn.setBounds(200, 350, 120, 30);
		this.registerBtn.addActionListener(this);
		this.panel.add(registerBtn);
		
		this.exitBtn= new JButton("Exit");
		this.exitBtn.setBounds(370, 350, 130, 30);
		this.exitBtn.addActionListener(this);
		this.panel.add(exitBtn);
		
	
		this.add(panel);
		
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String command=ae.getActionCommand();
		if(exitBtn.getText().equals(command))
		{
			System.exit(0);
		}
		if(registerBtn.getText().equals(command))
		{
			RegistrationFrame rf= new RegistrationFrame();
			this.setVisible(false);
			rf.setVisible(true);
		}
		if(logInBtn.getText().equals(command))
		{
			String userIdTFValue=userIdTF.getText();
			String passPFValue=passPF.getText();
			if((!userIdTF.getText().isEmpty()) && (!passPF.getText().isEmpty()))
			{
				User u=new User();
				UserController uc=new UserController();
				u=uc.searchUser(userIdTF.getText());
				
				if(u!=null)
				{
					if(u.getPassword().equals(passPF.getText()))
						{
							if(u.getRole()==(1))
							{
								AdminPanelFrame apf=new AdminPanelFrame(u);
								this.setVisible(false);
								apf.setVisible(true);
							}
							else if(u.getRole()==(2))
							{
								EmployeePanelFrame epf=new EmployeePanelFrame(u);
								this.setVisible(false);
								epf.setVisible(true);
							}
							else if(u.getRole()==(3))
							{
								CustomerPanelFrame cpf=new CustomerPanelFrame(u);
								this.setVisible(false);
								cpf.setVisible(true);
							}
							else
							{
								JOptionPane.showMessageDialog(this,"Contact Support");
							}
						}

						else
						{
							JOptionPane.showMessageDialog(this,"Wrong Password!");
						}
				}
				else
				{
					JOptionPane.showMessageDialog(this,"User Not Found!");
				}
				
			}
			else
			{
				JOptionPane.showMessageDialog(this,"Please Fill all the field properly");
			}
		}
		if(forgetPassBtn.getText().equals(command))
		{
			ForgetPasswordFrame fpf=new ForgetPasswordFrame();
			this.setVisible(false);
			fpf.setVisible(true);
		}
		
	}
	
}