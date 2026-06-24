package views;

import java.lang.*;
import javax.swing.*;
import java.awt.event.*;
import models.*;
import controllers.*;

public class DepositOperationFrame extends JFrame implements ActionListener
{
	private JPanel panel;
	private JLabel accountNumberLabel, amountLabel, balanceLabel, atmLabel, dateLabel;
	private JTextField amountTF, dateTF;
	private JComboBox atmCMB;
	private JButton depositBtn, backBtn;
	private User u;
	private Account a;
	
	public DepositOperationFrame(User u, Account a)
	{
		super("Withdraw Operation Frame");
		this.setSize(800,800);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel=new JPanel();
		this.panel.setLayout(null);
		
		String accountNumber=a.getAccountNumber();
		String withdrawLimit=String.valueOf(a.getWithdrawLimit());
		String availableBalance=String.valueOf(a.getAvailableBalance());
		
		this.accountNumberLabel=new JLabel(accountNumber);
		this.accountNumberLabel.setBounds(300, 150, 200, 30);
		this.panel.add(accountNumberLabel);
		
		this.balanceLabel=new JLabel("Balance: "+ availableBalance);
		this.balanceLabel.setBounds(300, 200, 200, 30);
		this.panel.add(balanceLabel);
		
		this.atmLabel=new JLabel("ATM Location:");
		this.atmLabel.setBounds(200, 250, 150, 30);
		this.panel.add(atmLabel);
		
		String atms[]={"Apollo Gate", "Jamuna Gate", "AIUB Gate"};
		this.atmCMB=new JComboBox(atms);
		this.atmCMB.setBounds(350, 250, 150 ,30);
		this.panel.add(atmCMB);
		
		this.dateLabel=new JLabel("Date: ");
		this.dateLabel.setBounds(200, 300, 100, 30);
		this.panel.add(dateLabel);
		
		this.dateTF=new JTextField();
		this.dateTF.setBounds(300, 300, 150, 30);
		this.panel.add(dateTF);
		
		this.amountLabel=new JLabel("Amount: ");
		this.amountLabel.setBounds(200, 400, 100, 30);
		this.panel.add(amountLabel);
		
		this.amountTF=new JTextField();
		this.amountTF.setBounds(300, 400, 150, 30);
		this.panel.add(amountTF);
		
		this.depositBtn=new JButton("Deposit");
		this.depositBtn.setBounds(250, 450, 100, 30);
		this.depositBtn.addActionListener(this);
		this.panel.add(depositBtn);
		
		this.backBtn=new JButton("Back");
		this.backBtn.setBounds(400, 450, 100, 30);
		this.backBtn.addActionListener(this);
		this.panel.add(backBtn);
		
		this.add(panel);
		this.u=u;
		this.a=a;
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String command= ae.getActionCommand();
		
		
		
		if(depositBtn.getText().equals(command))
		{
			AccountController acc=new AccountController();
			int balance=a.getAvailableBalance();
			int amount= Integer.parseInt(amountTF.getText());
			String atmId="";
			String atmLoc=atmCMB.getSelectedItem().toString();
			if(atmLoc=="Apollo Gate")
			{
				atmId="ATM-1";
			}
			else if(atmLoc=="Jamuna Gate")
			{
				atmId="ATM-2";
			}
			else if(atmLoc=="AIUB Gate")
			{
				atmId="ATM-3";
			}
			AtmController atc=new AtmController();
			Atm atm=atc.searchAtm(atmId);
			if(!amountTF.getText().isEmpty() && !dateTF.getText().isEmpty())
			{
				String userId=u.getUserId();
				String accountId=a.getAccountId();
				String date=dateTF.getText();
				MoneyDepositController mdc =new MoneyDepositController();
				MoneyDeposit md[]=mdc.getAllMoneyDeposit();
				int count=0;
				for(int i=0; i<md.length; i++)
				{
					if(md[i]!=null)
					{
						count++;
					}
				}
				String mdId=new String("MD-"+count);
				
				
				a.setAvailableBalance((balance+amount));
				acc.updateAccount(a);
				
				MoneyDeposit moneyD= new MoneyDeposit(mdId, atmId, accountId, userId, amount, date);
				mdc.insertMoneyDeposit(moneyD);
				atm.setAvailableMoney((atm.getAvailableMoney()+amount));
				atc.updateAtm(atm);
				
				JOptionPane.showMessageDialog(this,"Deposit Successful.");
				
				DepositOperationFrame woff=new DepositOperationFrame(this.u, this.a);
				this.setVisible(false);
				woff.setVisible(true);
			}
			else
			{
				JOptionPane.showMessageDialog(this,"Enter Amount and Date Properly");
			}
		}
		if(backBtn.getText().equals(command))
		{
			WithdrawFrame cpf=new WithdrawFrame(this.u);
			this.setVisible(false);
			cpf.setVisible(true);
		}
	}
}