package views; 

import java.lang.*;
import javax.swing.*;
import java.awt.event.*;
import models.*;
import controllers.*;

public class AdminOperationFrame extends JFrame implements ActionListener
{
	private JLabel userIdLabel, nameLabel, emailLabel, phoneNoLabel, genderLabel, ageLabel, addressLabel, secQueLabel, secAnsLabel, passLabel, adminTypeLabel;
	private JTextField userIdTF, nameTF, emailTF, phoneNoTF, ageTF, addressTF, secAnsTF;
	private JButton addBtn, removeBtn, updateBtn, resetBtn,searchBtn, backBtn;
	private JPasswordField passPF;
	private JRadioButton maleRB, femaleRB;
	private ButtonGroup btng;
	private JComboBox adminTypeCMB;
	private JTable adminTable;
	private JScrollPane adminTableSP;
	private JPanel panel;
	private User u;
	
	public AdminOperationFrame(User u)
	{
		super("Admin Operation Frame");
		this.setSize(800, 800);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel= new JPanel();
		this.panel.setLayout(null);
		
		this.userIdLabel=new JLabel("User Id:");
		this.userIdLabel.setBounds(50,50,60,30);
		this.panel.add(userIdLabel);
		
		this.userIdTF=new JTextField();
		this.userIdTF.setBounds(120,50,100,30);
		this.panel.add(userIdTF);
		
		this.nameLabel=new JLabel("Name:");
		this.nameLabel.setBounds(50,100,60,30);
		this.panel.add(nameLabel);
		
		this.nameTF=new JTextField();
		this.nameTF.setBounds(120,100,100,30);
		this.panel.add(nameTF);
		
		this.emailLabel=new JLabel("Email:");
		this.emailLabel.setBounds(50,150,60,30);
		this.panel.add(emailLabel);
		
		this.emailTF=new JTextField();
		this.emailTF.setBounds(120,150,100,30);
		this.panel.add(emailTF);
		
		this.phoneNoLabel=new JLabel("Phone No:");
		this.phoneNoLabel.setBounds(50,200,60,30);
		this.panel.add(phoneNoLabel);
		
		this.phoneNoTF=new JTextField();
		this.phoneNoTF.setBounds(120,200,100,30);
		this.panel.add(phoneNoTF);
		
		this.genderLabel=new JLabel("Gender:");
		this.genderLabel.setBounds(50,250,60,30);
		this.panel.add(genderLabel);
		
		this.maleRB=new JRadioButton("Male");
		this.maleRB.setBounds(120,250,60,30);
		this.panel.add(maleRB);
		
		this.femaleRB=new JRadioButton("Female");
		this.femaleRB.setBounds(190,250,80,30);
		this.panel.add(femaleRB);
		
		this.btng=new ButtonGroup();
		btng.add(maleRB);
		btng.add(femaleRB);
		
		this.ageLabel=new JLabel("Age:");
		this.ageLabel.setBounds(50,300,60,30);
		this.panel.add(ageLabel);
		
		this.ageTF=new JTextField();
		this.ageTF.setBounds(120,300,100,30);
		this.panel.add(ageTF);
		
		this.addressLabel=new JLabel("Address:");
		this.addressLabel.setBounds(280,50,60,30);
		this.panel.add(addressLabel);
		
		this.addressTF=new JTextField();
		this.addressTF.setBounds(350,50,100,30);
		this.panel.add(addressTF);
		
		this.secQueLabel=new JLabel("Security Ques: What is your pet name?:");
		this.secQueLabel.setBounds(280,100,300,30);
		this.panel.add(secQueLabel);
		
		this.secAnsLabel=new JLabel("Security Ans:");
		this.secAnsLabel.setBounds(280,150,100,30);
		this.panel.add(secAnsLabel);
		
		this.secAnsTF=new JTextField();
		this.secAnsTF.setBounds(390,150,100,30);
		this.panel.add(secAnsTF);
		
		this.passLabel=new JLabel("Password:");
		this.passLabel.setBounds(280,200,100,30);
		this.panel.add(passLabel);
		
		this.passPF=new JPasswordField();
		this.passPF.setBounds(390,200,100,30);
		this.panel.add(passPF);
		
		this.adminTypeLabel=new JLabel("Admin Type:");
		this.adminTypeLabel.setBounds(280,250,100,30);
		this.panel.add(adminTypeLabel);
		
		String[] item={"Boss", "Under-Boss"};
		this.adminTypeCMB=new JComboBox(item);
		this.adminTypeCMB.setBounds(390,250,200,30);
		this.panel.add(adminTypeCMB);
		
		this.addBtn=new JButton("Add Admin");
		this.addBtn.setBounds(50,350,100,30);
		this.addBtn.addActionListener(this);
		this.panel.add(addBtn);
		
		this.updateBtn=new JButton("Update Admin");
		this.updateBtn.setBounds(160,350,120,30);
		this.updateBtn.addActionListener(this);
		this.panel.add(updateBtn);
		
		this.removeBtn=new JButton("Remove Admin");
		this.removeBtn.setBounds(290,350,120,30);
		this.removeBtn.addActionListener(this);
		this.panel.add(removeBtn);
		
		this.searchBtn=new JButton("Search Admin");
		this.searchBtn.setBounds(420,350,120,30);
		this.searchBtn.addActionListener(this);
		this.panel.add(searchBtn);
		
		this.resetBtn=new JButton("Reset");
		this.resetBtn.setBounds(550,350,100,30);
		this.resetBtn.addActionListener(this);
		this.panel.add(resetBtn);
		
		this.backBtn=new JButton("Back");
		this.backBtn.setBounds(660,350,100,30);
		this.backBtn.addActionListener(this);
		this.panel.add(backBtn);
		
		AdminController adc=new AdminController();
		Admin[] adminList=adc.getAllAdmin();
		String adminData1[][]=new String[adminList.length][8];
		
		for(int i=0;i<adminList.length;i++)
		{
		
			if(adminList[i]!=null)
			{
				System.out.println(adminList[i].toStringAdmin());
				adminData1[i][0]=adminList[i].getUserId();
				adminData1[i][1]=adminList[i].getName();
				adminData1[i][2]=adminList[i].getGender();
				adminData1[i][3]=String.valueOf(adminList[i].getAge());
				adminData1[i][4]=adminList[i].getEmail();
				adminData1[i][5]=adminList[i].getPhoneNo();
				adminData1[i][6]=adminList[i].getAddress();
				adminData1[i][7]=adminList[i].getAdminType();
			}
			
			
			
		}
		
		String head1[]={"Id","Name","Gender","Age","Email","Phone No","Adress","AdminType"};
		this.adminTable=new JTable(adminData1,head1);
		this.adminTableSP=new JScrollPane(adminTable);
		this.adminTableSP.setBounds(50,380,700,400);
		this.adminTable.setEnabled(false);
		this.panel.add(adminTableSP);
		
		this.panel.revalidate();
		this.panel.repaint();
		
		this.add(panel);
		
		this.u=u;
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String command=ae.getActionCommand();
		
		if(addBtn.getText().equals(command))
		{
			if(!userIdTF.getText().isEmpty() && !nameTF.getText().isEmpty() && !emailTF.getText().isEmpty() && !phoneNoTF.getText().isEmpty() && !ageTF.getText().isEmpty() && !addressTF.getText().isEmpty() && !secAnsTF.getText().isEmpty() && ((maleRB.isSelected()) || (femaleRB.isSelected())) )
			{
				UserController uc=new UserController();
				AdminController adc=new AdminController();
				User u=uc.searchUser(userIdTF.getText());
				if(u!=null)
				{
					JOptionPane.showMessageDialog(this,"User Id is already used");
				}
				
				else
				{
					String userId=userIdTF.getText();
					String name=nameTF.getText();
					String gender="";
					if(maleRB.isSelected())
					{
						gender=maleRB.getText();
					}
					
					else
					{
						gender=femaleRB.getText();
					}
					
					int age=0;
					
					try
					{
						age=Integer.parseInt(ageTF.getText());
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
					
					String email=emailTF.getText();
					String phoneNo=phoneNoTF.getText();
					String address=addressTF.getText();
					int role=1;
					String secAns=secAnsTF.getText();
					String password=passPF.getText();
					String adminType=adminTypeCMB.getSelectedItem().toString();
					
					Admin a=new Admin(userId,name,gender,age,email,phoneNo,address,role,secAns,password,adminType);
					uc.insertUser(a);
					adc.insertAdmin(a);
					JOptionPane.showMessageDialog(this,"Operation Successful");
					
					this.setVisible(false);
					AdminOperationFrame ahf=new AdminOperationFrame(this.u);
					ahf.setVisible(true);
				}
			}
			else
			{
				JOptionPane.showMessageDialog(this,"Please fill up field properly");
			}
		}
		
		if(updateBtn.getText().equals(command))
		{
			if(!userIdTF.getText().isEmpty() &&!nameTF.getText().isEmpty() &&((maleRB.isSelected()) || (femaleRB.isSelected())) && !ageTF.getText().isEmpty() && !emailTF.getText().isEmpty() && !phoneNoTF.getText().isEmpty() && !addressTF.getText().isEmpty())
			{
				
				AdminController adc=new AdminController();
				Admin a=adc.searchAdmin(userIdTF.getText());
				if(a!=null)
				{
					String userId=userIdTF.getText();
					String name=nameTF.getText();
					String gender="";
					if(maleRB.isSelected())
					{
						gender=maleRB.getText();
					}
					
					else
					{
						gender=femaleRB.getText();
					}
					
					int age=0;
					
					try
					{
						age=Integer.parseInt(ageTF.getText());
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
					
					String email=emailTF.getText();
					String phoneNo=phoneNoTF.getText();
					String address=addressTF.getText();
					String adminType=adminTypeCMB.getSelectedItem().toString();
					
					
					a.setName(name);
					a.setGender(gender);
					a.setAge(age);
					a.setEmail(email);
					a.setPhoneNo(phoneNo);
					a.setAddress(address);
					a.setAdminType(adminType);
					adc.updateAdmin(a);
					JOptionPane.showMessageDialog(this,"Operation Successful");
					
					this.setVisible(false);
					AdminOperationFrame ahf=new AdminOperationFrame(this.u);
					ahf.setVisible(true);
					
				}
				
				else
				{
					JOptionPane.showMessageDialog(this,"Admin not found");
				}
				
				
				
				
			}
			
			else
			{
				JOptionPane.showMessageDialog(this,"Please fill up field properly");
			}
			
		}
		
		if(removeBtn.getText().equals(command))
		{
			if(!userIdTF.getText().isEmpty())
			{
				String userId=userIdTF.getText();
				UserController uc=new UserController();
				User user=uc.searchUser(userId);
				if(user!=null)
				{
					if(u.getUserId().equals(userId))
					{
						uc.deleteUser(userId);
						AdminController adc=new AdminController();
						adc.deleteAdmin(userId);
						JOptionPane.showMessageDialog(this,"Deleted Successfully");
						LoginFrame lf=new LoginFrame();
						this.setVisible(false);
						lf.setVisible(true);
					}
					else
					{
						uc.deleteUser(userId);
						AdminController adc=new AdminController();
						adc.deleteAdmin(userId);
						JOptionPane.showMessageDialog(this,"Deleted Successfully");
						AdminOperationFrame aof=new AdminOperationFrame(this.u);
						this.setVisible(false);
						aof.setVisible(true);
					}
				}
				
				else
				{
					JOptionPane.showMessageDialog(this,"Not Found");
				}
				
			}
			
			else
			{
				JOptionPane.showMessageDialog(this,"Please Provide userId");
			}
		}
		
		if(searchBtn.getText().equals(command))
		{
			if(!userIdTF.getText().isEmpty())
			{
				AdminController adc=new AdminController();
				String userId=userIdTF.getText();
				Admin a=adc.searchAdmin(userId);
				
				if(a!=null)
				{
					userIdTF.setEnabled(false);
					passPF.setEnabled(false);
					secAnsTF.setEnabled(false);
					nameTF.setText(a.getName());
					if(a.getGender().equals("Male"))
					{
						maleRB.setSelected(true);
					}
					else
					{
						femaleRB.setSelected(true);
					}
					ageTF.setText(String.valueOf(a.getAge()));
					emailTF.setText(a.getEmail());
					phoneNoTF.setText(a.getPhoneNo());
					addressTF.setText(a.getAddress());
					adminTypeCMB.setSelectedItem(a.getAdminType());
					
					
					
				}
				else
				{
					JOptionPane.showMessageDialog(this,"Admin not found");
				}
			}
			
			else
			{
				JOptionPane.showMessageDialog(this,"please provide userId");
			}
		}
		
		if(resetBtn.getText().equals(command))
		{
			userIdTF.setEnabled(true);
			userIdTF.setText("");
			nameTF.setText("");
			ageTF.setText("");
			emailTF.setText("");
			phoneNoTF.setText("");
			addressTF.setText("");
			passPF.setEnabled(true);
			passPF.setText("");
			secAnsTF.setEnabled(true);
			secAnsTF.setText("");
		}
		
		if(backBtn.getText().equals(command))
		{
			AdminPanelFrame adpf=new AdminPanelFrame(this.u);
			this.setVisible(false);
			adpf.setVisible(true);
			
		}
	}
}