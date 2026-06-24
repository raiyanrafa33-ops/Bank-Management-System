package views;

import java.lang.*;
import javax.swing.*;
import java.awt.event.*;
import models.*;
import controllers.*;

public class AtmOperationFrame extends JFrame implements ActionListener
{
	private JLabel titleLabel, atmIdLabel, availableMoneyLabel;
	private JTextField atmIdTF, availableMoneyTF;
	private JButton addBtn, removeBtn, updateBtn, resetBtn,searchBtn, backBtn;
	private JTable atmTable;
	private JScrollPane atmTableSP;
	private JPanel panel;
	private User u;
	
	public AtmOperationFrame(User u)
	{
		super("Atm Operation Frame");
		this.setSize(800, 600);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel= new JPanel();
		this.panel.setLayout(null);
		
		this.titleLabel=new JLabel("Atms");
		this.titleLabel.setBounds(50, 50, 200, 30);
		this.panel.add(titleLabel);
		
		this.atmIdLabel=new JLabel("Atm ID: ");
		this.atmIdLabel.setBounds(50, 100, 100, 30);
		this.panel.add(atmIdLabel);
		
		this.atmIdTF=new JTextField();
		this.atmIdTF.setBounds(200, 100, 100, 30);
		this.panel.add(atmIdTF);
		
		this.availableMoneyLabel=new JLabel("Available Money:");
		this.availableMoneyLabel.setBounds(50, 150, 100, 30);
		this.panel.add(availableMoneyLabel);
		
		this.availableMoneyTF=new JTextField();
		this.availableMoneyTF.setBounds(200, 150, 100, 30);
		this.panel.add(availableMoneyTF);
		
		this.addBtn=new JButton("Add Atm");
		this.addBtn.setBounds(50,200,100,30);
		this.addBtn.addActionListener(this);
		this.panel.add(addBtn);
		
		this.updateBtn=new JButton("Update Atm");
		this.updateBtn.setBounds(160,200,120,30);
		this.updateBtn.addActionListener(this);
		this.panel.add(updateBtn);
		
		this.removeBtn=new JButton("Remove Atm");
		this.removeBtn.setBounds(290,200,120,30);
		this.removeBtn.addActionListener(this);
		this.panel.add(removeBtn);
		
		this.searchBtn=new JButton("Search Atm");
		this.searchBtn.setBounds(420,200,120,30);
		this.searchBtn.addActionListener(this);
		this.panel.add(searchBtn);
		
		this.resetBtn=new JButton("Reset");
		this.resetBtn.setBounds(550,200,100,30);
		this.resetBtn.addActionListener(this);
		this.panel.add(resetBtn);
		
		this.backBtn=new JButton("Back");
		this.backBtn.setBounds(660,200,100,30);
		this.backBtn.addActionListener(this);
		this.panel.add(backBtn);
		
		AtmController atc=new AtmController();
		Atm[] atmList=atc.getAllAtm();
		String atmData[][]=new String[atmList.length][2];
		
		for(int i=0; i<atmList.length; i++)
		{
			if(atmList[i]!=null)
			{
				atmData[i][0]=atmList[i].getAtmId();
				atmData[i][1]=String.valueOf(atmList[i].getAvailableMoney());
			}
		}
		String head[]={"Atm ID","Available Money"};
		
		this.atmTable=new JTable(atmData, head);
		this.atmTableSP=new JScrollPane(atmTable);
		this.atmTableSP.setBounds(50, 250, 700, 350);
		this.atmTable.setEnabled(false);
		this.panel.add(atmTableSP);
		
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
			if(!atmIdTF.getText().isEmpty() && !availableMoneyTF.getText().isEmpty())
			{
				AtmController ac=new AtmController();
				Atm a=ac.searchAtm(atmIdTF.getText());
				if(a!=null)
				{
					JOptionPane.showMessageDialog(this,"Atm Id is already used");
				}
				
				else
				{
					String atmId=atmIdTF.getText();
					int availableMoney=Integer.parseInt(availableMoneyTF.getText());
					
					Atm atm=new Atm(atmId, availableMoney);
					AtmController atmc=new AtmController();
					atmc.insertAtm(atm);
					
					JOptionPane.showMessageDialog(this,"Added Successfully");
					
					this.setVisible(false);
					AtmOperationFrame ahf=new AtmOperationFrame(this.u);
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
			if(!atmIdTF.getText().isEmpty() && !availableMoneyTF.getText().isEmpty())
			{
				
				AtmController atc=new AtmController();
				Atm a=atc.searchAtm(atmIdTF.getText());
				if(a!=null)
				{
					String atmId=atmIdTF.getText();
					int availableMoney=Integer.parseInt(availableMoneyTF.getText());
					
					a.setAvailableMoney(availableMoney);
					atc.updateAtm(a);
					
					JOptionPane.showMessageDialog(this,"Updated Successfully");
					
					this.setVisible(false);
					AtmOperationFrame ahf=new AtmOperationFrame(this.u);
					ahf.setVisible(true);
					
				}
				
				else
				{
					JOptionPane.showMessageDialog(this,"Atm not found");
				}
				
				
				
				
			}
			
			else
			{
				JOptionPane.showMessageDialog(this,"Please fill up field properly");
			}
			
		}
		
		if(removeBtn.getText().equals(command))
		{
			if(!atmIdTF.getText().isEmpty())
			{
				String atmId=atmIdTF.getText();
				AtmController uc=new AtmController();
				Atm atm=uc.searchAtm(atmId);
				if(atm!=null)
				{
					uc.deleteAtm(atmId);
					JOptionPane.showMessageDialog(this,"Deleted Successfully");
					AtmOperationFrame aof=new AtmOperationFrame(this.u);
					this.setVisible(false);
					aof.setVisible(true);
				}
				
				else
				{
					JOptionPane.showMessageDialog(this,"Atm Not Found");
				}
				
			}
			
			else
			{
				JOptionPane.showMessageDialog(this,"Please Provide AtmId");
			}
		}
		
		if(searchBtn.getText().equals(command))
		{
			if(!atmIdTF.getText().isEmpty())
			{
				AtmController atc=new AtmController();
				String atmId=atmIdTF.getText();
				Atm a=atc.searchAtm(atmId);
				
				if(a!=null)
				{
					atmIdTF.setEnabled(false);
					availableMoneyTF.setText(String.valueOf(a.getAvailableMoney()));
				}
				else
				{
					JOptionPane.showMessageDialog(this,"Atm not found");
				}
			}
			
			else
			{
				JOptionPane.showMessageDialog(this,"please provide atmId");
			}
		}
		
		if(resetBtn.getText().equals(command))
		{
			atmIdTF.setEnabled(true);
			atmIdTF.setText("");
			availableMoneyTF.setText("");
		}
		
		if(backBtn.getText().equals(command))
		{
			
			if(u.getRole()==1)
			{
				AdminPanelFrame adpf=new AdminPanelFrame(this.u);
				this.setVisible(false);
				adpf.setVisible(true);
			}
			else if(u.getRole()==2)
			{
				EmployeePanelFrame epf=new EmployeePanelFrame(this.u);
				this.setVisible(false);
				epf.setVisible(true);
			}
			
		}
	}
}