package views; 

import java.lang.*;
import javax.swing.*;
import java.awt.event.*;
import models.*;
import controllers.*;

public class AccountOperationFrame extends JFrame implements ActionListener
{
	private JLabel accountIdLabel, userIdLabel,accountNameLabel, accountNumberLabel, cardNumberLabel, categoryLabel, availableBalanceLabel, withdrawLimitLabel, transferLimitLabel;
	private JTextField accountIdTF, userIdTF, accountNameTF, accountNumberTF, cardNumberTF, availableBalanceTF, withdrawLimitTF, transferLimitTF;
	private JButton addBtn, removeBtn, updateBtn, resetBtn,searchBtn, backBtn, searchUserIdInfoBtn;
	private JComboBox categoryCMB;
	private JTable accountTable;
	private JScrollPane accountTableSP;
	private JPanel panel;
	private User u;
	
	public AccountOperationFrame(User u)
	{
		super("Customer Operation Frame");
		this.setSize(900, 800);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel= new JPanel();
		this.panel.setLayout(null);
		
		this.accountIdLabel=new JLabel("A/C Id:");
		this.accountIdLabel.setBounds(50,50,60,30);
		this.panel.add(accountIdLabel);
		
		this.accountIdTF=new JTextField();
		this.accountIdTF.setBounds(120,50,100,30);
		this.panel.add(accountIdTF);
		
		this.userIdLabel=new JLabel("UserId:");
		this.userIdLabel.setBounds(50,100,60,30);
		this.panel.add(userIdLabel);
		
		this.userIdTF=new JTextField();
		this.userIdTF.setBounds(120,100,100,30);
		this.panel.add(userIdTF);
		
		this.accountNameLabel=new JLabel("A/C Name:");
		this.accountNameLabel.setBounds(50,150,60,30);
		this.panel.add(accountNameLabel);
		
		this.accountNameTF=new JTextField();
		this.accountNameTF.setBounds(120,150,100,30);
		this.panel.add(accountNameTF);
		
		this.accountNumberLabel=new JLabel("A/C No:");
		this.accountNumberLabel.setBounds(50,200,60,30);
		this.panel.add(accountNumberLabel);
		
		this.accountNumberTF=new JTextField();
		this.accountNumberTF.setBounds(120,200,100,30);
		this.panel.add(accountNumberTF);
		
		this.cardNumberLabel=new JLabel("Card No:");
		this.cardNumberLabel.setBounds(50, 250, 60, 30);
		this.panel.add(cardNumberLabel);
		
		this.cardNumberTF=new JTextField();
		this.cardNumberTF.setBounds(120,250,100,30);
		this.panel.add(cardNumberTF);
		
		this.categoryLabel=new JLabel("Category:");
		this.categoryLabel.setBounds(280,50,100,30);
		this.panel.add(categoryLabel);
		
		String[] item={"Saving Account", "Current Account"};
		this.categoryCMB=new JComboBox(item);
		this.categoryCMB.setBounds(390,50,200,30);
		this.panel.add(categoryCMB);
		
		this.availableBalanceLabel=new JLabel("Balance");
		this.availableBalanceLabel.setBounds(280, 100, 100,30);
		this.panel.add(availableBalanceLabel);
		
		this.availableBalanceTF=new JTextField();
		this.availableBalanceTF.setBounds(390, 100, 200, 30);
		this.panel.add(availableBalanceTF);
		
		this.withdrawLimitLabel=new JLabel("Withdraw Limit");
		this.withdrawLimitLabel.setBounds(280,150,100,30);
		this.panel.add(withdrawLimitLabel);
		
		this.withdrawLimitTF=new JTextField();
		this.withdrawLimitTF.setBounds(390,150,200,30);
		this.panel.add(withdrawLimitTF);
		
		this.transferLimitLabel=new JLabel("Transfer Limit");
		this.transferLimitLabel.setBounds(280,200,100,30);
		this.panel.add(transferLimitLabel);
		
		this.transferLimitTF=new JTextField();
		this.transferLimitTF.setBounds(390,200,200,30);
		this.panel.add(transferLimitTF);
		
		this.searchUserIdInfoBtn=new JButton("Search User Id Info");
		this.searchUserIdInfoBtn.setBounds(280, 250, 200, 30);
		this.searchUserIdInfoBtn.addActionListener(this);
		this.panel.add(searchUserIdInfoBtn);
		
		
		this.addBtn=new JButton("Add account");
		this.addBtn.setBounds(50,300,100,30);
		this.addBtn.addActionListener(this);
		this.panel.add(addBtn);
		
		this.updateBtn=new JButton("Update account");
		this.updateBtn.setBounds(160,300,120,30);
		this.updateBtn.addActionListener(this);
		this.panel.add(updateBtn);
		
		this.removeBtn=new JButton("Remove account");
		this.removeBtn.setBounds(290,300,120,30);
		this.removeBtn.addActionListener(this);
		this.panel.add(removeBtn);
		
		this.searchBtn=new JButton("Search account");
		this.searchBtn.setBounds(420,300,120,30);
		this.searchBtn.addActionListener(this);
		this.panel.add(searchBtn);
		
		this.resetBtn=new JButton("Reset");
		this.resetBtn.setBounds(550,300,100,30);
		this.resetBtn.addActionListener(this);
		this.panel.add(resetBtn);
		
		this.backBtn=new JButton("Back");
		this.backBtn.setBounds(660,300,100,30);
		this.backBtn.addActionListener(this);
		this.panel.add(backBtn);
		
		AccountController adc=new AccountController();
		Account[] accountList=adc.getAllAccount();
		String accountData1[][]=new String[accountList.length][9];
		
		for(int i=0;i<accountList.length;i++)
		{
		
			if(accountList[i]!=null)
			{
				System.out.println(accountList[i].toStringAccount());
				accountData1[i][0]=accountList[i].getAccountId();
				accountData1[i][1]=accountList[i].getUserId();
				accountData1[i][2]=accountList[i].getAccountName();
				accountData1[i][3]=accountList[i].getAccountNumber();
				accountData1[i][4]=accountList[i].getCardNumber();
				accountData1[i][5]=accountList[i].getCategory();
				accountData1[i][6]=String.valueOf((accountList[i].getAvailableBalance()));
				accountData1[i][7]=String.valueOf((accountList[i].getWithdrawLimit()));
				accountData1[i][8]=String.valueOf((accountList[i].getTransferLimit()));
			}
			
			
			
		}
		
		String head1[]={"A/C Id","UserId","A/C Name","A/C No","Card No","Category","Balance","WithdrawLimit","TransferLimit"};
		this.accountTable=new JTable(accountData1,head1);
		this.accountTableSP=new JScrollPane(accountTable);
		this.accountTableSP.setBounds(40,380,800,400);
		this.accountTable.setEnabled(false);
		this.panel.add(accountTableSP);
		
		this.panel.revalidate();
		this.panel.repaint();
		
		this.add(panel);
		
		this.u=u;
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String command=ae.getActionCommand();
		if(searchUserIdInfoBtn.getText().equals(command))
		{
			String userId=userIdTF.getText();
			if(!userIdTF.getText().isEmpty())
			{
				UserController ucc=new UserController();
				User uc=ucc.searchUser(userId);
				ClientController clc=new ClientController();
				Client cl=clc.searchClient(userId);
				if(uc!=null && cl!=null)
				{
					userIdTF.setEnabled(false);
					accountNameTF.setText(cl.getName());
					accountNameTF.setEnabled(false);
				}
				else
				{
					JOptionPane.showMessageDialog(this,"User not found to open account");
				}
			}
			else
			{
				JOptionPane.showMessageDialog(this,"Fill the user id!");
			}
		}
		
		if(addBtn.getText().equals(command))
		{
			if(!accountIdTF.getText().isEmpty() && !userIdTF.getText().isEmpty() && !accountNameTF.getText().isEmpty() && !accountNumberTF.getText().isEmpty() && !cardNumberTF.getText().isEmpty() && !availableBalanceTF.getText().isEmpty() && !withdrawLimitTF.getText().isEmpty() && !transferLimitTF.getText().isEmpty())
			{
				AccountController acc=new AccountController();
				Account aa=acc.searchAccount(accountIdTF.getText());
				if(aa!=null)
				{
					JOptionPane.showMessageDialog(this,"Account Id is already used");
				}
				
				else
				{
					String accountId=accountIdTF.getText();
					String userId=userIdTF.getText();
					String accountName=accountNameTF.getText();
					String accountNumber=accountNumberTF.getText();
					String cardNumber=cardNumberTF.getText();
					String category=categoryCMB.getSelectedItem().toString();
					int availableBalance=0;
					int withdrawLimit=0;
					int transferLimit=0;
					
					
					try
					{
						availableBalance=Integer.parseInt(availableBalanceTF.getText());
						withdrawLimit=Integer.parseInt(withdrawLimitTF.getText());
						transferLimit=Integer.parseInt(transferLimitTF.getText());
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
					
					
					Account a=new Account(accountId, userId, accountName, accountNumber,cardNumber, category, availableBalance,withdrawLimit, transferLimit);
					acc.insertAccount(a);
					JOptionPane.showMessageDialog(this,"Operation Successful");
					
					this.setVisible(false);
					AccountOperationFrame ahf=new AccountOperationFrame(this.u);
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
			if(!accountIdTF.getText().isEmpty() && !userIdTF.getText().isEmpty() && !accountNameTF.getText().isEmpty() && !accountNumberTF.getText().isEmpty() && !cardNumberTF.getText().isEmpty() && !availableBalanceTF.getText().isEmpty() && !withdrawLimitTF.getText().isEmpty() && !transferLimitTF.getText().isEmpty())
			{
				
				AccountController acc=new AccountController();
				Account aa=acc.searchAccount(accountIdTF.getText());
				if(aa!=null)
				{
					String accountId=accountIdTF.getText();
					String userId=userIdTF.getText();
					String accountName=accountNameTF.getText();
					String accountNumber=accountNumberTF.getText();
					String cardNumber=cardNumberTF.getText();
					String category = categoryCMB.getSelectedItem().toString();
					int availableBalance=0;
					int withdrawLimit=0;
					int transferLimit=0;
					
					
					try
					{
						availableBalance=Integer.parseInt(availableBalanceTF.getText());
						withdrawLimit=Integer.parseInt(withdrawLimitTF.getText());
						transferLimit=Integer.parseInt(transferLimitTF.getText());
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
					
					
					aa.setAccountId(accountId);
					aa.setUserId(userId);
					aa.setAccountName(accountName);
					aa.setAccountNumber(accountNumber);
					aa.setCardNumber(cardNumber);
					aa.setCategory(category);
					aa.setAvailableBalance(availableBalance);
					aa.setWithdrawLimit(withdrawLimit);
					aa.setTransferLimit(transferLimit);
					
					acc.updateAccount(aa);
					JOptionPane.showMessageDialog(this,"Operation Successful");
					
					this.setVisible(false);
					AccountOperationFrame ahf=new AccountOperationFrame(this.u);
					ahf.setVisible(true);
					
				}
				
				else
				{
					JOptionPane.showMessageDialog(this,"Account not found");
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
				String accountId=accountIdTF.getText();
				AccountController acc=new AccountController();
				Account account=acc.searchAccount(accountId);
				if(account!=null)
				{
					acc.deleteAccount(accountId);
					JOptionPane.showMessageDialog(this,"Deleted Successfully");
					AccountOperationFrame aof=new AccountOperationFrame(this.u);
					this.setVisible(false);
					aof.setVisible(true);
				}
				
				else
				{
					JOptionPane.showMessageDialog(this,"Not Found");
				}
				
			}
			
			else
			{
				JOptionPane.showMessageDialog(this,"Please Provide Account Id");
			}
		}
		
		if(searchBtn.getText().equals(command))
		{
			if(!accountIdTF.getText().isEmpty() || !accountNumberTF.getText().isEmpty())
			{
				AccountController acc=new AccountController();
				String accountId=accountIdTF.getText();
				String accountNumber= accountNumberTF.getText();
				Account aa;
				
				if(!accountIdTF.getText().isEmpty())
				{
					aa=acc.searchAccount(accountId);
				}
				else
				{
					aa= acc.searchAccountByAccountNumber(accountNumber);
				}
				
				if(aa!=null)
				{
					accountIdTF.setEnabled(false);
					userIdTF.setText(aa.getUserId());
					userIdTF.setEnabled(false);
					accountNameTF.setText(aa.getAccountName());
					accountNameTF.setEnabled(false);
					accountNumberTF.setText(aa.getAccountNumber());
					accountNumberTF.setEnabled(false);
					cardNumberTF.setText(aa.getCardNumber());
					cardNumberTF.setEnabled(false);
					categoryCMB.setSelectedItem(aa.getCategory());
					availableBalanceTF.setText(String.valueOf(aa.getAvailableBalance()));
					withdrawLimitTF.setText(String.valueOf(aa.getWithdrawLimit()));
					transferLimitTF.setText(String.valueOf(aa.getTransferLimit()));
				}
				else
				{
					JOptionPane.showMessageDialog(this,"Account not found");
				}
			}
			
			else
			{
				JOptionPane.showMessageDialog(this,"Please Provide AccountId");
			}
		}
		
		if(resetBtn.getText().equals(command))
		{
			
			accountIdTF.setEnabled(true);
			accountIdTF.setText("");
			userIdTF.setEnabled(true);
			userIdTF.setText("");
			accountNameTF.setEnabled(true);
			accountNameTF.setText("");
			accountNumberTF.setEnabled(true);
			accountNumberTF.setText("");
			cardNumberTF.setEnabled(true);
			cardNumberTF.setText("");
			availableBalanceTF.setText("");
			withdrawLimitTF.setText("");
			transferLimitTF.setText("");
		}
		
		if(backBtn.getText().equals(command))
		{
			EmployeePanelFrame epf=new EmployeePanelFrame(this.u);
			this.setVisible(false);
			epf.setVisible(true);
			
		}
	}
}