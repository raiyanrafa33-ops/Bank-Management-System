package views;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import models.*;
import controllers.*;

public class ForgetPasswordFrame extends JFrame implements ActionListener
{
	private JPanel panel;
	private JLabel titleLabel, userIdLabel, secQuesLabel, quesLabel, secAnsLabel, passLabel;
	private JTextField userIdTF, secAnsTF;
	private JPasswordField passPF;
	private JButton submitBtn, backBtn;
	private Font titleFont;
	
	public ForgetPasswordFrame()
	{
		super("Forget Password Frame");
		this.setSize(800, 600);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.titleFont=new Font("Default", Font.BOLD, 18);
		
		this.panel=new JPanel();
			this.panel.setBackground(Color.red);
		this.panel.setLayout(null);
		
		this.titleLabel=new JLabel("Forget Password");
		this.titleLabel.setBounds(300, 100, 200, 80);
		this.titleLabel.setFont(titleFont);
		this.panel.add(titleLabel);
		
		this.userIdLabel=new JLabel("User ID: ");
		this.userIdLabel.setBounds(200, 200, 100, 20);
		this.panel.add(userIdLabel);
		
		this.userIdTF=new JTextField();
		this.userIdTF.setBounds(300, 195, 200, 30);
		this.panel.add(userIdTF);
		
		this.secQuesLabel=new JLabel("Security Question: ");
		this.secQuesLabel.setBounds(200, 250, 110, 20);
		this.panel.add(secQuesLabel);
		
		this.quesLabel=new JLabel("What is your pet name?");
		this.quesLabel.setBounds(310, 250, 200, 20);
		this.panel.add(quesLabel);
		
		this.secAnsLabel=new JLabel("Security Ans: ");
		this.secAnsLabel.setBounds(200, 300, 100, 20);
		this.panel.add(secAnsLabel);
		
		this.secAnsTF=new JTextField();
		this.secAnsTF.setBounds(300, 295, 200, 30);
		this.panel.add(secAnsTF);
		
		this.passLabel=new JLabel("Password: ");
		this.passLabel.setBounds(200, 350, 100, 20);
		this.panel.add(passLabel);
		
		this.passPF=new JPasswordField();
		this.passPF.setBounds(300, 345, 200, 30);
		this.panel.add(passPF);
		
		
		
		this.submitBtn= new JButton("Submit");
		this.submitBtn.setBounds(100, 400, 100, 30);
		this.submitBtn.addActionListener(this);
		this.panel.add(submitBtn);
		
		this.backBtn= new JButton("Back");
		this.backBtn.setBounds(250, 400, 100, 30);
		this.backBtn.addActionListener(this);
		this.panel.add(backBtn);
		
		this.add(panel);
	}
	public void actionPerformed(ActionEvent ae)
	{
		String command=ae.getActionCommand();
		
		if(backBtn.getText().equals(command))
		{
			LoginFrame lf= new LoginFrame();
			this.setVisible(false);
			lf.setVisible(true);
		}
		
		if(submitBtn.getText().equals(command))
		{
			if(!userIdTF.getText().isEmpty()  &&  !passPF.getText().isEmpty()  &&  !secAnsTF.getText().isEmpty())
			{
				String userIdTFValue= userIdTF.getText();
				String passPFValue= passPF.getText();
				String secAnsTFValue= secAnsTF.getText();
				UserController uc= new UserController();
				User u= uc.searchUser(userIdTFValue);
				if(u.getSecurityAns().equals(secAnsTFValue))
				{
					u.setPassword(passPFValue);
					uc.updateUser(u);
					
					LoginFrame lf= new LoginFrame();
					this.setVisible(false);
					lf.setVisible(true);
					
					JOptionPane.showMessageDialog(this, "Password Changed Successfully!");
				}
				else
				{
					JOptionPane.showMessageDialog(this, "Wrong Security Ans");
				}
			}
		}
	}
}
