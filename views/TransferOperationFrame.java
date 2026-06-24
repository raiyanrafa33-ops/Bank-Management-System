package views;

import java.lang.*;
import javax.swing.*;
import java.awt.event.*;
import models.*;
import controllers.*;

public class TransferOperationFrame extends JFrame implements ActionListener
{
	private JPanel panel;
	private JLabel accountNumberLabel, amountLabel, toAccountNumLabel, balanceLabel, dateLabel, limitLabel;
	private JTextField amountTF, toAccountNumTF, dateTF;
	private JButton transferBtn, backBtn;
	private User u;
	private Account a;
	
	public TransferOperationFrame(User u, Account a)
	{
		super("Transfer Operation Frame");
		this.setSize(800,800);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel=new JPanel();
		this.panel.setLayout(null);
		
		String accountNumber=a.getAccountNumber();
		String transferLimit=String.valueOf(a.getTransferLimit());
		String availableBalance=String.valueOf(a.getAvailableBalance());
		
		this.accountNumberLabel=new JLabel(accountNumber);
		this.accountNumberLabel.setBounds(300, 150, 200, 30);
		this.panel.add(accountNumberLabel);
		
		this.balanceLabel=new JLabel("Balance: "+ availableBalance);
		this.balanceLabel.setBounds(300, 200, 200, 30);
		this.panel.add(balanceLabel);
		
		this.toAccountNumLabel=new JLabel("To(A/C No.): ");
		this.toAccountNumLabel.setBounds(200, 250, 100, 30);
		this.panel.add(toAccountNumLabel);
		
		this.toAccountNumTF=new JTextField();
		this.toAccountNumTF.setBounds(350, 250, 200, 30);
		this.toAccountNumTF.setText("A/C ");
		this.panel.add(toAccountNumTF);
		
		this.limitLabel=new JLabel("Limit: "+ transferLimit);
		this.limitLabel.setBounds(300, 300, 200, 30);
		this.panel.add(limitLabel);
		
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
		
		this.transferBtn=new JButton("Transfer");
		this.transferBtn.setBounds(250, 500, 100, 30);
		this.transferBtn.addActionListener(this);
		this.panel.add(transferBtn);
		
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
		
		
		
		if(transferBtn.getText().equals(command))
		{
			AccountController acc=new AccountController();
			String toAccountNumber=toAccountNumTF.getText();
			Account toAccount=acc.searchAccountByAccountNumber(toAccountNumber);
			int balance=a.getAvailableBalance();
			int balance2=toAccount.getAvailableBalance();
			int limit=a.getTransferLimit();
			int amount= Integer.parseInt(amountTF.getText());
			if(!amountTF.getText().isEmpty() && !dateTF.getText().isEmpty())
			{
				if(amount<=limit)
				{
					if(amount<=balance)
					{
						String userId=u.getUserId();
						String fromAccountId=a.getAccountId();
						String toAccountId=toAccount.getAccountId();
						String date=dateTF.getText();
						MoneyTransferController mtc =new MoneyTransferController();
						MoneyTransfer mt[]=mtc.getAllMoneyTransfer();
						int count=0;
						for(int i=0; i<mt.length; i++)
						{
							if(mt[i]!=null)
							{
								count++;
							}
						}
						String mtId=new String("MT-"+count);
						
						
						a.setAvailableBalance((balance-amount));
						toAccount.setAvailableBalance((balance2+amount));
						acc.updateAccount(a);
						acc.updateAccount(toAccount);
						
						MoneyTransfer moneyT= new MoneyTransfer(mtId, fromAccountId, toAccountId, userId, amount, date);
						mtc.insertMoneyTransfer(moneyT);
						
						JOptionPane.showMessageDialog(this,"Transfer Successful.");
						
						TransferOperationFrame woff=new TransferOperationFrame(this.u, this.a);
						this.setVisible(false);
						woff.setVisible(true);
						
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
			TransferFrame cpf=new TransferFrame(this.u);
			this.setVisible(false);
			cpf.setVisible(true);
		}
	}
}