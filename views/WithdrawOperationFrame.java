package views;

import java.lang.*;
import javax.swing.*;
import java.awt.event.*;
import models.*;
import controllers.*;

public class WithdrawOperationFrame extends JFrame implements ActionListener
{
	private JPanel panel;
	private JLabel accountNumberLabel, amountLabel, limitLabel, balanceLabel, atmLabel, dateLabel;
	private JTextField amountTF, dateTF;
	private JComboBox atmCMB;
	private JButton withdrawBtn, backBtn;
	private User u;
	private Account a;
	
	public WithdrawOperationFrame(User u, Account a)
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
		
		this.limitLabel=new JLabel("Limit: "+ withdrawLimit);
		this.limitLabel.setBounds(300, 250, 200, 30);
		this.panel.add(limitLabel);
		
		this.atmLabel=new JLabel("ATM Location:");
		this.atmLabel.setBounds(200, 300, 150, 30);
		this.panel.add(atmLabel);
		
		String atms[]={"Apollo Gate", "Jamuna Gate", "AIUB Gate"};
		this.atmCMB=new JComboBox(atms);
		this.atmCMB.setBounds(350, 300, 150 ,30);
		this.panel.add(atmCMB);
		
		this.dateLabel=new JLabel("Date: ");
		this.dateLabel.setBounds(200, 350, 100, 30);
		this.panel.add(dateLabel);
		
		this.dateTF=new JTextField();
		this.dateTF.setBounds(300, 350, 150, 30);
		this.panel.add(dateTF);
		
		this.amountLabel=new JLabel("Amount: ");
		this.amountLabel.setBounds(200, 450, 100, 30);
		this.panel.add(amountLabel);
		
		this.amountTF=new JTextField();
		this.amountTF.setBounds(300, 450, 150, 30);
		this.panel.add(amountTF);
		
		this.withdrawBtn=new JButton("Withdraw");
		this.withdrawBtn.setBounds(250, 500, 100, 30);
		this.withdrawBtn.addActionListener(this);
		this.panel.add(withdrawBtn);
		
		this.backBtn=new JButton("Back");
		this.backBtn.setBounds(400, 500, 100, 30);
		this.backBtn.addActionListener(this);
		this.panel.add(backBtn);
		
		this.add(panel);
		this.u=u;
		this.a=a;
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String command= ae.getActionCommand();
		
		
		
		if(withdrawBtn.getText().equals(command))
		{
			AccountController acc=new AccountController();
			int limit=this.a.getWithdrawLimit();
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
				if(amount<=limit)
				{
					if(amount<=balance)
					{
						if(amount<=atm.getAvailableMoney())
						{
							String userId=u.getUserId();
							String accountId=a.getAccountId();
							String date=dateTF.getText();
							MoneyWithdrawController mwc =new MoneyWithdrawController();
							MoneyWithdraw mw[]=mwc.getAllMoneyWithdraw();
							int count=0;
							for(int i=0; i<mw.length; i++)
							{
								if(mw[i]!=null)
								{
									count++;
								}
							}
							String mwId=new String("MW-"+count);
							
							
							a.setAvailableBalance((balance-amount));
							acc.updateAccount(a);
							
							MoneyWithdraw moneyW= new MoneyWithdraw(mwId, atmId, accountId, userId, amount, date);
							mwc.insertMoneyWithdraw(moneyW);
							atm.setAvailableMoney((atm.getAvailableMoney()-amount));
							atc.updateAtm(atm);
							
							JOptionPane.showMessageDialog(this,"Withdraw Successful.");
							
							WithdrawOperationFrame woff=new WithdrawOperationFrame(this.u, this.a);
							this.setVisible(false);
							woff.setVisible(true);
						}
						else
						{
							JOptionPane.showMessageDialog(this,"ATM does not have sufficient money!");
						}
						
					}
					else
					{
						JOptionPane.showMessageDialog(this,"Insufficient Balance!");
					}
				}
				else
				{
					JOptionPane.showMessageDialog(this,"Amount is larger than your limit!");
				}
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