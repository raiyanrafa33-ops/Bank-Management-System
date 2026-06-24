package views;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import models.*;
import controllers.*;

public class EmployeeOperationFrame extends JFrame implements ActionListener
{
	private JLabel userIdLabel, nameLabel,genderLabel, ageLabel, emailLabel, phoneNoLabel, addressLabel, secQueLabel, secAnsLabel, passLabel, designationLabel, salaryLabel;
	private JTextField userIdTF, nameTF, emailTF, phoneNoTF, ageTF, addressTF, secAnsTF, salaryTF;
	private JButton addBtn, removeBtn, updateBtn, resetBtn,searchBtn, backBtn;
	private JPasswordField passPF;
	private JRadioButton maleRB, femaleRB;
	private ButtonGroup btng;
	private JComboBox designationCMB;
	private JTable employeeTable;
	private JScrollPane employeeTableSP;
	private JPanel panel;
	private User u;
	
	public EmployeeOperationFrame(User u)
	{
		super("Employee Operation Frame");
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
		
		this.designationLabel=new JLabel("Designation:");
		this.designationLabel.setBounds(280,250,100,30);
		this.panel.add(designationLabel);
		
		String[] item={"Senior Officer", "Junior Officer"};
		this.designationCMB=new JComboBox(item);
		this.designationCMB.setBounds(390,250,200,30);
		this.panel.add(designationCMB);
		
		this.salaryLabel=new JLabel("Salary: ");
		this.salaryLabel.setBounds(280, 300, 100, 30);
		this.panel.add(salaryLabel);
		
		this.salaryTF=new JTextField();
		this.salaryTF.setBounds(390, 300, 200, 30);
		this.panel.add(salaryTF);
		
		this.addBtn=new JButton("Add Employee");
		this.addBtn.setBounds(50,350,100,30);
		this.addBtn.addActionListener(this);
		this.panel.add(addBtn);
		
		this.updateBtn=new JButton("Update Employee");
		this.updateBtn.setBounds(160,350,120,30);
		this.updateBtn.addActionListener(this);
		this.panel.add(updateBtn);
		
		this.removeBtn=new JButton("Remove Employee");
		this.removeBtn.setBounds(290,350,120,30);
		this.removeBtn.addActionListener(this);
		this.panel.add(removeBtn);
		
		this.searchBtn=new JButton("Search Employee");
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
		
		EmployeeController empc=new EmployeeController();
		Employee[] employeeList=empc.getAllEmployee();
		String employeeData1[][]=new String[employeeList.length][9];
		
		for(int i=0;i<employeeList.length;i++)
		{
		
			if(employeeList[i]!=null)
			{
				System.out.println(employeeList[i].toStringEmployee());
				employeeData1[i][0]=employeeList[i].getUserId();
				employeeData1[i][1]=employeeList[i].getName();
				employeeData1[i][2]=employeeList[i].getGender();
				employeeData1[i][3]=String.valueOf(employeeList[i].getAge());
				employeeData1[i][4]=employeeList[i].getEmail();
				employeeData1[i][5]=employeeList[i].getPhoneNo();
				employeeData1[i][6]=employeeList[i].getAddress();
				employeeData1[i][7]=employeeList[i].getDesignation();
				employeeData1[i][8]=String.valueOf(employeeList[i].getSalary());

			}
			
			
			
		}
		
		String head1[]={"Id","Name","Gender","Age","Email","Phone No","Adress","Designation","Salary"};
		this.employeeTable=new JTable(employeeData1,head1);
		this.employeeTableSP=new JScrollPane(employeeTable);
		this.employeeTableSP.setBounds(50,380,700,400);
		this.employeeTable.setEnabled(false);
		this.panel.add(employeeTableSP);
		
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
			if(!userIdTF.getText().isEmpty() && !nameTF.getText().isEmpty() && !emailTF.getText().isEmpty() && !phoneNoTF.getText().isEmpty() && !ageTF.getText().isEmpty() && !addressTF.getText().isEmpty() && !secAnsTF.getText().isEmpty() && ((maleRB.isSelected()) || (femaleRB.isSelected())) && !salaryTF.getText().isEmpty())
			{
				UserController uc=new UserController();
				EmployeeController empc=new EmployeeController();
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
					int role=2;
					String secAns=secAnsTF.getText();
					String password=passPF.getText();
					String designation=designationCMB.getSelectedItem().toString();
					double salary=Double.parseDouble(salaryTF.getText());
					/*try
					{
						salary= Double.parseDouble(salaryTF.getText());
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}*/
					
					Employee emp=new Employee(userId,name,gender,age,email,phoneNo,address,role,secAns,password,designation,salary);
					uc.insertUser(emp);
					empc.insertEmployee(emp);
					JOptionPane.showMessageDialog(this,"Operation Successful");
					
					this.setVisible(false);
					EmployeeOperationFrame eof=new EmployeeOperationFrame(this.u);
					eof.setVisible(true);
				}
			}
			else
			{
				JOptionPane.showMessageDialog(this,"Please fill up field properly");
			}
		}
		
		if(updateBtn.getText().equals(command))
		{
			if(!userIdTF.getText().isEmpty() &&!nameTF.getText().isEmpty() &&((maleRB.isSelected()) || (femaleRB.isSelected())) && !ageTF.getText().isEmpty() && !emailTF.getText().isEmpty() && !phoneNoTF.getText().isEmpty() && !addressTF.getText().isEmpty() && !salaryTF.getText().isEmpty())
			{
				
				EmployeeController empc=new EmployeeController();
				Employee emp=empc.searchEmployee(userIdTF.getText());
				if(emp!=null)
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
					String designation=designationCMB.getSelectedItem().toString();
					double salary=0.0;
					try
					{
						salary= Double.parseDouble(salaryTF.getText());
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
					
					
					emp.setName(name);
					emp.setGender(gender);
					emp.setAge(age);
					emp.setEmail(email);
					emp.setPhoneNo(phoneNo);
					emp.setAddress(address);
					emp.setDesignation(designation);
					emp.setSalary(salary);
					empc.updateEmployee(emp);
					JOptionPane.showMessageDialog(this,"Operation Successful");
					
					this.setVisible(false);
					EmployeeOperationFrame eof=new EmployeeOperationFrame(this.u);
					eof.setVisible(true);
					
				}
				
				else
				{
					JOptionPane.showMessageDialog(this,"Employee not found");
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
					uc.deleteUser(userId);
					EmployeeController empc=new EmployeeController();
					empc.deleteEmployee(userId);
					JOptionPane.showMessageDialog(this,"Deleted Successfully");
					EmployeeOperationFrame eof=new EmployeeOperationFrame(this.u);
					this.setVisible(false);
					eof.setVisible(true);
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
				EmployeeController empc=new EmployeeController();
				String userId=userIdTF.getText();
				Employee emp=empc.searchEmployee(userId);
				
				if(empc!=null)
				{
					userIdTF.setEnabled(false);
					passPF.setEnabled(false);
					secAnsTF.setEnabled(false);
					nameTF.setText(emp.getName());
					if(emp.getGender().equals("Male"))
					{
						maleRB.setSelected(true);
					}
					else
					{
						femaleRB.setSelected(true);
					}
					ageTF.setText(String.valueOf(emp.getAge()));
					emailTF.setText(emp.getEmail());
					phoneNoTF.setText(emp.getPhoneNo());
					addressTF.setText(emp.getAddress());
					designationCMB.setSelectedItem(emp.getDesignation());
					salaryTF.setText(String.valueOf(emp.getSalary()));
					
					
					
				}
				else
				{
					JOptionPane.showMessageDialog(this,"Employee not found!");
				}
			}
			
			else
			{
				JOptionPane.showMessageDialog(this,"Please provide userId");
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
			salaryTF.setText("");
		}
		
		if(backBtn.getText().equals(command))
		{
			AdminPanelFrame adpf=new AdminPanelFrame(this.u);
			this.setVisible(false);
			adpf.setVisible(true);
			
		}
	}
}