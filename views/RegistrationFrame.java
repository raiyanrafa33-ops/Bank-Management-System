package views;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import models.*;
import controllers.*;

public class RegistrationFrame extends JFrame implements ActionListener
{
	private JPanel panel;
	private JLabel userIdLabel, nameLabel, emailLabel, phoneNoLabel, genderLabel, ageLabel, addressLabel,secQuesLabel, quesLabel, secAnsLabel, passLabel, membershipLabel;
	private JTextField userIdTF, nameTF, emailTF, phoneNoTF, ageTF, addressTF, secAnsTF;
	private JPasswordField passPF;
	private JRadioButton maleRB, femaleRB, bronzeRB, goldRB, platRB;
	private JButton submitBtn, backBtn;
	private ButtonGroup btng, btng2;
	
	public RegistrationFrame()
	{
		super("Registration Frame");
		this.setSize(800, 600);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel=new JPanel();
		this.panel.setBackground(Color.cyan);
		this.panel.setLayout(null);
		
		this.userIdLabel=new JLabel("User Id: ");
		this.userIdLabel.setBounds(50,100,100,20);
		this.panel.add(userIdLabel);
		
		this.userIdTF=new JTextField();
		this.userIdTF.setBounds(150, 95, 200,30);
		this.panel.add(userIdTF);
		
		this.nameLabel=new JLabel("Name: ");
		this.nameLabel.setBounds(50, 140, 100,20);
		this.panel.add(nameLabel);
		
		this.nameTF= new JTextField();
		this.nameTF.setBounds(150, 135, 200, 30);
		this.panel.add(nameTF);
		
		this.emailLabel= new JLabel("Email: ");
		this.emailLabel.setBounds(50, 180, 100, 20);
		this.panel.add(emailLabel);
		
		this.emailTF=new JTextField();
		this.emailTF.setBounds(150,175,200,30);
		this.panel.add(emailTF);
		
		this.phoneNoLabel=new JLabel("Phone No:");
		this.phoneNoLabel.setBounds(50, 220, 100, 20);
		this.panel.add(phoneNoLabel);
		
		this.phoneNoTF=new JTextField();
		this.phoneNoTF.setBounds(150, 215, 200, 30);
		this.panel.add(phoneNoTF);
		
		this.genderLabel=new JLabel("Gender: ");
		this.genderLabel.setBounds(50, 260, 100, 20);
		this.panel.add(genderLabel);
		
		this.maleRB= new JRadioButton("Male");
		this.maleRB.setBounds(150, 260, 100, 20);
		this.panel.add(maleRB);
		
		this.femaleRB= new JRadioButton("Female");
		this.femaleRB.setBounds(250, 260, 100, 20);
		this.panel.add(femaleRB);
		
		this.btng= new ButtonGroup();
		this.btng.add(maleRB);
		this.btng.add(femaleRB);
		
		this.ageLabel= new JLabel("Age: ");
		this.ageLabel.setBounds(50, 300, 100, 20);
		this.panel.add(ageLabel);
		
		this.ageTF= new JTextField();
		this.ageTF.setBounds(150, 295, 200, 30);
		this.panel.add(ageTF);
		
		this.addressLabel=new JLabel("Address:");
		this.addressLabel.setBounds(400, 100, 100, 20);
		this.panel.add(addressLabel);
		
		this.addressTF=new JTextField();
		this.addressTF.setBounds(500, 95, 200,30);
		this.panel.add(addressTF);
		
		this.secQuesLabel=new JLabel("Security Question: ");
		this.secQuesLabel.setBounds(400, 140, 150, 20);
		this.panel.add(secQuesLabel);
		
		this.quesLabel= new JLabel("What is your pet name?");
		this.quesLabel.setBounds(510, 140, 200, 20);
		this.panel.add(quesLabel);
		
		this.secAnsLabel= new JLabel("Security Answer: ");
		this.secAnsLabel.setBounds(400, 180, 100, 20);
		this.panel.add(secAnsLabel);
		
		this.secAnsTF= new JTextField();
		this.secAnsTF.setBounds(500, 175, 200, 30);
		this.panel.add(secAnsTF);
		
		this.passLabel= new JLabel("Password: ");
		this.passLabel.setBounds(400, 220, 100, 20);
		this.panel.add(passLabel);
		
		this.passPF= new JPasswordField();
		this.passPF.setBounds(500, 215, 200, 30);
		this.panel.add(passPF);
		
		this.membershipLabel=new JLabel("Membership: ");
		this.membershipLabel.setBounds(400, 260, 100, 20);
		this.panel.add(membershipLabel);
		
		this.bronzeRB =new JRadioButton("Bronze");
		this.bronzeRB.setBounds(500, 260, 70, 20);
		this.panel.add(bronzeRB);
		
		this.goldRB =new JRadioButton("Gold");
		this.goldRB.setBounds(570, 260, 50, 20);
		this.panel.add(goldRB);
		
		this.platRB =new JRadioButton("Platinum");
		this.platRB.setBounds(630, 260, 80, 20);
		this.panel.add(platRB);
		
		this.btng2=new ButtonGroup();
		this.btng2.add(bronzeRB);
		this.btng2.add(goldRB);
		this.btng2.add(platRB);
		
		this.submitBtn= new JButton("Submit");
		this.submitBtn.setBounds(100, 360, 100, 30);
		this.submitBtn.addActionListener(this);
		this.panel.add(submitBtn);
		
		this.backBtn= new JButton("Back");
		this.backBtn.setBounds(250, 360, 100, 30);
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
			if((!userIdTF.getText().isEmpty()) && (!nameTF.getText().isEmpty()) && (!emailTF.getText().isEmpty()) && (!phoneNoTF.getText().isEmpty()) && (!ageTF.getText().isEmpty()) && (!addressTF.getText().isEmpty()) && (!secAnsTF.getText().isEmpty()) && (!passPF.getText().isEmpty()) && (maleRB.isSelected() || femaleRB.isSelected()) && (bronzeRB.isSelected() || (goldRB.isSelected()) || (platRB.isSelected())))
			{
				String userId=userIdTF.getText();
				String name=nameTF.getText();
				String email=emailTF.getText();
				String phoneNo=phoneNoTF.getText();
				String age=ageTF.getText();
				String address=addressTF.getText();
				String secAns=secAnsTF.getText();
				String pass=passPF.getText();
				String gender="";
				String membershipType="";
				
				if(maleRB.isSelected())
				{
					gender= maleRB.getText();
				}
				else
				{
					gender= femaleRB.getText();
				}
				
				if(bronzeRB.isSelected())
				{
					membershipType="Bronze";
				}
				else if(goldRB.isSelected())
				{
					membershipType="Gold";
				}
				else if(platRB.isSelected())
				{
					membershipType="Platinum";
				}
				
				int role=3;
				
				User u= new User(userId, role, secAns, pass);
				UserController uc = new UserController();
				uc.insertUser(u);
				
				Client c=new Client(userId, name, gender,Integer.parseInt(age), email, phoneNo, address, role, secAns, pass, membershipType);
				ClientController cc= new ClientController();
				cc.insertClient(c);
				
				JOptionPane.showMessageDialog(this, "Registration Successful!");
				
			}
			else
			{
				JOptionPane.showMessageDialog(this,"Please Fill all the field properly");
			}
			
			LoginFrame lf= new LoginFrame();
			this.setVisible(false);
			lf.setVisible(true);
		}
	}
}
